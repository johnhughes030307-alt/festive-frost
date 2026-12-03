package com.festivefrost.client.hud;

import com.festivefrost.client.FestiveConfig;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/** A small candy-cane framed badge counting down the days to Christmas. */
public final class ChristmasCountdownHud {
    private ChristmasCountdownHud() {}

    private static final int BG = 0xC0101A3A;
    private static final int RED = 0xFFCC2234;
    private static final int WHITE = 0xFFFAFCFF;
    private static final int GOLD = 0xFFF6C846;
    private static final int GREEN = 0xFF46C46E;

    public static void extract(GuiGraphicsExtractor graphics, DeltaTracker delta) {
        if (!FestiveConfig.get().showCountdown) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null) return;

        Font font = mc.font;
        Component text = message(LocalDate.now());
        long now = System.currentTimeMillis();

        int x = 4;
        int y = 4;
        int w = font.width(text) + 10;
        int h = font.lineHeight + 7;

        // Panel
        graphics.fill(x, y, x + w, y + h, BG);
        // Candy-cane border
        for (int i = 0; i < w; i++) {
            int c = ((i / 3) % 2 == 0) ? RED : WHITE;
            graphics.fill(x + i, y, x + i + 1, y + 1, c);
            graphics.fill(x + i, y + h - 1, x + i + 1, y + h, c);
        }
        for (int j = 0; j < h; j++) {
            int c = ((j / 3) % 2 == 0) ? RED : WHITE;
            graphics.fill(x, y + j, x + 1, y + j + 1, c);
            graphics.fill(x + w - 1, y + j, x + w, y + j + 1, c);
        }

        int color = isChristmas(LocalDate.now())
                ? (((now / 400) % 2 == 0) ? GOLD : GREEN)   // party mode
                : GOLD;
        graphics.text(font, text, x + 5, y + 4, color, true);
    }

    private static boolean isChristmas(LocalDate today) {
        return today.getMonthValue() == 12 && today.getDayOfMonth() == 25;
    }

    static Component message(LocalDate today) {
        if (isChristmas(today)) {
            return Component.translatable("hud.festivefrost.merry_christmas");
        }
        LocalDate christmas = LocalDate.of(today.getYear(), 12, 25);
        if (today.isAfter(christmas)) {
            christmas = christmas.plusYears(1);
        }
        long days = ChronoUnit.DAYS.between(today, christmas);
        if (days == 1) {
            return Component.translatable("hud.festivefrost.christmas_eve");
        }
        return Component.translatable("hud.festivefrost.days_left", days);
    }
}
