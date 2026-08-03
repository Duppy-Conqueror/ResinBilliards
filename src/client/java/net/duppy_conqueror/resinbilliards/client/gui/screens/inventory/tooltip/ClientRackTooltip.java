package net.duppy_conqueror.resinbilliards.client.gui.screens.inventory.tooltip;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.utils.RackContentsUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.function.Function;

public class ClientRackTooltip implements ClientTooltipComponent {
    // Texture paths
    private static final Identifier SLOT_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("container/bundle/slot_background");
    private static final Identifier PROGRESSBAR_BORDER_SPRITE = Identifier.withDefaultNamespace("container/bundle/bundle_progressbar_border");
    private static final Identifier PROGRESSBAR_FILL_SPRITE = Identifier.withDefaultNamespace("container/bundle/bundle_progressbar_fill");
    private static final Identifier PROGRESSBAR_FULL_SPRITE = Identifier.withDefaultNamespace("container/bundle/bundle_progressbar_full");
    private static final Identifier SLOT_HIGHLIGHT_BACK_SPRITE = Identifier.withDefaultNamespace("container/bundle/slot_highlight_back");
    private static final Identifier SLOT_HIGHLIGHT_FRONT_SPRITE = Identifier.withDefaultNamespace("container/bundle/slot_highlight_front");

    // Grid and slot-related values
    private static final int SLOT_SIZE = 24;
    private static final int SLOT_MARGIN = 4;
    private static final int GENERIC_SLOTS_PER_ROW = 4;
    private static final int GENERIC_SLOTS_LIMIT = 12;
    private static final int GENERIC_GRID_WIDTH = SLOT_SIZE * GENERIC_SLOTS_PER_ROW;

    // Progress bar related values
    private static final int PROGRESSBAR_HEIGHT = 13;
    private static final int PROGRESSBAR_BORDER = 1;
    private static final int PROGRESSBAR_MARGIN_Y = 2;

    // Text components
    private static final Component RACK_FULL_TEXT = Component.translatable("item.resinbilliards.rack.full");
    private static final Component RACK_EMPTY_TEXT = Component.translatable("item.resinbilliards.rack.empty");
    private static final Function<Integer, Component> RACK_EMPTY_DESCRIPTION = (i) -> Component.translatable("item.resinbilliards.rack.empty.description", i);

    private final RackContents contents;

    public ClientRackTooltip(RackContents contents) {
        this.contents = contents;
    }

    @Override
    public int getHeight(@NonNull Font font) {
        final int width = this.getWidth(font);
        return contents.isEmpty() ? emptyRackBackgroundHeight(width, font, contents.capacity()) : this.nonEmptyRackBackgroundHeight(width, font);
    }

    @Override
    public int getWidth(@NonNull Font font) {
        if (contents.isEmpty()) {
            return GENERIC_GRID_WIDTH;
        }
        final List<Vec3> placementOffsets = contents.placementOffsets();
        if (placementOffsets == RackContentsUtils.TRIANGULAR_6 || placementOffsets == RackContentsUtils.DIAMOND_9) {
            return SLOT_SIZE * 3;
        } else if (placementOffsets == RackContentsUtils.TRIANGULAR_10) {
            return SLOT_SIZE * 4;
        } else if (placementOffsets == RackContentsUtils.TRIANGULAR_15) {
            return SLOT_SIZE * 5;
        }
        return GENERIC_GRID_WIDTH;
    }

    @Override
    public boolean showTooltipWithItemInHand() {
        return true;
    }

    @Override
    public void extractImage(Font font, int x, int y, int w, int h, GuiGraphicsExtractor graphics) {
        final int width = this.getWidth(font);
        if (this.contents.isEmpty()) {
            extractEmptyRackTooltip(font, x, y, Math.max(w, width), h, graphics, contents.capacity());
        } else {
            this.extractNonEmptyRackTooltip(font, x, y, Math.max(w, width), h, graphics);
        }
    }

    private static void extractEmptyRackTooltip(final Font font, final int x, final int y, final int w, final int h, final GuiGraphicsExtractor graphics, final int capacity) {
        int drawY = y;
        extractEmptyRackDescriptionText(x, drawY, w, h, font, graphics, capacity);
        drawY += emptyRackDescriptionTextHeight(w, font, capacity) + PROGRESSBAR_MARGIN_Y;
        extractProgressbar(x, drawY, w, font, graphics, 0, 1);
    }

    private void extractNonEmptyRackTooltip(final Font font, final int x, final int y, final int w, final int h, final GuiGraphicsExtractor graphics) {
        ResinBilliards.LOGGER.info("extractNonEmptyRackTooltip: x = {}", x);
        int drawY = y;
        final List<Vec3> placementOffsets = contents.placementOffsets();
        if (placementOffsets == RackContentsUtils.TRIANGULAR_6) {
            this.extractSlotsTriangular(font, x, drawY, w, h, graphics, 3);
        } else if (placementOffsets == RackContentsUtils.TRIANGULAR_10) {
            this.extractSlotsTriangular(font, x, drawY, w, h, graphics, 4);
        } else if (placementOffsets == RackContentsUtils.TRIANGULAR_15) {
            this.extractSlotsTriangular(font, x, drawY, w, h, graphics, 5);
        } else if (placementOffsets == RackContentsUtils.DIAMOND_9) {
            this.extractSlotsDiamond(font, x, drawY, w, h, graphics, 3);
        } else {
            extractSlotsGeneric(font, x, drawY, w, h, graphics);
        }
        drawY += this.gridHeight();
        drawY += PROGRESSBAR_MARGIN_Y;
        extractSelectedEntryTooltip(font, graphics, x, y, w);
        extractProgressbar(x, drawY, w, font, graphics, this.contents.size(), this.contents.capacity());
    }

    // Grids
    private void extractSlotsTriangular(final Font font, final int x, final int y, final int w, final int h, final GuiGraphicsExtractor graphics, final int numLevels) {
        final List<RackContents.Entry> entries = this.contents.entries();
        final int size = entries.size();
        final int xOffset = this.getContentXOffset(w, font);
        int index = 0;
        for (int row = 0; row < numLevels; ++row) {
            int xStartPos = x + xOffset + (numLevels - row - 1) * SLOT_SIZE / 2;
            for (int col = 0; col <= row; ++col) {
                int drawX = xStartPos + col * SLOT_SIZE;
                int drawY = y + row * SLOT_SIZE;
                this.extractSlot(drawX, drawY, size > index ? entries.get(index) : null, index, font, graphics);
                ++index;
            }
        }
    }

    private void extractSlotsDiamond(final Font font, final int x, final int y, final int w, final int h, final GuiGraphicsExtractor graphics, final int maxCols) {
        final int numLevels = maxCols * 2 - 1;
        final List<RackContents.Entry> entries = this.contents.entries();
        final int size = entries.size();
        final int xOffset = this.getContentXOffset(w, font);
        int index = 0;
        for (int row = 0; row < numLevels; ++row) {
            final int numCols = row < maxCols ? row + 1 : 2 * (maxCols - 1) - row + 1;
            final int xStartPos = x + xOffset + (row < maxCols ? 1 : -1) * (maxCols - row - 1) * SLOT_SIZE / 2;
            for (int col = 0; col < numCols; ++col) {
                int drawX = xStartPos + col * SLOT_SIZE;
                int drawY = y + row * SLOT_SIZE;
                this.extractSlot(drawX, drawY, size > index ? entries.get(index) : null, index, font, graphics);
                ++index;
            }
        }
    }

    private void extractSlotsGeneric(final Font font, final int x, final int y, final int w, final int h, final GuiGraphicsExtractor graphics) {
        final boolean isOverflowing = this.contents.size() > GENERIC_SLOTS_LIMIT;
        final int amountToShow = genericAmountToShow(this.contents.size());
        final List<RackContents.Entry> shownEntries = this.genericShownContents(amountToShow);

        int xStartPos = x + GENERIC_GRID_WIDTH;
        int yStartPos = y + this.gridHeight();
        int slotNumber = 1;

        for (int rowNumber = 1; rowNumber <= Mth.positiveCeilDiv(this.defaultSlotCount(), 4); rowNumber++) {
            for (int columnNumber = 1; columnNumber <= 4; columnNumber++) {
                int drawX = xStartPos - columnNumber * SLOT_SIZE;
                int drawY = yStartPos - rowNumber * SLOT_SIZE;
                if (shouldRenderSurplusText(isOverflowing, columnNumber, rowNumber)) {
                    extractCount(drawX, drawY, this.contents.size() - GENERIC_SLOTS_LIMIT, font, graphics);
                } else if (shouldRenderItemSlot(shownEntries.size(), slotNumber)) {
                    final int contentVisualOrderIndex = shownEntries.size() - slotNumber;
                    this.extractSlot(drawX, drawY, shownEntries.get(contentVisualOrderIndex), slotNumber, font, graphics);
                    slotNumber++;
                }
            }
        }
    }

    private static int genericAmountToShow(final int size) {
        final int availableToShow = size > GENERIC_SLOTS_LIMIT ? GENERIC_SLOTS_LIMIT - 1 : GENERIC_SLOTS_LIMIT;
        final int amountOnNonFullRow = size % 4;
        final int numEmptySlotsOnNonFullRow = amountOnNonFullRow == 0 ? 0 : 4 - amountOnNonFullRow;
        return Math.min(size, availableToShow - numEmptySlotsOnNonFullRow);
    }

    private List<RackContents.Entry> genericShownContents(final int amountToShow) {
        return this.contents.entries()
            .subList(Math.max(0, this.contents.size() - amountToShow), this.contents.size())
            .reversed();
    }

    private static boolean shouldRenderSurplusText(final boolean isOverflowing, final int column, final int row) {
        return isOverflowing && column * row == 1;
    }

    private static void extractCount(final int drawX, final int drawY, final int hiddenItemCount, final Font font, final GuiGraphicsExtractor graphics) {
        graphics.centeredText(font, "+" + hiddenItemCount, drawX + 12, drawY + 10, 0xFFFFFFFF);
    }

    private static boolean shouldRenderItemSlot(final int shownContentsSize, final int slotNumber) {
        return shownContentsSize >= slotNumber;
    }

    private void extractSlot(
        final int drawX,
        final int drawY,
        final RackContents.@Nullable Entry shownEntry,
        final int slotIndex,
        final Font font,
        final GuiGraphicsExtractor graphics
    ) {
        if (shownEntry != null) {
            final boolean hasHighlight = slotIndex == this.contents.getSelectedEntryIndex();
            final ItemStack itemStack = shownEntry.sulfurCubeContent()
                .map(sulfurCubeContent -> sulfurCubeContent.absorbedBlockItemStack().create())
                .orElseGet(Items.SULFUR_CUBE_SPAWN_EGG::getDefaultInstance);
            
            if (hasHighlight) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_HIGHLIGHT_BACK_SPRITE, drawX, drawY, SLOT_SIZE, SLOT_SIZE);
            } else {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_BACKGROUND_SPRITE, drawX, drawY, SLOT_SIZE, SLOT_SIZE);
            }

            graphics.item(itemStack, drawX + SLOT_MARGIN, drawY + SLOT_MARGIN, slotIndex);
            graphics.itemDecorations(font, itemStack, drawX + SLOT_MARGIN, drawY + SLOT_MARGIN);

            if (hasHighlight) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_HIGHLIGHT_FRONT_SPRITE, drawX, drawY, SLOT_SIZE, SLOT_SIZE);
            }
        } else {
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_BACKGROUND_SPRITE, drawX, drawY, SLOT_SIZE, SLOT_SIZE);
        }
    }

    private int defaultSlotCount() {
        return Math.min(12, this.contents.size());
    }

    private int nonEmptyRackBackgroundHeight(final int w, final Font font) {
        return this.gridHeight() + PROGRESSBAR_MARGIN_Y + PROGRESSBAR_HEIGHT + PROGRESSBAR_MARGIN_Y;
    }

    private int gridHeight() {
        final List<Vec3> placementOffsets = contents.placementOffsets();
        if (placementOffsets == RackContentsUtils.TRIANGULAR_6) {
            return SLOT_SIZE * 3;
        } else if (placementOffsets == RackContentsUtils.TRIANGULAR_10) {
            return SLOT_SIZE * 4;
        } else if (placementOffsets == RackContentsUtils.TRIANGULAR_15 || placementOffsets == RackContentsUtils.DIAMOND_9) {
            return SLOT_SIZE * 5;
        }
        return SLOT_SIZE * Mth.positiveCeilDiv(this.defaultSlotCount(), 4);
    }

    private int getContentXOffset(final int w, final Font font) {
        return (w - this.getWidth(font)) / 2;
    }

    private void extractSelectedEntryTooltip(final Font font, final GuiGraphicsExtractor graphics, final int x, final int y, final int w) {
        final RackContents.Entry selectedEntry = this.contents.getSelectedEntry();
        if (selectedEntry != null) {
            Component nameComponent;
            Component contentComponent = null;
            if (selectedEntry.customName().isPresent()) {
                nameComponent = Component.literal(selectedEntry.customName().get().getString()).withStyle(ChatFormatting.ITALIC);
            } else {
                nameComponent = Component.translatable("entity.minecraft.sulfur_cube");
            }

            ItemStack itemStack = selectedEntry.sulfurCubeContent()
                .map(sulfurCubeContent -> sulfurCubeContent.absorbedBlockItemStack().create())
                .orElseGet(Items.SULFUR_CUBE_SPAWN_EGG::getDefaultInstance);
            if (!itemStack.is(Items.SULFUR_CUBE_SPAWN_EGG)) {
                contentComponent = Component.translatable("entity.minecraft.sulfur_cube.content", itemStack.getHoverName()).withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY);
            }
//            int textWidth = contentComponent == null ? font.width(nameComponent.getVisualOrderText()) : Math.max(font.width(nameComponent.getVisualOrderText()), font.width(contentComponent.getVisualOrderText()));
//            int centerTooltip = x + w / 2 - 12;
            ClientTooltipComponent entityNameTooltip = ClientTooltipComponent.create(nameComponent.getVisualOrderText());

            List<ClientTooltipComponent> lines;
            final int drawX = x - 12; // DefaultTooltipPositioner offset compensation
            int drawY;
            if (contentComponent == null) {
                lines = List.of(entityNameTooltip);
                drawY = y - PROGRESSBAR_HEIGHT - PROGRESSBAR_MARGIN_Y;
            } else {
                lines = List.of(entityNameTooltip, ClientTooltipComponent.create(contentComponent.getVisualOrderText()));
                drawY = y - PROGRESSBAR_HEIGHT * 2 - PROGRESSBAR_MARGIN_Y;
            }

            graphics.tooltip(font, lines, drawX, drawY, DefaultTooltipPositioner.INSTANCE, itemStack.get(DataComponents.TOOLTIP_STYLE));
        }
    }

    private static void extractProgressbar(final int x, final int y, final int w, final Font font, final GuiGraphicsExtractor graphics, final int size, final int capacity) {
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, getProgressBarTexture(size, capacity), x + PROGRESSBAR_BORDER, y, getProgressBarFill(w, size, capacity), PROGRESSBAR_HEIGHT);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, PROGRESSBAR_BORDER_SPRITE, x, y, w, PROGRESSBAR_HEIGHT);
        final Component progressBarFillText = getProgressBarFillText(size, capacity);
        if (progressBarFillText != null) {
            graphics.centeredText(font, progressBarFillText, x + w / 2, y + 3, 0xFFFFFFFF);
        }
    }

    private static void extractEmptyRackDescriptionText(final int x, final int y, final int w, final int h, final Font font, final GuiGraphicsExtractor graphics, final int capacity) {
        graphics.textWithWordWrap(font, RACK_EMPTY_DESCRIPTION.apply(capacity), x, y, w, 0xFFAAAAAA);
    }

    private static int emptyRackBackgroundHeight(final int w, final Font font, final int capacity) {
        return emptyRackDescriptionTextHeight(w, font, capacity) + PROGRESSBAR_HEIGHT + PROGRESSBAR_MARGIN_Y * 2;
    }

    private static int emptyRackDescriptionTextHeight(final int w, final Font font, final int capacity) {
        return font.split(RACK_EMPTY_DESCRIPTION.apply(capacity), w).size() * font.lineHeight;
    }

    // Progress bar
    private static int getProgressBarFill(final int w, final int size, final int capacity) {
        final int progressBarMaxLength = w - 2 * PROGRESSBAR_BORDER;
        return Mth.clamp(Math.round(size * progressBarMaxLength / (float) capacity), 0, progressBarMaxLength);
    }

    private static Identifier getProgressBarTexture(final int size, final int capacity) {
        return size == capacity ? PROGRESSBAR_FULL_SPRITE : PROGRESSBAR_FILL_SPRITE;
    }

    private static Component getProgressBarFillText(final int size, final int capacity) {
        if (size == capacity) {
            return RACK_FULL_TEXT;
        } else if (size == 0) {
            return RACK_EMPTY_TEXT;
        } else {
            return Component.literal("%d/%d".formatted(size, capacity));
        }
    }
}
