package com.festivefrost.registry;

import com.festivefrost.FestiveFrost;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** All Festive Frost blocks (each also gets a BlockItem). */
public final class ModBlocks {
    private ModBlocks() {}

    public static final Block CANDY_CANE_BLOCK = register("candy_cane_block", Block::new,
            BlockBehaviour.Properties.of().strength(0.8F).sound(SoundType.STONE));

    public static final Block GINGERBREAD_BLOCK = register("gingerbread_block", Block::new,
            BlockBehaviour.Properties.of().strength(1.0F).sound(SoundType.WOOD));

    public static final Block PRESENT_BLOCK = register("present_block", Block::new,
            BlockBehaviour.Properties.of().strength(0.8F).sound(SoundType.WOOL));

    public static final Block RED_ORNAMENT_BLOCK = ornament("red_ornament_block");
    public static final Block GOLD_ORNAMENT_BLOCK = ornament("gold_ornament_block");
    public static final Block BLUE_ORNAMENT_BLOCK = ornament("blue_ornament_block");

    /** Glowing glass baubles — light level 12, glassy sound. */
    private static Block ornament(String name) {
        return register(name, Block::new,
                BlockBehaviour.Properties.of()
                        .strength(0.3F)
                        .sound(SoundType.GLASS)
                        .lightLevel(state -> 12));
    }

    private static Block register(String name,
                                  Function<BlockBehaviour.Properties, Block> factory,
                                  BlockBehaviour.Properties properties) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, FestiveFrost.id(name));
        Block block = factory.apply(properties.setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, FestiveFrost.id(name));
        BlockItem item = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return block;
    }

    public static void initialize() {
        // Loads the class so the static fields above register.
    }
}
