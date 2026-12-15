package net.meatwo310.greedycanteen;

import mekanism.common.config.MekanismConfig;
import net.meatwo310.greedycanteen.config.ServerConfig;
import net.minecraft.world.entity.player.Player;

public final class MekanismMixinHelper {
    private MekanismMixinHelper() {}

    public static int calcNeeded(boolean enabled, int foodNeeded, int min, Player player) {
        if (!enabled || player.isShiftKeyDown()) {
            return Math.min(foodNeeded, min);
        }

        float saturationNeeded = (float) (ServerConfig.TARGET_SATURATION.getAsDouble() - player.getFoodData().getSaturationLevel());
        float saturationModifier = MekanismConfig.general.nutritionalPasteSaturation.get();
        int saturationFoodNeeded = saturationModifier <= 0 ? 0 : (int) Math.ceil(saturationNeeded / (saturationModifier * 2.0f));
        return Math.min(Math.max(foodNeeded, saturationFoodNeeded), min);
    }

    public static boolean canEat(boolean enabled, Player player, boolean canAlwaysEat) {
        if (!enabled || player.isShiftKeyDown()) {
            return player.canEat(canAlwaysEat);
        }

        return player.canEat(canAlwaysEat) || player.getFoodData().getSaturationLevel() < ServerConfig.TARGET_SATURATION.getAsDouble();
    }

    public static boolean needExtraInjection(Player player) {
        return ServerConfig.InjectionUnit.ENABLE_EXTRA_INJECTION.getAsBoolean()
                && (!ServerConfig.InjectionUnit.PAUSE_WHEN_FULL_HEALTH.getAsBoolean() || player.getHealth() < player.getMaxHealth());
    }
}
