package com.troblecodings.tcutility.items;

import com.troblecodings.tcutility.entities.TCPaintingEntity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class TCPaintingItem extends Item {

    private final String paintingId;

    public TCPaintingItem(final String paintingId) {
        this.paintingId = paintingId;
    }

    @Override
    public EnumActionResult onItemUse(final EntityPlayer player, final World world,
            final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX,
            final float hitY, final float hitZ) {
        if (facing.getAxis().equals(EnumFacing.Axis.Y))
            return EnumActionResult.FAIL;
        ItemStack stack = player.getHeldItem(hand);
        BlockPos hangingPos = pos.offset(facing);
        TCPaintingEntity entity = new TCPaintingEntity(world, hangingPos, facing, paintingId);
        if (!entity.canPlacePainting())
            return EnumActionResult.FAIL;
        if (!world.isRemote) {
            if (world.spawnEntity(entity)) {
                if (!player.capabilities.isCreativeMode) {
                    stack.shrink(1);
                }
            }
        }

        System.out.println("Clicked pos: " + pos);
        System.out.println("Hanging pos: " + entity.getHangingPosition());
        System.out.println("Entity pos: " + entity.getPositionVector());
        System.out.println("Bounding box: " + entity.getEntityBoundingBox());
        return EnumActionResult.SUCCESS;
    }

}
