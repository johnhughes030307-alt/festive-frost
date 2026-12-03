package com.festivefrost.client;

import com.festivefrost.FestiveFrost;
import com.festivefrost.client.hud.ChristmasCountdownHud;
import com.festivefrost.client.hud.HotbarLightsHud;
import com.festivefrost.client.hud.SnowfallHud;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

/** Client entrypoint: festive HUD layers. */
public final class FestiveFrostClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        FestiveConfig.load();

        // String lights sit right on top of the vanilla hotbar.
        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR,
                FestiveFrost.id("hotbar_lights"), HotbarLightsHud::extract);

        // Snow drifts over everything, then the countdown badge on top.
        HudElementRegistry.addLast(FestiveFrost.id("snowfall"), SnowfallHud::extract);
        HudElementRegistry.addLast(FestiveFrost.id("christmas_countdown"), ChristmasCountdownHud::extract);
    }
}
