package net.kakos1220.oldchunkborders.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.kakos1220.oldchunkborders.client.MyChunkBorderRenderer;
import net.kakos1220.oldchunkborders.client.MyEntityHitboxDebugRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.debug.ChunkBorderRenderer;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DebugRenderer.class)
@Environment(EnvType.CLIENT)
public abstract class DebugRendererMixin {

    @Redirect(
            method = "refreshRendererList",
            at = @At(
                    value = "NEW",
                    target = "Lnet/minecraft/client/renderer/debug/ChunkBorderRenderer;"
            )
    )
    private ChunkBorderRenderer replaceChunkBorderRenderer(Minecraft minecraft) {
        return new MyChunkBorderRenderer(minecraft);
    }

    @Redirect(
            method = "refreshRendererList",
            at = @At(
                    value = "NEW",
                    target = "Lnet/minecraft/client/renderer/debug/EntityHitboxDebugRenderer;"
            )
    )
    private EntityHitboxDebugRenderer replaceEntityHitboxDebugRenderer(Minecraft minecraft) {
        return new MyEntityHitboxDebugRenderer(minecraft);
    }
}
