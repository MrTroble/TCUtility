package com.troblecodings.tcutility.utils;

import com.troblecodings.tcutility.TCUtilityMain;

import net.minecraft.util.ResourceLocation;

public class PaintingProperties {

    private String texture;
    private int width = 1;
    private int height = 1;
    private boolean needSolidSurface = true;
    private boolean canPlaceInBlock = false;

    public PaintingCreateInfo getEntityInfo() {
        return new PaintingCreateInfo(texture, width, height, needSolidSurface, canPlaceInBlock);
    }

    public ResourceLocation getTexture() {
        return new ResourceLocation(TCUtilityMain.MODID, "textures/paintings/" + texture);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean needSolidSurface() {
        return needSolidSurface;
    }

    public boolean canPlaceInBlock() {
        return canPlaceInBlock;
    }

}
