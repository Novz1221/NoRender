package me.cioco.norender;

import com.mojang.blaze3d.platform.InputConstants;
import me.cioco.norender.config.NoRenderCfg;
import me.cioco.norender.gui.NoRenderGui;
import me.cioco.norender.util.NoRenderUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;

public class Main implements ClientModInitializer {

    public static final String CATEGORY_NORENDER = "key.categories.norender";

    public static KeyMapping guiKeyBinding;

    @Override
    public void onInitializeClient() {
        NoRenderCfg.loadConfiguration();

        guiKeyBinding = KeyBindingHelper.registerKeyBinding(
                new KeyMapping(
                        "key.norender.open_gui",
                        InputConstants.KEY_J,
                        CATEGORY_NORENDER
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            NoRenderUtil.tick();
            if (!NoRenderUtil.isGameReady()) {
                return;
            }
            while (guiKeyBinding != null && guiKeyBinding.consumeClick()) {
                client.setScreen(new NoRenderGui(client.screen));
            }
        });
    }
}
