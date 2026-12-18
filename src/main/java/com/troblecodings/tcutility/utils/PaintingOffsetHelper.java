package com.troblecodings.tcutility.utils;

import net.minecraft.util.EnumFacing;

public final class PaintingOffsetHelper {

    private PaintingOffsetHelper() {
    }

    public static int getWidthOffset(final PaintingProperties properties, final EnumFacing facing) {
        final int width = properties.getWidth();
        int widthOffset = (width - 1) / 2;
        return widthOffset += width % 2 == 0
                && (facing.equals(EnumFacing.SOUTH) || facing.equals(EnumFacing.WEST)) ? -1 : 0;
    }

    public static int getHeightOffset(final PaintingProperties properties) {
        final int height = properties.getHeight();
        int heightOffset = (height - 1) / 2;
        return heightOffset += height % 2 == 0 ? -1 : 0;
    }

}
