package com.troblecodings.tcutility.utils;

public class PaintingCreateInfo {

    public final String texture;
    public final int width;
    public final int height;
    public final boolean needSolidSurface;
    public final boolean canPlaceInBlock;

    public PaintingCreateInfo(final String texture, final int width, final int height,
            final boolean needSolidSurface, final boolean canPlaceInBlock) {
        this.texture = texture;
        this.width = width;
        this.height = height;
        this.needSolidSurface = needSolidSurface;
        this.canPlaceInBlock = canPlaceInBlock;
    }

}
