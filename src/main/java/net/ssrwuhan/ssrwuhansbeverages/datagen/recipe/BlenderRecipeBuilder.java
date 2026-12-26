package net.ssrwuhan.ssrwuhansbeverages.datagen.recipe;

import org.jspecify.annotations.Nullable;

import net.minecraft.advancements.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.ssrwuhan.ssrwuhansbeverages.recipe.BlenderRecipe;

public class BlenderRecipeBuilder implements RecipeBuilder{
    private final ItemStackTemplate result;
    private final Ingredient input1;
    private final Ingredient input2;
    private final Ingredient input3;
    private final Ingredient input4;
    private final RecipeCategory category;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder() {};
    private @Nullable String group;

    private BlenderRecipeBuilder(RecipeCategory category, Ingredient input1, Ingredient input2, Ingredient input3, Ingredient input4, ItemStackTemplate result){
        this.input1 = input1;
        this.input2 = input2;
        this.input3 = input3;
        this.input4 = input4;
        this.result = result;
        this.category = category;
    }

    public static BlenderRecipeBuilder BlenderRecipe(RecipeCategory category, Ingredient input1, Ingredient input2, Ingredient input3, Ingredient input4, ItemLike item, int count){
        return new BlenderRecipeBuilder(category, input1, input2, input3, input4, new ItemStackTemplate(item.asItem(), count));
    }

    public static BlenderRecipeBuilder BlenderRecipe(RecipeCategory category, Ingredient input1, Ingredient input2, Ingredient input3, Ingredient input4, ItemLike item){
        return new BlenderRecipeBuilder(category, input1, input2, input3, input4, new ItemStackTemplate(item.asItem()));
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(this.result);
    }

    @Override
    public RecipeBuilder group(@Nullable String group) {
        this.group = group;
        return this;
    }

    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> location) {
        BlenderRecipe recipe = new BlenderRecipe(input1, input2,input3, input4, result);
        output.accept(location, recipe, this.advancementBuilder.build(output, location, this.category));
    }

    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        advancementBuilder.unlockedBy(name, criterion);
        return this;
    }

}
