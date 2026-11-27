package dev.espstyle.mixin;
import dev.espstyle.EspClient;
import dev.espstyle.EspPulse;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void espstyle$forceGlow(CallbackInfoReturnable<Boolean> cir) {
        if (EspClient.shouldEsp((Entity) (Object) this)) cir.setReturnValue(true);
    }
    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void espstyle$glowColor(CallbackInfoReturnable<Integer> cir) {
        if (EspClient.shouldEsp((Entity) (Object) this)) cir.setReturnValue(EspPulse.getGlowColor(EspClient.config()));
    }
}
