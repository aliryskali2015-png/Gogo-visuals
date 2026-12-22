package com.gogo.visuals.mixin;

import com.gogo.visuals.GogoVisuals;
import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Inject(method = "getBasicProjectionMatrix", at = @At("RETURN"), cancellable = true)
    private void onGetBasicProjectionMatrix(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        if (!GogoVisuals.stretchEnabled) return;

        Matrix4f matrix = new Matrix4f(cir.getReturnValue());
        matrix.scale(1.0f / GogoVisuals.stretchAmount, 1.0f, 1.0f);
        cir.setReturnValue(matrix);
    }
}
