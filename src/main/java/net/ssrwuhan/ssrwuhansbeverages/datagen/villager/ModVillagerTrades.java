package net.ssrwuhan.ssrwuhansbeverages.datagen.villager;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.ssrwuhan.ssrwuhansbeverages.Item.ModItems;

public class ModVillagerTrades {

    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_MANGO_SMOOTHIE = createKey("wandering_trader/emerald_mango_smoothie");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_COFFEE = createKey("wandering_trader/emerald_coffee");

    private static ResourceKey<VillagerTrade> createKey(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath("ssrwuhansbeverages", name));
    }

    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        context.register(WANDERING_TRADER_EMERALD_MANGO_SMOOTHIE, new VillagerTrade(
            new TradeCost(Items.EMERALD, 4),
            new ItemStackTemplate(ModItems.MANGO_SMOOTHIE),
            20,
            8,
            0.5f,
            Optional.empty(),
            List.of()
        ));

        context.register(WANDERING_TRADER_EMERALD_COFFEE, new VillagerTrade(
            new TradeCost(Items.EMERALD, 8),
            new ItemStackTemplate(ModItems.COFFEE),
            30,
            9,
            0.5f,
            Optional.empty(),
            List.of()
        ));

    }

}
