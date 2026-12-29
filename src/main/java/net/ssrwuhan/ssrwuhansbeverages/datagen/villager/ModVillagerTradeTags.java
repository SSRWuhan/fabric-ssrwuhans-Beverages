package net.ssrwuhan.ssrwuhansbeverages.datagen.villager;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;

public class ModVillagerTradeTags extends FabricTagsProvider<VillagerTrade>{

    public ModVillagerTradeTags(FabricPackOutput output, CompletableFuture<Provider> registryLookupFuture) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
        
    }

    @Override
    protected void addTags(Provider registries) {
        getOrCreateRawBuilder(VillagerTradeTags.WANDERING_TRADER_COMMON)
            .add(TagEntry.element(ModVillagerTrades.WANDERING_TRADER_EMERALD_MANGO_SMOOTHIE.identifier()));
        
        getOrCreateRawBuilder(VillagerTradeTags.WANDERING_TRADER_UNCOMMON)
            .add(TagEntry.element(ModVillagerTrades.WANDERING_TRADER_EMERALD_COFFEE.identifier()));
        
    }

}
