package dev.espstyle.mixin;
import dev.espstyle.EspClient;
import dev.espstyle.EspConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.Locale;
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
    @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
    private void espstyle$nametag(Entity entity, Text text, MatrixStack matrices,
                                  VertexConsumerProvider vertexConsumers, int light, float tickDelta, CallbackInfo ci) {
        EspConfig cfg = EspClient.config();
        if (cfg == null || !cfg.nametags || !EspClient.shouldEsp(entity)) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        ci.cancel();
        double dist = mc.player.distanceTo(entity);
        boolean npc = mc.getNetworkHandler() == null || mc.getNetworkHandler().getPlayerListEntry(entity.getUuid()) == null;
        MutableText label = Text.empty();
        if (npc && cfg.npcBadge) label.append(Text.literal("@ NPC ").formatted(Formatting.GRAY));
        label.append(Text.literal(entity.getName().getString()).formatted(Formatting.WHITE));
        label.append(Text.literal(" " + String.format(Locale.ROOT, "%.1fm", dist)).formatted(Formatting.GRAY));
        matrices.push();
        matrices.translate(0.0, entity.getHeight() + 0.5, 0.0);
        matrices.multiply(mc.getEntityRenderDispatcher().camera.getRotation());
        matrices.scale(-0.025f, -0.025f, 0.025f);
        float half = mc.textRenderer.getWidth(label) / 2.0f;
        mc.textRenderer.draw(label, -half, 0.0f, 0xFFFFFF, false, matrices.peek().getPositionMatrix(), vertexConsumers, TextRenderer.TextLayerType.NORMAL, 0xC0301018, light);
        matrices.pop();
    }
}
