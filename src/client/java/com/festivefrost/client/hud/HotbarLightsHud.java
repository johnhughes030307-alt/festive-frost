package com.festivefrost.client.hud;

import com.festivefrost.client.FestiveConfig;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

/** A strand of twinkling Christmas lights draped along the top of the hotbar. */
public final class HotbarLightsHud {
    private HotbarLightsHud() {}

    private static final int[] BULBS = {
            0xFFE8343F, // red
            0xFF3BD16F, // green
            0xFFFFD23F, // gold
            0xFF4F8CFF, // blue
    };
    private static final int WIRE = 0xFF123A22;

    public static void extract(GuiGraphicsExtractor graphics, DeltaTracker delta) {
        if (!FestiveConfig.get().hotbarLights) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null || mc.player.isSpectator()) return;

        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();
        int left = screenW / 2 - 91;
        int top = screenH - 22;
        long now = System.currentTimeMillis();

        // Sagging wire: one dip per hotbar slot.
        for (int x = 0; x < 182; x++) {
            int local = x % 20;
            int sag = (local > 4 && local < 16) ? 1 : 0;
            // Wire runs in the 2px gap between the XP bar and the hotbar.
            graphics.fill(left + x, top - 2 + sag, left + x + 1, top - 1 + sag, WIRE);
        }

        // One bulb hanging from the middle of each slot's dip.
        for (int i = 0; i < 9; i++) {
            int bx = left + i * 20 + 9;
            int by = top;
            int color = BULBS[i % BULBS.length];

            // Each bulb twinkles on its own rhythm.
            double phase = (now / 450.0) + i * 1.7;
            boolean bright = Math.sin(phase) > -0.35;
            int body = bright ? color : dim(color);

            graphics.fill(bx, by - 1, bx + 2, by, 0xFF3A3A3A);      // socket
            graphics.fill(bx, by, bx + 2, by + 3, body);             // bulb (2x3)
            if (bright) {
                graphics.fill(bx, by, bx + 1, by + 1, 0xFFFFFFFF);   // sparkle
                graphics.fill(bx - 1, by, bx, by + 3, glow(color));  // soft halo
                graphics.fill(bx + 2, by, bx + 3, by + 3, glow(color));
            }
        }
    }

    private static int dim(int argb) {
        int r = ((argb >> 16) & 0xFF) / 3;
        int g = ((argb >> 8) & 0xFF) / 3;
        int b = (argb & 0xFF) / 3;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int glow(int argb) {
        return (argb & 0x00FFFFFF) | 0x55000000;
    }
}
