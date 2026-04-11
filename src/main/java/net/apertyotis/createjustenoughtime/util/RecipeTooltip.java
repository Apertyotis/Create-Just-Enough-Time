package net.apertyotis.createjustenoughtime.util;

import com.simibubi.create.foundation.item.TooltipHelper;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public class RecipeTooltip {
    String estimatedDuration;
    String processingDuration;
    String delay;
    String rpm;
    Component detail = null;

    public RecipeTooltip(int estimatedDuration) {
        String unit = Component.translatable("jet.unit.tick").getString();
        this.estimatedDuration = String.format("%d %s", estimatedDuration, unit);
    }

    public RecipeTooltip(String estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public RecipeTooltip withRPM() {
        rpm = String.valueOf(RecipeCalculator.getMaxSpeed());
        return this;
    }

    public RecipeTooltip withRawTime(int value) {
        processingDuration = String.valueOf(value);
        return this;
    }

    public RecipeTooltip withDelay(int value) {
        delay = String.valueOf(value);
        return this;
    }

    public RecipeTooltip withDetailed(Component detail) {
        this.detail = detail;
        return this;
    }

    public static boolean showDetail() {
        return Screen.hasShiftDown();
    }

    public static void addDescText(ITooltipBuilder tooltip, String key) {
        Component desc = Component.translatable(key).withStyle(ChatFormatting.GRAY);
        addDescText(tooltip, desc, Style.EMPTY.applyFormat(ChatFormatting.GRAY));
    }

    public static void addDescText(ITooltipBuilder tooltip, Component desc, Style style) {
        tooltip.addAll(TooltipHelper.cutTextComponent(desc, style, style, 0));
    }

    public void addAll(ITooltipBuilder tooltip) {
        boolean detailed = showDetail();
        Component estimated = Component.translatable("jet.text.tick_duration", estimatedDuration);
        if (detailed && rpm != null) {
            String unit = Component.translatable("jet.unit.rpm").getString();
            estimated = estimated.copy().append(
                    Component.literal(String.format(" (%sx %s)", rpm, unit)).withStyle(ChatFormatting.AQUA));
        }
        tooltip.add(estimated);
        if (detailed)
            addDescText(tooltip, "jet.text.tick_duration.desc");

        if (delay != null) {
            tooltip.add(Component.translatable("jet.text.cooldown", delay));
            if (detailed)
                addDescText(tooltip, "jet.text.cooldown.desc");
        }

        if (processingDuration != null && detailed) {
            tooltip.add(Component.translatable("jet.text.processing_duration", processingDuration));
            addDescText(tooltip, "jet.text.processing_duration.desc");
        }

        if (!detailed) {
            tooltip.add(Component.translatable("jet.text.hold_shift").withStyle(ChatFormatting.GRAY));
        } else if (detail != null) {
            tooltip.add(Component.empty());
            addDescText(tooltip, detail, Style.EMPTY.applyFormat(ChatFormatting.YELLOW));
        }
    }
}
