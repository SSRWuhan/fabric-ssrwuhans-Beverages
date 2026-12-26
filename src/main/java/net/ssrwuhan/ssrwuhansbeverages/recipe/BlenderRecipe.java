package net.ssrwuhan.ssrwuhansbeverages.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.Menu.customslot.BlenderRecipeInput;


public record BlenderRecipe(Ingredient input1, Ingredient input2, Ingredient input3, Ingredient input4, ItemStackTemplate result) implements Recipe<BlenderRecipeInput> {

    public ItemStackTemplate getResult(){
        return this.result;
    }

    public Ingredient getInput1(){
        return this.input1;
    }
    
    public Ingredient getInput2(){
        return this.input2;
    }

    public Ingredient getInput3(){
        return this.input3;
    }

    public Ingredient getInput4(){
        return this.input4;
    }
    
    @Override
    public ItemStack assemble(BlenderRecipeInput input) {
        return this.result.create().copy();
    }

    @Override
    public RecipeSerializer<? extends Recipe<BlenderRecipeInput>> getSerializer() {
        return ModRecipes.BLENDER_BLOCK_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<BlenderRecipeInput>> getType() {
        return ModRecipes.BLENDER_BLOCK_RECIPE_TYPE;
    }

    @Override
    public String group() {
        return "SSRWuhan's Beverages";
    }

    @Override
    public boolean matches(BlenderRecipeInput input, Level level) {
        if(level.isClientSide()){
            return false;
        }

        return this.input1.test(input.getItem(0)) && this.input2.test(input.getItem(1)) && this.input3.test(input.getItem(2)) && this.input4.test(input.getItem(3));
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    public static final MapCodec<BlenderRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
         instance.group(
            Ingredient.CODEC.fieldOf("input 1").forGetter(BlenderRecipe::getInput1),
            Ingredient.CODEC.fieldOf("input 2").forGetter(BlenderRecipe::getInput2),
            Ingredient.CODEC.fieldOf("input 3").forGetter(BlenderRecipe::getInput3),
            Ingredient.CODEC.fieldOf("input 4").forGetter(BlenderRecipe::getInput4),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(BlenderRecipe::getResult)
         ).apply(instance,  BlenderRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, BlenderRecipe> STREAM_CODEC = StreamCodec.composite(
        Ingredient.CONTENTS_STREAM_CODEC,
        BlenderRecipe::getInput1,
        Ingredient.CONTENTS_STREAM_CODEC,
        BlenderRecipe::getInput2,
        Ingredient.CONTENTS_STREAM_CODEC,
        BlenderRecipe::getInput3,
        Ingredient.CONTENTS_STREAM_CODEC,
        BlenderRecipe::getInput4,
        ItemStackTemplate.STREAM_CODEC,
        BlenderRecipe::getResult,
        BlenderRecipe::new
    );

    
    
}
