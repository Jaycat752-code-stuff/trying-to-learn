package net.jaycat.vlnw;

import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.jaycat.vlnw.block.ModBlocks;
import net.jaycat.vlnw.component.ModDataComponentTypes;
import net.jaycat.vlnw.item.ModItemGroups;
import net.jaycat.vlnw.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;

public class VLNW implements ModInitializer {
	public static final String MOD_ID = "vlnw";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModItemGroups.registerItemGroups();

		ModDataComponentTypes.registerDataComponentTypes();

		FuelRegistry.INSTANCE.add(ModItems.BURNING_HOT_VEGGIE_DIAMOND, 2400 );
	}


}
