package net.ssrwuhan.ssrwuhansbeverages;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.ssrwuhan.ssrwuhansbeverages.Menu.ModMenuTypes;
import net.ssrwuhan.ssrwuhansbeverages.screen.BlenderBlockScreen;

public class SSRWuhanSBeveragesClient  implements ClientModInitializer{

    @Override
    public void onInitializeClient() {

        MenuScreens.register(ModMenuTypes.BLENDER_BLOCK_MENU, BlenderBlockScreen::new);
    
    }
}
