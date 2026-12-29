package net.ssrwuhan.ssrwuhansbeverages.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;

public class ModRegistryDataProvider extends FabricDynamicRegistryProvider {

    public ModRegistryDataProvider(FabricPackOutput output, CompletableFuture<Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public String getName() {
        return "SSRWuhan's Beverages Mod Data Provider";
    }

    @Override
    protected void configure(Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(Registries.VILLAGER_TRADE));
    }
    

}
