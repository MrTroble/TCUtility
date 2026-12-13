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
        final ItemStack stack = player.getHeldItem(hand);
        final BlockPos hangingPos = pos.offset(facing);
        final TCPaintingEntity entity = new TCPaintingEntity(world, hangingPos, facing, paintingId);
        if (!entity.canPlacePainting())
            return EnumActionResult.FAIL;
        if (!world.isRemote && world.spawnEntity(entity) && !player.capabilities.isCreativeMode) {
            stack.shrink(1);
        }
        return EnumActionResult.SUCCESS;
    }

}
