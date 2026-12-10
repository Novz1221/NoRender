package me.cioco.norender.mixin;

import com.mojang.renderpearl.api.commands.RenderPass;
import me.cioco.norender.config.NoRenderCfg;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.renderer.CloudRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CloudRenderer.class)
public abstract class MixinCloudRenderer {

    @Inject(
            method = "render(Lnet/minecraft/client/CloudStatus;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void norender$onRender(CloudStatus cloudStatus, RenderPass renderPass, CallbackInfo ci) {
        if (NoRenderCfg.noClouds) ci.cancel();
    }
}