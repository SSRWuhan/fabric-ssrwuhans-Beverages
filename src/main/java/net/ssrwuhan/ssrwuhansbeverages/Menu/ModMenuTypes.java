package net.ssrwuhan.ssrwuhansbeverages.Menu;


import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;

public class ModMenuTypes {
    public static final MenuType<BlenderBlockMenu> BLENDER_BLOCK_MENU = Registry.register(
            BuiltInRegistries.MENU, 
            Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "blender"), 
            new ExtendedMenuType<>(BlenderBlockMenu::new, BlockPos.STREAM_CODEC)
        );

    // private static <T extends AbstractContainerMenu> MenuType<T> register(String name, MenuType.MenuSupplier<T> constructor) {
        
    //     return Registry.register(
    //         BuiltInRegistries.MENU, 
    //         Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, name), 
    //         new MenuType<>(constructor, FeatureFlagSet.of())
    //     );
    // }

    public static void registerModMenuTypes(){
        SSRWuhanSBeverages.LOGGER.info("Registering Mod Menu Types for " + SSRWuhanSBeverages.MOD_ID);
    }
}
