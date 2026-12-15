package net.meatwo310.greedycanteen.mixin.mekanism;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import mekanism.common.item.gear.ItemCanteen;
import net.meatwo310.greedycanteen.MekanismMixinHelper;
import net.meatwo310.greedycanteen.config.ServerConfig;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemCanteen.class)
public abstract class ItemCanteenMixin {
    @Definition(id = "min", method = "Ljava/lang/Math;min(II)I")
    @Definition(id = "getFoodLevel", method = "Lnet/minecraft/world/food/FoodData;getFoodLevel()I")
    @Expression("min(20 - ?.getFoodLevel(), ?)")
    @WrapOperation(method = "finishUsingItem", at = @At("MIXINEXTRAS:EXPRESSION"))
    private int greedycanteen$wrapFoodNeeded(int foodNeeded, int available, Operation<Integer> original, @Local Player player) {
        boolean enabled = ServerConfig.Canteen.ENABLE_EXTRA_DRINKING.get();
        return original.call(MekanismMixinHelper.adjustFoodNeeded(enabled, foodNeeded, player), available);
    }

    @WrapOperation(method = "use", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z"))
    private boolean greedycanteen$wrapCanEat(Player player, boolean canAlwaysEat, Operation<Boolean> original) {
        boolean enabled = ServerConfig.Canteen.ENABLE_EXTRA_DRINKING.get();
        return MekanismMixinHelper.canEat(enabled, player, original.call(player, canAlwaysEat));
    }
}
