package dev.espstyle.mixin;
import dev.espstyle.EspClient;
import dev.espstyle.EspTextures;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    @Inject(method = "getRenderLayer", at = @At("HEAD"), cancellable = true)
    private void espstyle$chams(LivingEntity entity, boolean showBody, boolean translucent, boolean showOutline, CallbackInfoReturnable<RenderLayer> cir) {
        if (EspClient.shouldEsp(entity)) cir.setReturnValue(RenderLayer.getEntityTranslucentCull(EspTextures.FILL));
    }
    @Inject(method = "hasLabel", at = @At("HEAD"), cancellable = true)
    private void espstyle$forceLabel(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (EspClient.config() != null && EspClient.config().nametags && EspClient.shouldEsp(entity)) cir.setReturnValue(true);
    }
}