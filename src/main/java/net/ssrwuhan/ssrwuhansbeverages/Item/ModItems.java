package net.ssrwuhan.ssrwuhansbeverages.Item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.food.ModFoods;

import java.util.function.Function;

public class ModItems {

    public static final Item MANGO_SMOOTHIE = registerItem("mango_smoothie", properties -> new Item(
        properties.food(ModFoods.MANGO_SMOOTHIE, ModFoods.MANGO_SMOOTHIE_CONSUMABLE)
    ));


    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        Identifier ItemIdentifier = Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, name);
        return Registry.register(BuiltInRegistries.ITEM, ItemIdentifier,
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, ItemIdentifier))));
    };

    public static void registerModItems(){
        SSRWuhanSBeverages.LOGGER.info("Registering Mod Items for " + SSRWuhanSBeverages.MOD_ID);
//        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
//            output.accept(MANGO_SMOOTHIE);
//                });
    };
}
