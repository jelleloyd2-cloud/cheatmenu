package nl.cheatmenu.mixin;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import nl.cheatmenu.Module;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {
    /** Xray: alleen ertsen tekenen, al het andere onzichtbaar maken. */
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private static void cheatmenu$xray(BlockState state, BlockView world, BlockPos pos,
                                       Direction side, BlockPos otherPos,
                                       CallbackInfoReturnable<Boolean> cir) {
        if (!Module.XRAY.isEnabled()) return;
        boolean visible = state.isIn(ConventionalBlockTags.ORES) || state.isOf(Blocks.ANCIENT_DEBRIS);
        cir.setReturnValue(visible);
    }
}
