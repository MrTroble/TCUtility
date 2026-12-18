package com.troblecodings.tcutility.entities;

import java.util.HashMap;
import java.util.Map;

import com.troblecodings.tcutility.utils.PaintingOffsetHelper;
import com.troblecodings.tcutility.utils.PaintingProperties;

import io.netty.buffer.ByteBuf;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;

public class TCPaintingEntity extends EntityHanging implements IEntityAdditionalSpawnData {

    private static final Map<String, PaintingProperties> PAINTINGS = new HashMap<>();
    private static final Map<String, Item> ITEMS = new HashMap<>();

    private static final DataParameter<String> PAINTING_ID =
            EntityDataManager.createKey(TCPaintingEntity.class, DataSerializers.STRING);
    private static final String COMPOUND_KEY = "PaintingId";
    private static final String FACING_KEY = "PaintingFacing";

    private EnumFacing paintingFacing = EnumFacing.SOUTH;

    public TCPaintingEntity(final World worldIn) {
        super(worldIn);
    }

    public TCPaintingEntity(final World worldIn, final BlockPos posIn, final EnumFacing facing,
            final String paintingId) {
        super(worldIn, posIn);

        this.dataManager.set(PAINTING_ID, paintingId);
        this.paintingFacing = facing;
        this.updateFacingWithBoundingBox(facing);
    }

    @Override
    protected void entityInit() {
        this.dataManager.register(PAINTING_ID, "");
    }

    private String getPaintingId() {
        return this.dataManager.get(PAINTING_ID);
    }

    public PaintingProperties getPaintingProperties() {
        return PAINTINGS.get(getPaintingId());
    }

    public static PaintingProperties getPaintingProperties(final String id) {
        return PAINTINGS.get(id);
    }

    public static void setItem(final String id, final Item item) {
        ITEMS.put(id, item);
    }

    private Item getItem() {
        return ITEMS.get(getPaintingId());
    }

    @Override
    public int getWidthPixels() {
        int width = getPaintingProperties().getWidth() * 16;
        return width;
    }

    @Override
    public int getHeightPixels() {
        int height = getPaintingProperties().getHeight() * 16;
        return height;
    }

    @Override
    public void notifyDataManagerChange(final DataParameter<?> key) {
        if (PAINTING_ID.equals(key)) {
            updateBoundingBoxIfReady();
        }
    }

    private void updateBoundingBoxIfReady() {
        if (this.facingDirection != null && !getPaintingId().isEmpty()) {
            this.updateFacingWithBoundingBox(this.facingDirection);
        }
    }

    @Override
    public void onBroken(final Entity brokenEntity) {
        if (world.isRemote)
            return;
        if (brokenEntity instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer) brokenEntity;
            if (player.capabilities.isCreativeMode)
                return;
        }
        Item item = getItem();
        if (item != null) {
            entityDropItem(new ItemStack(item), 0.0f);
        }
    }

    @Override
    public void playPlaceSound() {
        this.playSound(SoundEvents.ENTITY_PAINTING_PLACE, 1.0f, 1.0f);
    }

    @Override
    public boolean onValidSurface() {
        return canPlacePainting();
    }

    public boolean canPlacePainting() {
        final PaintingProperties properties = getPaintingProperties();
        final int width = properties.getWidth();
        final int height = properties.getHeight();

        final EnumFacing facing = this.facingDirection;
        final EnumFacing right = facing.rotateY();
        final EnumFacing supportDirection = facing.getOpposite();
        final int widthOffset = PaintingOffsetHelper.getWidthOffset(properties, facing);
        final int heightOffset = PaintingOffsetHelper.getHeightOffset(properties);

        final BlockPos originPos =
                getHangingPosition().offset(right, widthOffset).down(heightOffset);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                final BlockPos entityPos = originPos.offset(right, -x).up(y);
                final IBlockState entityState = world.getBlockState(entityPos);
                if (!(entityState.getBlock().isReplaceable(world, entityPos)
                        || properties.canPlaceInBlock()))
                    return false;

                final BlockPos supportPos = entityPos.offset(supportDirection);
                final IBlockState supportState = world.getBlockState(supportPos);
                if (!supportState.isSideSolid(world, supportPos, facing)
                        && properties.needSolidSurface())
                    return false;
            }
        }
        return true;
    }

    @Override
    public void writeEntityToNBT(final NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setString(COMPOUND_KEY, getPaintingId());
        compound.setInteger(FACING_KEY, paintingFacing.getIndex());
    }

    @Override
    public void readEntityFromNBT(final NBTTagCompound compound) {
        this.dataManager.set(PAINTING_ID, compound.getString(COMPOUND_KEY));
        this.paintingFacing = EnumFacing.getFront(compound.getInteger(FACING_KEY));
        super.readEntityFromNBT(compound);
        this.updateFacingWithBoundingBox(paintingFacing);
    }

    @Override
    public void writeSpawnData(final ByteBuf buffer) {
        buffer.writeInt(paintingFacing.getIndex());
    }

    @Override
    public void readSpawnData(final ByteBuf buffer) {
        this.paintingFacing = EnumFacing.getFront(buffer.readInt());
        this.updateFacingWithBoundingBox(paintingFacing);
    }

    public static void registerPainting(final String name, final PaintingProperties properties) {
        PAINTINGS.put(name, properties);
    }

}
