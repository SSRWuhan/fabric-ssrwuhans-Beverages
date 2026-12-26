package net.ssrwuhan.ssrwuhansbeverages.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.ssrwuhan.ssrwuhansbeverages.Item.ModItems;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;

public class ModModelProvider extends FabricModelProvider{

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.BLENDER_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.MANGO_SMOOTHIE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.APPLE_SMOOTHIE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.APPLE_JUICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WATERMELON_JUICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WATERMELON_SMOOTHIE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PUMPKIN_SMOOTHIE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHOCOLATE_MILK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COFFEE, ModelTemplates.FLAT_ITEM);
    }
}