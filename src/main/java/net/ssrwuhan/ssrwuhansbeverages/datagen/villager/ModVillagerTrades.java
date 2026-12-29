package net.ssrwuhan.ssrwuhansbeverages.datagen.villager;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.trading.VillagerTrade;

public class ModVillagerTrades {

    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_MANGO_SMOOTHIE = createKey("wandering_trader/emerald_mango_smoothie");

    private static ResourceKey<VillagerTrade> createKey(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, Identifier.fromNamespaceAndPath("ssrwuhansbeverages", name));
    }

}
