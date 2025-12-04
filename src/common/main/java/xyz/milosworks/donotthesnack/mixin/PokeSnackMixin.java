package xyz.milosworks.donotthesnack.mixin;

import com.cobblemon.mod.common.api.spawning.detail.SpawnDetail;
import com.cobblemon.mod.common.api.spawning.position.SpawnablePosition;
import com.cobblemon.mod.common.block.entity.PokeSnackBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.milosworks.donotthesnack.helpers.PokeSnackMixinHelper;

@Mixin(PokeSnackBlockEntity.class)
public class PokeSnackMixin {
    @Inject(method = "affectSpawnable", at = @At("RETURN"), remap = false, cancellable = true)
    private void checkIgnoredPokemon(SpawnDetail detail, SpawnablePosition spawnablePosition, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) {
            cir.setReturnValue(PokeSnackMixinHelper.INSTANCE.shouldDeny(detail));
        }
    }
}
