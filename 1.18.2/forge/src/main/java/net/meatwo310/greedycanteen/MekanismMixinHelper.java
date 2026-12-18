package net.meatwo310.greedycanteen;

import mekanism.common.config.MekanismConfig;
import net.meatwo310.greedycanteen.config.ServerConfig;
import net.minecraft.world.entity.player.Player;

public final class MekanismMixinHelper {
    private MekanismMixinHelper() {}

    /**
     * Raises Mekanism's "food needed" amount so that feeding continues until the target saturation is reached.
     * The caller still clamps the result to the available paste.
     * <p>
     * Mekanism 10.2 feeds with {@code eat(needed, needed * nutritionalPasteSaturation)}, so the saturation gained is
     * {@code needed * needed * nutritionalPasteSaturation * 2} rather than linear in {@code needed} as in 10.3 and later.
     */
    public static int adjustFoodNeeded(boolean enabled, int foodNeeded, Player player) {
        if (!enabled || player.isShiftKeyDown()) {
            return foodNeeded;
        }

        float saturationNeeded = (float) (ServerConfig.TARGET_SATURATION.get() - player.getFoodData().getSaturationLevel());
        float saturationModifier = MekanismConfig.general.nutritionalPasteSaturation.get();
        int saturationFoodNeeded = saturationModifier <= 0 || saturationNeeded <= 0
                ? 0
                : (int) Math.ceil(Math.sqrt(saturationNeeded / (saturationModifier * 2.0f)));
        return Math.max(foodNeeded, saturationFoodNeeded);
    }

    /**
     * Also allows feeding while the food level is full but the saturation is below the target.
     */
    public static boolean canEat(boolean enabled, Player player, boolean canEat) {
        if (canEat || !enabled || player.isShiftKeyDown()) {
            return canEat;
        }

        return player.getFoodData().getSaturationLevel() < ServerConfig.TARGET_SATURATION.get();
    }

    public static boolean needExtraInjection(Player player) {
        return ServerConfig.InjectionUnit.ENABLE_EXTRA_INJECTION.get()
                && (!ServerConfig.InjectionUnit.PAUSE_WHEN_FULL_HEALTH.get() || player.getHealth() < player.getMaxHealth());
    }
}
