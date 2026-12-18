package net.meatwo310.greedycanteen.mixin.mekanism;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import mekanism.common.content.gear.mekasuit.ModuleNutritionalInjectionUnit;
import net.meatwo310.greedycanteen.MekanismMixinHelper;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ModuleNutritionalInjectionUnit.class)
public abstract class ModuleNutritionalInjectionUnitMixin {
    // Matches the "food needed" calculation, not the later Math.min that caps it by stored energy.
    // tickServer is a Mekanism method without obfuscation mappings, so only the Minecraft definition is remapped.
    @Definition(id = "min", method = "Ljava/lang/Math;min(II)I")
    @Definition(id = "getFoodLevel", method = "Lnet/minecraft/world/food/FoodData;getFoodLevel()I", remap = true)
    @Expression("min(20 - ?.getFoodLevel(), ?)")
    @WrapOperation(method = "tickServer", at = @At("MIXINEXTRAS:EXPRESSION"), remap = false)
    private int greedycanteen$wrapFoodNeeded(int foodNeeded, int available, Operation<Integer> original, @Local(argsOnly = true) Player player) {
        boolean enabled = MekanismMixinHelper.needExtraInjection(player);
        return original.call(MekanismMixinHelper.adjustFoodNeeded(enabled, foodNeeded, player), available);
    }

    @WrapOperation(method = "tickServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;canEat(Z)Z"))
    private boolean greedycanteen$wrapCanEat(Player player, boolean canAlwaysEat, Operation<Boolean> original) {
        boolean enabled = MekanismMixinHelper.needExtraInjection(player);
        return MekanismMixinHelper.canEat(enabled, player, original.call(player, canAlwaysEat));
    }
}
