package net.ssrwuhan.ssrwuhansbeverages.Menu.customslot;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.Menu.BlenderBlockMenu;

public class CraftingResultSlot extends Slot{
    private final BlenderBlockMenu menu;

    public CraftingResultSlot(BlenderBlockMenu menu, Container container, int slot, int x, int y) {
        super(container, slot, x, y);
        this.menu = menu;
    }

    // @Override
    // public boolean isFake() {
    //     return true;
    // }

    @Override
    public boolean mayPlace(ItemStack itemStack) {
        return false;
    }

    @Override
    public void onTake(Player player, ItemStack carried) {
        super.onTake(player, carried);
        this.menu.onTake(player, carried);
        SSRWuhanSBeverages.LOGGER.info("ok ................................... from SLot.............");

    }

}
