package com.festivefrost.client;

import com.festivefrost.FestiveFrost;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Client settings, stored in .minecraft/config/festivefrost.json.
 * Edit the file and restart the game to apply.
 */
public final class FestiveConfig {
    /** Show the "days until Christmas" badge in the top-left corner. */
    public boolean showCountdown = true;
    /** Gentle snowflakes drifting down the screen. */
    public boolean snowfall = true;
    /** How many snowflakes (10-200). */
    public int snowflakeCount = 45;
    /** Twinkling string lights along the top of the hotbar. */
    public boolean hotbarLights = true;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static FestiveConfig instance = new FestiveConfig();

    public static FestiveConfig get() {
        return instance;
    }

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(FestiveFrost.MOD_ID + ".json");
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                FestiveConfig loaded = GSON.fromJson(reader, FestiveConfig.class);
                if (loaded != null) {
                    instance = loaded;
                }
            } catch (Exception e) {
                FestiveFrost.LOGGER.warn("Could not read {}, using defaults", path, e);
            }
        }
        instance.snowflakeCount = Math.max(10, Math.min(200, instance.snowflakeCount));
        save(path);
    }

    private static void save(Path path) {
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                GSON.toJson(instance, writer);
            }
        } catch (IOException e) {
            FestiveFrost.LOGGER.warn("Could not write {}", path, e);
        }
    }
}
