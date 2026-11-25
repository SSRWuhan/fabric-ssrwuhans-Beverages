package net.ssrwuhan.ssrwuhansbeverages;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.ssrwuhan.ssrwuhansbeverages.Item.ModItems;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;
import net.ssrwuhan.ssrwuhansbeverages.creativemodetab.ModCreativeModeTab;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SSRWuhanSBeverages implements ModInitializer {
	public static final String MOD_ID = "ssrwuhansbeverages";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTab.registerModCreativeModeTab();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
