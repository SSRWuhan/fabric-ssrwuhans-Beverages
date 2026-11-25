package net.ssrwuhan.ssrwuhansbeverages.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {

    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<Provider> registriesFuture) {
        super(packOutput, registriesFuture);
        
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.BLENDER_BLOCK);
    }

}
