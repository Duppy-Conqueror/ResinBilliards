package net.duppy_conqueror.resinbilliards.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.duppy_conqueror.resinbilliards.tags.ModBlockItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(AxeItem.class)
public class AxeItemMixin {
    @Inject(
        method = "evaluateNewBlockState",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
        ),
        cancellable = true
    )
    private void onEvaluateNewBlockState_playAxeScrapeSound(
        Level level, BlockPos pos, @Nullable Player player, BlockState oldState, UseOnContext context,
        CallbackInfoReturnable<Optional<BlockState>> cir,
        @Local(ordinal = 0) Optional<BlockState> strippedBlock
    ) {
        if (strippedBlock.isPresent() && oldState.is(ModBlockItemTags.GOLDEN_RESIN_BLOCKS.block())) {
            level.playSound(player, pos, SoundEvents.AXE_SCRAPE, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.levelEvent(player, LevelEvent.PARTICLES_SCRAPE, pos, 0);
            cir.setReturnValue(strippedBlock);
        }
    }
}