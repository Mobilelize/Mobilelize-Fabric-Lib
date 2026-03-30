package net.mobilelize.fabriclib.render;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.RenderLayer;

/**
 * Block render layer assignment.
 *
 * 1.21 (Yarn): BlockRenderLayerMap.INSTANCE.putBlock(block, BlockRenderLayer.CUTOUT)
 * 26.1 (Mojang): BlockRenderLayerMap.INSTANCE.putBlock(block, RenderType.cutout())
 */
public final class LzBlockRender {

    private LzBlockRender() {}

    /**
     * Sets the given block to render on the CUTOUT layer (transparent textures).
     * Typically called during mod initialization.
     */
    public static void setCutout(Block block) {
        BlockRenderLayerMap.INSTANCE.putBlock(block, RenderLayer.getCutout());
    }

    /**
     * Sets the vanilla barrier block to render on the CUTOUT layer.
     * Convenience method so mods don't need to import net.minecraft.block.Blocks.
     */
    public static void setBarrierCutout() {
        BlockRenderLayerMap.INSTANCE.putBlock(Blocks.BARRIER, RenderLayer.getCutout());
    }
}
