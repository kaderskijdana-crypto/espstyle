package dev.espstyle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
public final class EspConfig {
    public boolean enabled = false;
    public int glowColor = 0x7FD4FF;
    public int fillColor = 0x7FD4FF;
    public int fillAlpha = 110;
    public boolean pulseEnabled = true;
    public int glowAlphaMin = 180;
    public int glowAlphaMax = 255;
    public double pulsePeriod = 2.0;
    public boolean nametags = true;
    public boolean npcBadge = true;
    public double maxDistance = 64.0;
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("espstyle.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static EspConfig load() {
        try { if (Files.exists(PATH)) { EspConfig c = GSON.fromJson(Files.readString(PATH), EspConfig.class); if (c != null) { c.sanitize(); return c; } } } catch (Exception ignored) {}
        EspConfig c = new EspConfig(); c.save(); return c;
    }
    public void save() { try { Files.createDirectories(PATH.getParent()); Files.writeString(PATH, GSON.toJson(this)); } catch (Exception ignored) {} }
    private void sanitize() {
        glowColor &= 0xFFFFFF; fillColor &= 0xFFFFFF;
        fillAlpha = Math.max(0, Math.min(255, fillAlpha));
        glowAlphaMin = Math.max(0, Math.min(255, glowAlphaMin));
        glowAlphaMax = Math.max(0, Math.min(255, glowAlphaMax));
        if (glowAlphaMin > glowAlphaMax) { int t = glowAlphaMin; glowAlphaMin = glowAlphaMax; glowAlphaMax = t; }
        pulsePeriod = Math.max(0.1, Math.min(10.0, pulsePeriod));
        maxDistance = Math.max(1.0, Math.min(256.0, maxDistance));
    }
}