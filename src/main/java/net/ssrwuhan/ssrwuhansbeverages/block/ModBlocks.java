package net.ssrwuhan.ssrwuhansbeverages.block;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.block.custom.BlenderBlock;


public class ModBlocks {

    public static final Block BLENDER_BLOCK = registerBlock("blender", properties -> new BlenderBlock(properties.strength(2f))); 

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function){
        Identifier ItemIdentifier = Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, name);
        Block toregister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, ItemIdentifier)));
        registerBlockItem(name, toregister);
        return Registry.register(
            BuiltInRegistries.BLOCK,
            ItemIdentifier,
            toregister
        );
    }

    private static void registerBlockItem(String name, Block block){
        Identifier ItemIdentifier = Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, name);
        Registry.register(
            BuiltInRegistries.ITEM,
            ItemIdentifier,
            new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, ItemIdentifier)))
        );
    }
    
    public static void registerModBlocks(){
        SSRWuhanSBeverages.LOGGER.info("Registering blocks for " + SSRWuhanSBeverages.MOD_ID);
    }
}
