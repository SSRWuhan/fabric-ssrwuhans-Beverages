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
import net.minecraft.world.item.crafting.Ingredient;
import net.ssrwuhan.ssrwuhansbeverages.Item.ModItems;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;
import net.ssrwuhan.ssrwuhansbeverages.datagen.recipe.BlenderRecipeBuilder;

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

                    BlenderRecipeBuilder.BlenderRecipe(RecipeCategory.MISC, Ingredient.of(Items.APPLE), Ingredient.of(Items.APPLE), Ingredient.of(Items.GLASS_BOTTLE), Ingredient.of(Items.GLASS_BOTTLE), ModItems.APPLE_JUICE, 2)
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .save(output, "ssrwuhansbeverages:apple_juice_recipe");

                    BlenderRecipeBuilder.BlenderRecipe(RecipeCategory.MISC, Ingredient.of(Items.APPLE), Ingredient.of(Items.MILK_BUCKET), Ingredient.of(Items.GLASS_BOTTLE), Ingredient.of(Items.GLASS_BOTTLE), ModItems.APPLE_SMOOTHIE, 2)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .save(output, "ssrwuhansbeverages:apple_smoothie_recipe");

                    BlenderRecipeBuilder.BlenderRecipe(RecipeCategory.MISC, Ingredient.of(Items.MELON_SLICE), Ingredient.of(Items.MELON_SLICE), Ingredient.of(Items.GLASS_BOTTLE), Ingredient.of(Items.GLASS_BOTTLE), ModItems.WATERMELON_JUICE, 2)
                        .unlockedBy(getHasName(Items.MELON_SLICE), has(Items.MELON_SLICE))
                        .save(output, "ssrwuhansbeverages:watermelon_juice_recipe");

                    BlenderRecipeBuilder.BlenderRecipe(RecipeCategory.MISC, Ingredient.of(Items.MELON_SLICE), Ingredient.of(Items.MILK_BUCKET), Ingredient.of(Items.GLASS_BOTTLE), Ingredient.of(Items.GLASS_BOTTLE), ModItems.WATERMELON_SMOOTHIE, 2)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .save(output, "ssrwuhansbeverages:watermelon_smoothie_recipe");
                    
                    BlenderRecipeBuilder.BlenderRecipe(RecipeCategory.MISC, Ingredient.of(Items.PUMPKIN), Ingredient.of(Items.MILK_BUCKET), Ingredient.of(Items.GLASS_BOTTLE), Ingredient.of(Items.GLASS_BOTTLE), ModItems.PUMPKIN_SMOOTHIE, 2)
                        .unlockedBy(getHasName(Items.MILK_BUCKET), has(Items.MILK_BUCKET))
                        .save(output, "ssrwuhansbeverages:pumpkin_smoothie_recipe");
                    
                    BlenderRecipeBuilder.BlenderRecipe(RecipeCategory.MISC, Ingredient.of(Items.COCOA_BEANS), Ingredient.of(Items.MILK_BUCKET), Ingredient.of(Items.GLASS_BOTTLE), Ingredient.of(Items.GLASS_BOTTLE), ModItems.CHOCOLATE_MILK, 2)
                        .unlockedBy(getHasName(Items.COCOA_BEANS), has(Items.COCOA_BEANS))
                        .save(output, "ssrwuhansbeverages:chocolate_milk_recipe");
            }
        };
    }

}
