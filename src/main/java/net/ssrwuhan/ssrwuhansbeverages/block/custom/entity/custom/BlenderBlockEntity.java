package net.ssrwuhan.ssrwuhansbeverages.block.custom.entity.custom;

import java.util.Optional;

import org.jspecify.annotations.Nullable;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.ssrwuhan.ssrwuhansbeverages.Menu.BlenderBlockMenu;
import net.ssrwuhan.ssrwuhansbeverages.Menu.customslot.BlenderRecipeInput;
import net.ssrwuhan.ssrwuhansbeverages.block.custom.entity.ModBlockEntities;
import net.ssrwuhan.ssrwuhansbeverages.recipe.BlenderRecipe;
import net.ssrwuhan.ssrwuhansbeverages.recipe.ModRecipes;

public class BlenderBlockEntity extends BlockEntity implements Container, ExtendedMenuProvider<BlockPos> {
    
    // Minecraft Block Entities are weird

    public static final int CONTAINER_SIZE = ( 2 * 2 ) + 1; 
    public NonNullList<ItemStack> inventory = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

    public BlenderBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.BLENDER_BE, worldPosition, blockState);
    }

    // Required methods

    @Override
    public int getContainerSize() {
        return this.getItems().size();
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.getItems().get(slot);
    }

    @Override
    public boolean isEmpty() {
        for(ItemStack stack: this.inventory){
            if(!stack.isEmpty()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack removeItem(int slot, int count) {
        ItemStack result = ContainerHelper.removeItem(inventory, slot, count);

        if(!result.isEmpty()){
            this.setChanged();
        }

        return result;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(inventory, slot);
    }

    @Override
    public void setItem(int slot, ItemStack itemStack) {
        this.inventory.set(slot, itemStack);
        itemStack.limitSize(this.getMaxStackSize(itemStack));
        this.setChanged();
    }

    @Override
    public void clearContent() {
        inventory.set(0, ItemStack.EMPTY);
        inventory.set(1, ItemStack.EMPTY);
        inventory.set(2, ItemStack.EMPTY);
        inventory.set(3, ItemStack.EMPTY);

    }

    public void drops(){
        Containers.dropContents(this.level, this.worldPosition, this.inventory);
    }

   @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        ContainerHelper.loadAllItems(input, this.inventory);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.inventory);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (!level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    // Custom methods

    public NonNullList<ItemStack> getItems() {
        return this.inventory;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new BlenderBlockMenu(containerId, inventory, this, ContainerLevelAccess.create(level, worldPosition));
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.ssrwuhansbeverages.blender");
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if((!getCurrentRecipe().isEmpty())){
            Optional<RecipeHolder<BlenderRecipe>> recipe = getCurrentRecipe();
            ItemStack output = recipe.get().value().assemble(new BlenderRecipeInput(this.inventory.get(0), this.inventory.get(1), this.inventory.get(2), this.inventory.get(3)));
            this.inventory.set(4, output);
        }
        else{
            this.inventory.set(4, ItemStack.EMPTY);
        }
    }

    private Optional<RecipeHolder<BlenderRecipe>> getCurrentRecipe() {
        return ((ServerLevel) level).recipeAccess().getRecipeFor(ModRecipes.BLENDER_BLOCK_RECIPE_TYPE, new BlenderRecipeInput(this.inventory.get(0), this.inventory.get(1), this.inventory.get(2), this.inventory.get(3)), level);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer player) {
        return this.worldPosition;
    }

}
