package de.example.everythingburns;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;

public final class EverythingBurns implements ModInitializer {
    // Vanilla wooden-plank-like values: burn chance 5, spread chance 20.
    private static final int BURN_CHANCE = 5;
    private static final int SPREAD_CHANCE = 20;

    @Override
    public void onInitialize() {
        FlammableBlockRegistry flammable = FlammableBlockRegistry.getDefaultInstance();

        // Iterate after vanilla and other mods have registered their blocks.
        for (Block block : Registries.BLOCK) {
            flammable.add(block, BURN_CHANCE, SPREAD_CHANCE);
        }
    }
}
