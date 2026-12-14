package net.ssrwuhan.ssrwuhansbeverages;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.client.data.models.ModelProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModBlockLootTableProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModBlockTagsProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModModelProvider;
import net.ssrwuhan.ssrwuhansbeverages.datagen.ModRecipeProvider;

public class SSRWuhanSBeveragesDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}

