package net.duppy_conqueror.resinbilliards.network.payload;

import net.duppy_conqueror.resinbilliards.network.ClientPayloadHandler;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber
public class ModPayloads {
    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1").executesOn(HandlerThread.MAIN);
        registrar.playToServer(
            ModPayloadTypes.SERVERBOUND_SELECT_RACK_ENTRY,
            ServerboundSelectRackEntryPayload.STREAM_CODEC,
            ClientPayloadHandler::handleServerboundSelectRackEntryPayload
        );
    }
}
