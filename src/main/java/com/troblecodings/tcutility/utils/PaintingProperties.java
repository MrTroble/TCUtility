package com.troblecodings.tcutility.utils;

import com.troblecodings.tcutility.TCUtilityMain;

import net.minecraft.util.ResourceLocation;

public class PaintingProperties {

    private String texture;
    private int width = 1;
    private int height = 1;

    public PaintingCreateInfo getEntityInfo() {
        return new PaintingCreateInfo(texture, width, height);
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

}
