package net.ssrwuhan.ssrwuhansbeverages.block.custom.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.block.ModBlocks;
import net.ssrwuhan.ssrwuhansbeverages.block.custom.entity.custom.BlenderBlockEntity;

public class ModBlockEntities {

    public static final BlockEntityType<BlenderBlockEntity> BLENDER_BE = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, 
        Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "blender_be"), 
        FabricBlockEntityTypeBuilder.create(BlenderBlockEntity::new, ModBlocks.BLENDER_BLOCK).build()
    );

    public static void registerModBlockEntities(){
        SSRWuhanSBeverages.LOGGER.info("Registering entity blocks for " + SSRWuhanSBeverages.MOD_ID);
    }

}
