package com.festivefrost.registry;

import com.festivefrost.FestiveFrost;
import com.festivefrost.item.MysteryGiftItem;
import java.util.List;
import java.util.function.Function;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

/** All Festive Frost items. */
public final class ModItems {
    private ModItems() {}

    /** Candy Cane: quick snack with a 15s Speed sugar rush. */
    public static final Item CANDY_CANE = register("candy_cane", Item::new,
            new Item.Properties()
                    .food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.2F).alwaysEdible().build(),
                            Consumables.defaultFood()
                                    .consumeSeconds(0.8F)
                                    .onConsume(new ApplyStatusEffectsConsumeEffect(
                                            new MobEffectInstance(MobEffects.SPEED, 20 * 15, 0)))
                                    .build())
                    .component(DataComponents.LORE, lore("candy_cane")));

    /** Gingerbread Cookie: filling festive food. */
    public static final Item GINGERBREAD_COOKIE = register("gingerbread_cookie", Item::new,
            new Item.Properties()
                    .food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build())
                    .component(DataComponents.LORE, lore("gingerbread_cookie")));

    /** Hot Cocoa: drink that warms you up (Regeneration + Fire Resistance). */
    public static final Item HOT_COCOA = register("hot_cocoa", Item::new,
            new Item.Properties()
                    .stacksTo(16)
                    .usingConvertsTo(Items.BOWL)
                    .food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).alwaysEdible().build(),
                            Consumables.defaultDrink()
                                    .onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                                            new MobEffectInstance(MobEffects.REGENERATION, 20 * 6, 0),
                                            new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 30, 0))))
                                    .build())
                    .component(DataComponents.LORE, lore("hot_cocoa")));

    /** Mystery Gift: right-click to unwrap a random present. */
    public static final Item MYSTERY_GIFT = register("mystery_gift", MysteryGiftItem::new,
            new Item.Properties()
                    .stacksTo(16)
                    .rarity(Rarity.UNCOMMON)
                    .component(DataComponents.LORE, lore("mystery_gift")));

    /** Festive Star: a shiny tree-topper collectible (crafting ingredient). */
    public static final Item FESTIVE_STAR = register("festive_star", Item::new,
            new Item.Properties()
                    .rarity(Rarity.RARE)
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                    .component(DataComponents.LORE, lore("festive_star")));

    private static ItemLore lore(String name) {
        return new ItemLore(List.of(
                Component.translatable("item.festivefrost." + name + ".lore").withStyle(ChatFormatting.GRAY)));
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, FestiveFrost.id(name));
        Item item = factory.apply(properties.setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    public static void initialize() {
        // Loads the class so the static fields above register.
    }
}
