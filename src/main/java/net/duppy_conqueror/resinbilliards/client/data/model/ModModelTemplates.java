package net.duppy_conqueror.resinbilliards.client.data.model;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class ModModelTemplates {
    public static final ModelTemplate STAINED_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final ModelTemplate STAINED_STRIPED_RESIN_BLOCK;
    public static final ModelTemplate STAINED_STRIPED_RESIN_BLOCK_LABELLED;

    private static ModelTemplate create(final String id, final TextureSlot... slots) {
        return new ModelTemplate(Optional.of(Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, "block/" + id)), Optional.empty(), slots);
    }

    static {
        STAINED_SMOOTH_RESIN_BLOCK_LABELLED = create("template_stained_smooth_resin_block_labelled", TextureSlot.ALL, ModTextureSlots.LABEL);
        STAINED_STRIPED_RESIN_BLOCK = create("template_stained_striped_resin_block", TextureSlot.SIDE, ModTextureSlots.STRIPE);
        STAINED_STRIPED_RESIN_BLOCK_LABELLED = create("template_stained_striped_resin_block_labelled", TextureSlot.SIDE, ModTextureSlots.STRIPE, ModTextureSlots.LABEL);
    }
}
