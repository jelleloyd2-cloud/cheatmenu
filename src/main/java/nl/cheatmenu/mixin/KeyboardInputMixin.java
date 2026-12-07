package nl.cheatmenu.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import nl.cheatmenu.Module;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin extends Input {
    /** Bij Freecam staat de speler stil terwijl de camera vliegt. */
    @Inject(method = "tick", at = @At("TAIL"))
    private void cheatmenu$freezePlayer(boolean slowDown, float slowDownFactor, CallbackInfo ci) {
        if (Module.FREECAM.isEnabled()) {
            movementForward = 0;
            movementSideways = 0;
            jumping = false;
            sneaking = false;
        }
    }
}
