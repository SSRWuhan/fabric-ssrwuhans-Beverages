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

    public static final Item APPLE_SMOOTHIE = registerItem("apple_smoothie", properties -> new Item(
        properties.food(ModFoods.APPLE_SMOOTHIE, ModFoods.APPLE_SMOOTHIE_CONSUMABLE)
    ));

    public static final Item APPLE_JUICE = registerItem("apple_juice", properties -> new Item(
        properties.food(ModFoods.APPLE_JUICE, ModFoods.APPLE_JUICE_CONSUMABLE)
    ));

    public static final Item WATERMELON_JUICE = registerItem("watermelon_juice", properties -> new Item(
        properties.food(ModFoods.WATERMELON_JUICE, ModFoods.WATERMELON_JUICE_CONSUMABLE)
    ));

    public static final Item WATERMELON_SMOOTHIE = registerItem("watermelon_smoothie", properties -> new Item(
        properties.food(ModFoods.WATERMELON_SMOOTHIE, ModFoods.WATERMELON_SMOOTHIE_CONSUMABLE)
    ));

    public static final Item PUMPKIN_SMOOTHIE = registerItem("pumpkin_smoothie", properties -> new Item(
        properties.food(ModFoods.PUMPKIN_SMOOTHIE, ModFoods.PUMPKIN_SMOOTHIE_CONSUMABLE)
    ));

    public static final Item CHOCOLATE_MILK = registerItem("chocolate_milk", properties -> new Item(
        properties.food(ModFoods.CHOCOLATE_MILK, ModFoods.CHOCOLATE_MILK_CONSUMABLE)
    ));

    public static final Item COFFEE = registerItem("coffee", properties -> new Item(
        properties.food(ModFoods.COFFEE, ModFoods.COFFEE_CONSUMABLE)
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
