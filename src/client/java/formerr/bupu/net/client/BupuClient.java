package formerr.bupu.net.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;

public class BupuClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
	HudElementRegistry.addLast(
    Identifier.fromNamespaceAndPath("bupu", "sword_charge"),
    graphics -> {
        var player = Minecraft.getInstance().player;
        if (player == null || !player.getMainHandItem().is(ItemTags.SWORDS)) {
            return;
        }

        boolean ready = player.getAttackStrengthScale(0.0f) >= 0.9f;
        int color = ready ? 0xFF00FF00 : 0xFFFF0000;

        int slot = player.getInventory().getSelectedSlot();
		int x = graphics.guiWidth() / 2 - 88 + slot * 20;
		int y = graphics.guiHeight() - 19;
		graphics.fill(x, y, x + 16, y + 16, (color & 0x00FFFFFF) | 0x80000000);
    }
);
		}
}