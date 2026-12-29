package net.ssrwuhan.ssrwuhansbeverages.Menu;


import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;

public class ModMenuTypes {
    public static final MenuType<BlenderBlockMenu> BLENDER_BLOCK_MENU = Registry.register(
            BuiltInRegistries.MENU, 
            Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "blender"), 
            new ExtendedMenuType<>(BlenderBlockMenu::new, BlockPos.STREAM_CODEC)
        );

    public static void registerModMenuTypes(){
        SSRWuhanSBeverages.LOGGER.info("Registering Mod Menu Types for " + SSRWuhanSBeverages.MOD_ID);
    }
}
