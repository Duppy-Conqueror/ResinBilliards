package net.duppy_conqueror.resinbilliards;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.block.ModTransformableBlocks;
import net.duppy_conqueror.resinbilliards.cauldron.ModCauldronInteractions;
import net.duppy_conqueror.resinbilliards.dispenser.ModDispenserBehavior;
import net.duppy_conqueror.resinbilliards.item.ModCreativeModeTabs;
import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.duppy_conqueror.resinbilliards.network.payload.ModPayloads;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResinBilliards implements ModInitializer {
	public static final String MOD_ID = "resinbilliards";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.init();
		ModItems.init();
		ModCreativeModeTabs.init();
		ModCauldronInteractions.init();
		ModDispenserBehavior.init();
		ModTransformableBlocks.init();
		ModPayloads.init();
	}
}