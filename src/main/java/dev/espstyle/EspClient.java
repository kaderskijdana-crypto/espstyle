package dev.espstyle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.lwjgl.glfw.GLFW;
public final class EspClient implements ClientModInitializer {
    private static EspConfig config;
    private static boolean textureLoaded;
    public static EspConfig config() { return config; }
    @Override public void onInitializeClient() {
        config = EspConfig.load();
        KeyBinding toggle = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.espstyle.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_BRACKET, "category.espstyle"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggle.wasPressed()) { config.enabled = !config.enabled; config.save(); textureLoaded = false; }
            if (config.enabled && !textureLoaded && client.player != null) { EspTextures.refresh(config.fillColor, config.fillAlpha); textureLoaded = true; }
        });
    }
    public static boolean shouldEsp(Entity entity) {
        if (config == null || !config.enabled) return false;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return false;
        if (!(entity instanceof PlayerEntity) || entity == mc.player) return false;
        if (!entity.isAlive()) return false;
        return entity.distanceTo(mc.player) <= config.maxDistance;
    }
}