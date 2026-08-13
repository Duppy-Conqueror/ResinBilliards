package net.duppy_conqueror.resinbilliards;

import com.mojang.logging.LogUtils;
import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.cauldron.ModCauldronInteractions;
import net.duppy_conqueror.resinbilliards.component.ModDataComponents;
import net.duppy_conqueror.resinbilliards.dispenser.ModDispenserBehavior;
import net.duppy_conqueror.resinbilliards.item.ModCreativeModeTabs;
import net.duppy_conqueror.resinbilliards.item.ModItems;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(ResinBilliards.MOD_ID)
public class ResinBilliards {
	public static final String MOD_ID = "resinbilliards";
	public static final Logger LOGGER = LogUtils.getLogger();

	public ResinBilliards(IEventBus modEventBus, ModContainer modContainer) {
		modEventBus.addListener(this::commonSetup);
		ModItems.init(modEventBus);
		ModBlocks.init(modEventBus);
		ModCreativeModeTabs.init(modEventBus);
		ModDataComponents.init(modEventBus);

		NeoForge.EVENT_BUS.register(this);
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			ModCauldronInteractions.init();
			ModDispenserBehavior.init();
		});
	}

	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {

	}
}