package net.ssrwuhan.ssrwuhansbeverages.Menu;

import java.util.Optional;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.Menu.customslot.BlenderRecipeInput;
import net.ssrwuhan.ssrwuhansbeverages.Menu.customslot.CraftingResultSlot;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;
import net.ssrwuhan.ssrwuhansbeverages.block.custom.entity.custom.BlenderBlockEntity;
import net.ssrwuhan.ssrwuhansbeverages.recipe.BlenderRecipe;
import net.ssrwuhan.ssrwuhansbeverages.recipe.ModRecipes;

public class BlenderBlockMenu extends AbstractContainerMenu{

    private static final int SLOT_ROWS = 2;
    private static final int SLOT_COLUMNS = 2;
    private static final int SLOTS_COUNT = SLOT_ROWS * SLOT_COLUMNS;

    private static final int CONTAINER_START = 0;
    private static final int CONTAINER_END = SLOTS_COUNT + 1;
    private static final int INVENTORY_START = CONTAINER_END;
    private static final int INVENTORY_END = INVENTORY_START + Inventory.INVENTORY_SIZE;

    private static final int CONTAINER_START_X = 25;
    private static final int CONTAINER_START_Y = 23;
    private static final int INVENTORY_START_X = 6;
    private static final int INVENTORY_START_Y = 85;

    private final Container input;

    // private final ResultContainer result = new ResultContainer();

    private final ContainerLevelAccess access;
    private final Player player;
    private final BlenderBlockEntity blockEntity;

    public BlenderBlockMenu(final int containerId, final Inventory inventory, BlockPos pos) {
        this(containerId, inventory, inventory.player.level().getBlockEntity(pos), ContainerLevelAccess.NULL);
    }

    public BlenderBlockMenu(final int containerId, final Inventory inventory, BlockEntity entity, ContainerLevelAccess access) {
        
        super(ModMenuTypes.BLENDER_BLOCK_MENU, containerId);

        blockEntity = (BlenderBlockEntity) entity;
        this.input = blockEntity;

        checkContainerSize(input, SLOTS_COUNT);
        SSRWuhanSBeverages.LOGGER.info("ok ................................... from Menu's constructor.............");
        this.access = access;
        this.player = inventory.player;
        
        input.startOpen(inventory.player);
        this.add2x2GridSlots();
        addSlot(new CraftingResultSlot(this, this.result, 0, 128, 31));
        this.addStandardInventorySlots(inventory, INVENTORY_START_X, INVENTORY_START_Y);
        // tick(null, BlockPos.ZERO, null);

    }

    private void add2x2GridSlots() {
        for(int y = 0; y < SLOT_COLUMNS; y++){
            for(int x = 0; x < SLOT_ROWS; x++){
                final int slot = x + y * SLOT_COLUMNS;
                this.addSlot(new Slot(
                    this.input,
                    slot,
                    CONTAINER_START_X + x * SLOT_SIZE,
                    CONTAINER_START_Y + y * SLOT_SIZE
                ));
            }
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {

        Slot slot = this.slots.get(slotIndex);

        if(!slot.hasItem()){
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        ItemStack clicked = stack.copy();

        if(slotIndex < CONTAINER_END){
            if(!this.moveItemStackTo(stack, INVENTORY_START, INVENTORY_END, true)){
                return ItemStack.EMPTY;
            }
        }else{
            if(!this.moveItemStackTo(stack, CONTAINER_START, CONTAINER_END, false)){
                return ItemStack.EMPTY;
            }
        }

        if(stack.isEmpty()){
            slot.setByPlayer(ItemStack.EMPTY);
        }else{
            slot.setChanged();
        }
        slot.onTake(player, stack);
        return clicked;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(this.access, player, ModBlocks.BLENDER_BLOCK);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.access.execute((level, blockPos) -> this.clearContainer(player, this.input));
    }
    /// check this method
    public void onTake(final Player player, final ItemStack stack){
        stack.onCraftedBy(player, stack.getCount());
        for (int i = 0; i < SLOTS_COUNT; i++) {
            this.input.removeItem(i, 1);
        }
        SSRWuhanSBeverages.LOGGER.info("ok ................................... from Menu.............");
    }

    @Override
    public void slotsChanged(Container container) {
        super.slotsChanged(container);
        SSRWuhanSBeverages.LOGGER.info("ok ................................... from Menu's SlotChanged'.............");
        this.access.execute((level, blockPos) -> {
            if( level instanceof ServerLevel serverLevel && container == this.input ){
                BlenderRecipeInput recipeInput = new BlenderRecipeInput(this.input.getItem(0), this.input.getItem(1), this.input.getItem(2), this.input.getItem(3));
                Optional<RecipeHolder<BlenderRecipe>> prob_recipe = serverLevel.recipeAccess().getRecipeFor(ModRecipes.BLENDER_BLOCK_RECIPE_TYPE, recipeInput, serverLevel);
                ItemStack result = ItemStack.EMPTY;

                if (prob_recipe.isPresent()) {
                    RecipeHolder<BlenderRecipe> recipeholder = prob_recipe.get();
                    BlenderRecipe recipe = recipeholder.value();

                    if (this.result.setRecipeUsed((ServerPlayer) this.player, recipeholder)) {
                        ItemStack recipeResult = recipe.assemble(recipeInput);

                        if (recipeResult.isItemEnabled(level.enabledFeatures())) {
                            result = recipeResult;
                        }
                    }
                }
                else{
                    this.result.setRecipeUsed((ServerPlayer) this.player, null);
                    }

                this.result.setItem(0, result);
                // this.setRemoteSlot(4, result);
                // ((ServerPlayer) this.player).connection.send(new ClientboundContainerSetSlotPacket(this.containerId, this.incrementStateId(), 4, result));
            }
        });
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack carried, Slot target) {
        return target.container != this.result && super.canTakeItemForPickAll(carried, target);
    }
    
    public void tick(Level level, BlockPos pos, BlockState state) {
        this.result.setItem(0, new ItemStack(Items.ANDESITE));
    }
    
}
