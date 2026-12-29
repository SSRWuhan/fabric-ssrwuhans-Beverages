package net.ssrwuhan.ssrwuhansbeverages;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModBlockLootTableProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModBlockTagsProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModModelProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModRecipeProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModRegistryDataProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.villager.ModVillagerTradeTags;
import net.ssrwuhan.ssrwuhansbeverages.datagen.villager.ModVillagerTrades;

public class SSRWuhanSBeveragesDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModRegistryDataProvider::new);
		pack.addProvider(ModVillagerTradeTags::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap);
	}

}

