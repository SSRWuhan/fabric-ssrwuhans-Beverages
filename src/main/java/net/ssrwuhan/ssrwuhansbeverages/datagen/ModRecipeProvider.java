package net.ssrwuhan.ssrwuhansbeverages.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.ssrwuhan.ssrwuhansbeverages.Item.ModItems;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;

public class ModRecipeProvider extends FabricRecipeProvider{

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public String getName() {
        return "SSRWuhans Beverages Recipes";
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output){
            @Override
            public void buildRecipes(){
                shaped(RecipeCategory.MISC, ModBlocks.BLENDER_BLOCK)
                    .pattern("III")
                    .pattern("GGG")
                    .pattern("IRI")
                    .define('I', Items.IRON_INGOT)
                    .define('G', Items.GLASS)
                    .define('R', Items.REDSTONE)
                    .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                    .group("ssrwuhansbeverages")
                    .save(output);;
            }
        };
    }

}
