package com.festivefrost.item;

import com.festivefrost.registry.ModBlocks;
import com.festivefrost.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * A wrapped present. Right-click to unwrap one random reward.
 * Rolls are weighted: mostly treats, sometimes treasure, and once in a while... coal.
 */
public class MysteryGiftItem extends Item {

    public MysteryGiftItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack gift = player.getItemInHand(hand);

        if (level instanceof ServerLevel server) {
            ItemStack reward = roll(server.getRandom());
            if (!player.getInventory().add(reward)) {
                player.drop(reward, false);
            }

            double x = player.getX();
            double y = player.getY() + 1.0;
            double z = player.getZ();
            server.sendParticles(ParticleTypes.HAPPY_VILLAGER, x, y, z, 14, 0.45, 0.45, 0.45, 0.05);
            server.sendParticles(ParticleTypes.SNOWFLAKE, x, y + 0.4, z, 20, 0.5, 0.3, 0.5, 0.02);
            server.playSound(null, x, y, z, SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.5F, 1.6F);

            gift.consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }

    /** Weighted reward table (total weight 100). */
    private static ItemStack roll(RandomSource random) {
        int r = random.nextInt(100);
        if (r < 18) return new ItemStack(ModItems.CANDY_CANE, 2 + random.nextInt(3));
        if (r < 34) return new ItemStack(ModItems.GINGERBREAD_COOKIE, 2 + random.nextInt(3));
        if (r < 44) return new ItemStack(ModItems.HOT_COCOA, 1);
        if (r < 54) return new ItemStack(ornament(random), 2 + random.nextInt(3));
        if (r < 62) return new ItemStack(Items.COOKIE, 4 + random.nextInt(5));
        if (r < 70) return new ItemStack(Items.SNOWBALL, 16);
        if (r < 78) return new ItemStack(Items.GOLD_INGOT, 1 + random.nextInt(3));
        if (r < 85) return new ItemStack(Items.EMERALD, 1 + random.nextInt(2));
        if (r < 90) return new ItemStack(ModItems.FESTIVE_STAR, 1);
        if (r < 94) return new ItemStack(Items.DIAMOND, 1);
        return new ItemStack(Items.COAL, 1); // naughty list!
    }

    private static Item ornament(RandomSource random) {
        return switch (random.nextInt(3)) {
            case 0 -> ModBlocks.RED_ORNAMENT_BLOCK.asItem();
            case 1 -> ModBlocks.GOLD_ORNAMENT_BLOCK.asItem();
            default -> ModBlocks.BLUE_ORNAMENT_BLOCK.asItem();
        };
    }
}
