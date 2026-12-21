package me.cioco.norender.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import me.cioco.norender.config.NoRenderCfg;
import me.cioco.norender.util.NoRenderUtil;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class MixinHudElements {

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void onCrosshair(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noCrosshair) ci.cancel();
    }

    @Inject(method = "renderHotbarAndDecorations", at = @At("HEAD"), cancellable = true)
    private void onHotbar(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noHotbar) ci.cancel();
    }

    @Inject(method = "renderChat", at = @At("HEAD"), cancellable = true)
    private void onChat(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noChat) ci.cancel();
    }

    @Inject(method = "renderTitle", at = @At("HEAD"), cancellable = true)
    private void onTitle(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noTitleAndActionbar) ci.cancel();
    }

    @Inject(method = "renderOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void onOverlayMessage(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noAdvancementToast) ci.cancel();
    }

    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void onScoreboard(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noScoreboard) ci.cancel();
    }

    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void onEffects(GuiGraphics graphics, DeltaTracker tick, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (NoRenderCfg.noPotionIcons || NoRenderCfg.noOmenEffect) ci.cancel();
    }

    @Inject(method = "renderTextureOverlay", at = @At("HEAD"), cancellable = true)
    private void onTextureOverlay(GuiGraphics graphics, ResourceLocation texture, float alpha, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        String path = texture.getPath();
        if (NoRenderCfg.noPumpkinOverlay && path.contains("pumpkin")) ci.cancel();
        if (NoRenderCfg.noPowderedSnowOverlay && path.contains("powder_snow")) ci.cancel();
    }
}
