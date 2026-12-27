package net.ssrwuhan.ssrwuhansbeverages.screen;

import com.mojang.blaze3d.pipeline.RenderPipeline;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.ssrwuhan.ssrwuhansbeverages.SSRWuhanSBeverages;
import net.ssrwuhan.ssrwuhansbeverages.Menu.BlenderBlockMenu;

public class BlenderBlockScreen extends AbstractContainerScreen<BlenderBlockMenu>{
    private static final Identifier CONTAINER_TEXTURE = Identifier.fromNamespaceAndPath(SSRWuhanSBeverages.MOD_ID, "textures/gui/container/blender_gui.png");

    public BlenderBlockScreen(BlenderBlockMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractBackground(graphics, mouseX, mouseY, delta);
        graphics.blit(
            RenderPipelines.GUI_TEXTURED, 
            CONTAINER_TEXTURE, 
            this.leftPos, 
            this.topPos, 
            0.0F, 
            0.0F, 
            this.imageWidth, 
            this.imageHeight, 
            176, 
            166
        );
    }
    
}
