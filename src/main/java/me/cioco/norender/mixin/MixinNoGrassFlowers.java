package me.cioco.norender.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import me.cioco.norender.config.NoRenderCfg;
import me.cioco.norender.util.NoRenderUtil;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelBlockRenderer.class)
public class MixinNoGrassFlowers {

    @Inject(method = "tesselateBlock", at = @At("HEAD"), cancellable = true)
    private void skipGrassAndFlowers(BlockAndTintGetter level, BakedModel model, BlockState blockState, BlockPos pos,
                                     PoseStack poseStack, VertexConsumer consumer, boolean checkSides,
                                     RandomSource random, long seed, int packedLight, CallbackInfo ci) {
        if (!NoRenderUtil.isGameReady()) return;
        if (!NoRenderCfg.noGrassAndFlowers) return;

        if (blockState.is(BlockTags.FLOWERS)
                || blockState.is(BlockTags.SMALL_FLOWERS)
                || blockState.is(BlockTags.REPLACEABLE_BY_TREES)
                || blockState.is(BlockTags.REPLACEABLE)
                || blockState.is(Blocks.SHORT_GRASS)
                || blockState.is(Blocks.TALL_GRASS)
                || blockState.is(Blocks.FERN)
                || blockState.is(Blocks.LARGE_FERN)
                || blockState.is(Blocks.DEAD_BUSH)) {
            if (blockState.is(BlockTags.LEAVES)) return;
            if (blockState.getBlock() instanceof SnowLayerBlock) return;
            ci.cancel();
        }
    }
}
