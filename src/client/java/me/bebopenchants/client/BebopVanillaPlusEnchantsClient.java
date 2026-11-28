package me.bebopenchants.client;

import me.bebopenchants.BebopVanillaPlusEnchants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;

public class BebopVanillaPlusEnchantsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModContainer mod = FabricLoader.getInstance()
				.getModContainer(BebopVanillaPlusEnchants.MOD_ID)
				.orElseThrow();

		// Optional resource pack (off by default) that adds icons to our enchantment names,
		// matching the "Enchant Icons" resource pack. Files: resources/resourcepacks/enchant_icons_compat/
		ResourceLoader.registerBuiltinPack(
				BebopVanillaPlusEnchants.id("enchant_icons_compat"),
				mod,
				Component.literal("Bepce Enchants: Enchant Icons support"),
				PackActivationType.NORMAL);
	}
}
