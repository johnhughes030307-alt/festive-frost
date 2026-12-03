package com.festivefrost;

import com.festivefrost.registry.ModBlocks;
import com.festivefrost.registry.ModCreativeTab;
import com.festivefrost.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Festive Frost — a Christmas mod for Minecraft Java 26.2.
 * Common (both client and server) entrypoint.
 */
public final class FestiveFrost implements ModInitializer {
    public static final String MOD_ID = "festivefrost";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Blocks first: their BlockItems are registered alongside them.
        ModBlocks.initialize();
        ModItems.initialize();
        ModCreativeTab.initialize();
        LOGGER.info("Festive Frost loaded - Merry Christmas!");
    }
}
