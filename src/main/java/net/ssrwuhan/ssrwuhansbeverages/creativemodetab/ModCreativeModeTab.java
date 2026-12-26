package net.ssrwuhan.ssrwuhansbeverages.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.ssrwuhan.ssrwuhansbeverages.Item.ModItems;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;

public class ModCreativeModeTab {

    public static final CreativeModeTab ssrwuhans_beverages_items = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "ssrwuhans_beverages_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.MANGO_SMOOTHIE))
                    .title(Component.translatable("creativemodetab.ssrwuhansbeverages.beverages_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.BLENDER_BLOCK);
                        output.accept(ModItems.MANGO_SMOOTHIE);
                        output.accept(ModItems.APPLE_SMOOTHIE);
                        output.accept(ModItems.APPLE_JUICE);
                        output.accept(ModItems.WATERMELON_JUICE);
                        output.accept(ModItems.WATERMELON_SMOOTHIE);
                        output.accept(ModItems.PUMPKIN_SMOOTHIE);
                        output.accept(ModItems.CHOCOLATE_MILK);
                        output.accept(ModItems.COFFEE);
                    }).build()
    );

    public static void registerModCreativeModeTab(){
        SSRWuhanSBeverages.LOGGER.info("Registering creative mode tab for " + SSRWuhanSBeverages.MOD_ID);
    }
}
