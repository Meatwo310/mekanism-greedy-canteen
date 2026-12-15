package net.meatwo310.greedycanteen.mixin.mekanism;

import mekanism.common.item.gear.ItemCanteen;
import net.meatwo310.greedycanteen.MekanismMixinHelper;
import net.meatwo310.greedycanteen.config.ServerConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemCanteen.class)
public abstract class ItemCanteenMixin {
    // Math.min is only reached inside Mekanism's `entity instanceof Player` branch.
    @Redirect(method = "finishUsingItem", at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"))
    private int greedycanteen$min(int foodNeeded, int min, ItemStack stack, Level level, LivingEntity entity) {
        return MekanismMixinHelper.calcNeeded(ServerConfig.Canteen.ENABLE_EXTRA_DRINKING.getAsBoolean(), foodNeeded, min, (Player) entity);
    }

    @Redirect(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z"))
    private boolean greedycanteen$canEat(Player player, boolean canAlwaysEat) {
        return MekanismMixinHelper.canEat(ServerConfig.Canteen.ENABLE_EXTRA_DRINKING.getAsBoolean(), player, canAlwaysEat);
    }
}
