package net.ssrwuhan.ssrwuhansbeverages.recipe;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;

public class ModRecipes {
    
    public static final RecipeSerializer<BlenderRecipe> BLENDER_BLOCK_RECIPE_SERIALIZER = Registry.register(
        BuiltInRegistries.RECIPE_SERIALIZER,
        Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "blender_recipe_serializer"),
        new RecipeSerializer<>(BlenderRecipe.CODEC, BlenderRecipe.STREAM_CODEC)
    );

    public static final RecipeType<BlenderRecipe> BLENDER_BLOCK_RECIPE_TYPE = Registry.register(
        BuiltInRegistries.RECIPE_TYPE,
        Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "blender_recipe_type"),
        new RecipeType<BlenderRecipe> () { }
    );

    public static void registerModRecipies(){
        SSRWuhanSBeverages.LOGGER.info("Registering ModRecipies for " + SSRWuhanSBeverages.MOD_ID);
    }

}
