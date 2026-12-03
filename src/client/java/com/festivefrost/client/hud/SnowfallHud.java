package com.festivefrost.client.hud;

import com.festivefrost.client.FestiveConfig;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/**
 * Soft snowflakes drifting down the HUD. Purely cosmetic and stateless:
 * every flake's position is a function of time, so there is nothing to tick.
 */
public final class SnowfallHud {
    private SnowfallHud() {}

    public static void extract(GuiGraphicsExtractor graphics, DeltaTracker delta) {
        FestiveConfig cfg = FestiveConfig.get();
        if (!cfg.snowfall) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null) return;

        int w = mc.getWindow().getGuiScaledWidth();
        int h = mc.getWindow().getGuiScaledHeight();
        double t = System.currentTimeMillis() / 1000.0;

        for (int i = 0; i < cfg.snowflakeCount; i++) {
            // Cheap deterministic per-flake randomness.
            double r1 = hash(i * 3 + 1);
            double r2 = hash(i * 3 + 2);
            double r3 = hash(i * 3 + 3);

            double fallSpeed = 8 + r1 * 14;          // gui px per second
            double sway = 3 + r2 * 6;
            int size = r3 > 0.75 ? 2 : 1;
            int alpha = (int) (90 + r2 * 110);

            double span = h + 10;
            double y = ((r3 * span) + t * fallSpeed) % span - 5;
            double x = (r1 * w) + Math.sin(t * (0.6 + r2) + i) * sway;
            x = ((x % w) + w) % w;

            int ix = (int) x;
            int iy = (int) y;
            int color = (alpha << 24) | 0xF4F8FF;
            graphics.fill(ix, iy, ix + size, iy + size, color);
        }
    }

    private static double hash(int n) {
        long x = n * 0x9E3779B97F4A7C15L;
        x ^= (x >>> 31);
        x *= 0xBF58476D1CE4E5B9L;
        x ^= (x >>> 29);
        return (x >>> 11) / (double) (1L << 53);
    }
}
