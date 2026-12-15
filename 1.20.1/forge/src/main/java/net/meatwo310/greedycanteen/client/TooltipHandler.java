package net.meatwo310.greedycanteen.client;

import mekanism.api.text.EnumColor;
import mekanism.client.key.MekKeyHandler;
import mekanism.client.key.MekanismKeyHandler;
import mekanism.common.MekanismLang;
import mekanism.common.item.ItemModule;
import mekanism.common.registries.MekanismItems;
import net.meatwo310.greedycanteen.Constants;
import net.meatwo310.greedycanteen.config.ServerConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.Set;

/**
 * Adds Greedy Canteen lines to Mekanism tooltips.
 * <p>
 * Lines are inserted right after an anchor line identified by its translation key, so the position does not depend on
 * how many lines Mekanism adds before it. If the anchor cannot be found, the lines are appended instead.
 */
@Mod.EventBusSubscriber(modid = Constants.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class TooltipHandler {
    private TooltipHandler() {}

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        List<Component> tooltip = event.getToolTip();

        if (stack.is(MekanismItems.CANTEEN.get())) {
            addCanteenLines(tooltip);
        } else if (stack.is(MekanismItems.MODULE_NUTRITIONAL_INJECTION.get())) {
            addInjectionUnitLines(stack, tooltip);
        }
    }

    private static void addCanteenLines(List<Component> tooltip) {
        if (!ServerConfig.Canteen.ENABLE_EXTRA_DRINKING.get()) {
            return;
        }

        // Anchor: the stored fluid line added by ItemCanteen#appendHoverText.
        int index = indexAfter(tooltip, Set.of(
                MekanismLang.STORED.getTranslationKey(),
                MekanismLang.EMPTY.getTranslationKey()
        ));

        if (MekKeyHandler.isKeyPressed(MekanismKeyHandler.detailsKey)) {
            tooltip.add(index, Component.translatable("tooltip.greedycanteen.canteen.description1"));
            tooltip.add(index + 1, Component.translatable("tooltip.greedycanteen.canteen.description2"));
        } else {
            tooltip.add(index, MekanismLang.HOLD_FOR_DETAILS.translateColored(
                    EnumColor.GRAY,
                    EnumColor.INDIGO,
                    MekanismKeyHandler.detailsKey.getTranslatedKeyMessage()
            ));
        }
    }

    private static void addInjectionUnitLines(ItemStack stack, List<Component> tooltip) {
        if (!ServerConfig.InjectionUnit.ENABLE_EXTRA_INJECTION.get()
                || !(stack.getItem() instanceof ItemModule module)
                || MekKeyHandler.isKeyPressed(MekanismKeyHandler.detailsKey)) {
            // Mekanism shows the module description only while the details key is released.
            return;
        }

        // Anchor: the module description line added by ItemModule#appendHoverText.
        int index = indexAfter(tooltip, Set.of(module.getModuleData().getDescriptionTranslationKey()));
        tooltip.add(index, Component.translatable("tooltip.greedycanteen.nutritional_injection_unit.description"));
    }

    /**
     * Returns the index right after the first line that contains one of the given translation keys, or the size of
     * the tooltip if no such line exists.
     */
    private static int indexAfter(List<Component> tooltip, Set<String> keys) {
        // Index 0 is always the item name.
        for (int i = 1; i < tooltip.size(); i++) {
            if (containsKey(tooltip.get(i), keys)) {
                return i + 1;
            }
        }
        return tooltip.size();
    }

    private static boolean containsKey(Component component, Set<String> keys) {
        if (component.getContents() instanceof TranslatableContents translatable) {
            if (keys.contains(translatable.getKey())) {
                return true;
            }
            for (Object arg : translatable.getArgs()) {
                if (arg instanceof Component argComponent && containsKey(argComponent, keys)) {
                    return true;
                }
            }
        }
        for (Component sibling : component.getSiblings()) {
            if (containsKey(sibling, keys)) {
                return true;
            }
        }
        return false;
    }
}
