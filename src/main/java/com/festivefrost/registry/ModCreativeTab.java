package com.festivefrost.registry;

import com.festivefrost.FestiveFrost;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/** The "Festive Frost" creative inventory tab. */
public final class ModCreativeTab {
    private ModCreativeTab() {}

    public static final ResourceKey<CreativeModeTab> KEY =
            ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), FestiveFrost.id("festive_frost"));

    public static final CreativeModeTab TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.MYSTERY_GIFT))
            .title(Component.translatable("itemGroup.festivefrost"))
            .displayItems((params, output) -> {
                output.accept(ModItems.MYSTERY_GIFT);
                output.accept(ModItems.CANDY_CANE);
                output.accept(ModItems.GINGERBREAD_COOKIE);
                output.accept(ModItems.HOT_COCOA);
                output.accept(ModItems.FESTIVE_STAR);
                output.accept(ModBlocks.PRESENT_BLOCK);
                output.accept(ModBlocks.CANDY_CANE_BLOCK);
                output.accept(ModBlocks.GINGERBREAD_BLOCK);
                output.accept(ModBlocks.RED_ORNAMENT_BLOCK);
                output.accept(ModBlocks.GOLD_ORNAMENT_BLOCK);
                output.accept(ModBlocks.BLUE_ORNAMENT_BLOCK);
            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, KEY, TAB);
    }
}
