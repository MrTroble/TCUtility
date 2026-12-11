package com.troblecodings.tcutility.entities.render;

import org.lwjgl.opengl.GL11;

import com.troblecodings.tcutility.entities.TCPaintingEntity;
import com.troblecodings.tcutility.utils.PaintingProperties;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class TCPaintingRender extends Render<TCPaintingEntity> {

    public TCPaintingRender(final RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    protected ResourceLocation getEntityTexture(final TCPaintingEntity entity) {
        return entity.getPaintingProperties().getTexture();
    }

    @Override
    public void doRender(final TCPaintingEntity entity, final double x, final double y,
            final double z, final float entityYaw, final float partialTicks) {
        PaintingProperties properties = entity.getPaintingProperties();
        int width = properties.getWidth();
        int height = properties.getHeight();

        GlStateManager.pushMatrix();
        GlStateManager.translate(x, y, z);
        GlStateManager.rotate(-entityYaw, 0.0f, 1.0f, 0.0f);

        GlStateManager.enableRescaleNormal();
        GlStateManager.enableAlpha();
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);

        this.bindEntityTexture(entity);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        float halfWidth = width / 2.0f;
        float halfHeight = height / 2.0f;

        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX_NORMAL);
        buffer.pos(-halfWidth, halfHeight, -0.02).tex(0, 0).normal(0, 0, -1).endVertex();
        buffer.pos(-halfWidth, -halfHeight, -0.02).tex(0, 1).normal(0, 0, -1).endVertex();
        buffer.pos(halfWidth, -halfHeight, -0.02).tex(1, 1).normal(0, 0, -1).endVertex();
        buffer.pos(halfWidth, halfHeight, -0.02).tex(1, 0).normal(0, 0, -1).endVertex();
        tessellator.draw();

        GlStateManager.disableBlend();
        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();

        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

}
