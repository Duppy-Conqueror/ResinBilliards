package net.duppy_conqueror.resinbilliards.network.payload;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public class ModPayloadTypes {
    public static final CustomPacketPayload.Type<ServerboundSelectRackEntryPayload> SERVERBOUND_SELECT_RACK_ENTRY = createPayloadType("rack_entry_selected");

    private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> createPayloadType(final String id) {
        return new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, id));
    }
}
