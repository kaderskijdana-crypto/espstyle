package dev.espstyle;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
public final class EspTextures {
    public static final Identifier FILL = Identifier.of("espstyle", "esp_fill");
    private EspTextures() {}
    public static void refresh(int rgb, int alpha) {
        NativeImage img = new NativeImage(16, 16, false);
        int abgr = (alpha << 24) | ((rgb & 0xFF) << 16) | (rgb & 0xFF00) | ((rgb >> 16) & 0xFF);
        img.fillRect(0, 0, 16, 16, abgr);
        MinecraftClient.getInstance().getTextureManager()
                .registerTexture(FILL, new NativeImageBackedTexture(img));
    }
}
