package net.apertyotis.createjustenoughtime.mixin.create600;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.content.processing.recipe.ProcessingOutput;
import mezz.jei.api.gui.ingredient.IRecipeSlotRichTooltipCallback;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.apertyotis.createjustenoughtime.AllConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.Recipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.text.DecimalFormat;

@Mixin(value = CreateRecipeCategory.class, remap = false)
public abstract class CreateRecipeCategoryMixin<T extends Recipe<?>> implements IRecipeCategory<T> {
    // 显示概率精确值
    @Inject(method = "addStochasticTooltip", at = @At("HEAD"), cancellable = true)
    private static void redirectTooltipCallback(ProcessingOutput output, CallbackInfoReturnable<IRecipeSlotRichTooltipCallback> cir) {
        if (!AllConfig.display_precise_chance)
            return;
        cir.setReturnValue((view, tooltip) -> {
            float chance = output.getChance();
            if (chance != 1) {
                DecimalFormat df = new DecimalFormat("0.####");
                String chanceString = df.format(chance * 100);
                tooltip.add(Component.translatable("create.recipe.processing.chance", chanceString)
                        .withStyle(ChatFormatting.GOLD));
            }
        });
    }
}
