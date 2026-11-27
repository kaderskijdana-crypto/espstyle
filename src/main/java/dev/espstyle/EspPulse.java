package dev.espstyle;
public final class EspPulse {
    private EspPulse() {}
    public static double phase(EspConfig cfg) {
        if (!cfg.pulseEnabled) return 1.0;
        long periodMs = Math.max(100L, (long) (cfg.pulsePeriod * 1000.0));
        double t = (System.currentTimeMillis() % periodMs) / (double) periodMs;
        return 0.5 * (1.0 + Math.sin(2.0 * Math.PI * t));
    }
    public static int getGlowColor(EspConfig cfg) {
        double k = (cfg.glowAlphaMin + phase(cfg) * (cfg.glowAlphaMax - cfg.glowAlphaMin)) / 255.0;
        int r = (int) (((cfg.glowColor >> 16) & 0xFF) * k);
        int g = (int) (((cfg.glowColor >> 8) & 0xFF) * k);
        int b = (int) ((cfg.glowColor & 0xFF) * k);
        return (r << 16) | (g << 8) | b;
    }
}