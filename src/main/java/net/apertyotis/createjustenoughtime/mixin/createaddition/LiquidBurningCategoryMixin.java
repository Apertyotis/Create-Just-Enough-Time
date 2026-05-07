package net.apertyotis.createjustenoughtime.mixin.createaddition;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mrh0.createaddition.compat.jei.LiquidBurningCategory;
import com.mrh0.createaddition.recipe.liquid_burning.LiquidBurningRecipe;
import com.mrh0.createaddition.util.ClientMinecraftWrapper;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LiquidBurningCategory.class, remap = false)
public abstract class LiquidBurningCategoryMixin {

    // 改变绘制顺序避免遮挡
    @WrapOperation(
            method = "draw(Lcom/mrh0/createaddition/recipe/liquid_burning/LiquidBurningRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphics;DD)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)I",
                    remap = true
            )
    )
    private int cancelFirstDrawString(GuiGraphics instance, Font pFont, String pText, int pX, int pY, int pColor, Operation<Integer> original) {
        return 0;
    }

    @Inject(
            method = "draw(Lcom/mrh0/createaddition/recipe/liquid_burning/LiquidBurningRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphics;DD)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)I",
                    remap = true
            )
    )
    private void redrawTimeString(LiquidBurningRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics gg, double mouseX, double mouseY, CallbackInfo ci) {
        // 显示详细秒数而不是分钟
        int time = recipe.getBurnTime();
        String unit;
        if (time > 20) {
            time /= 20;
            unit = Component.translatable("jet.unit.sec").getString();
        } else {
            unit = Component.translatable("jet.unit.tick").getString();
        }

        // 计算右对齐坐标
        Font font = ClientMinecraftWrapper.getFont();
        String text = String.format("%d %s", time, unit);
        int width = ((LiquidBurningCategory)(Object) this).getBackground().getWidth();
        int xOffset = width - font.width(text) - 8;

        // 不显示文字阴影
        gg.drawString(font, text, xOffset, 36, 4210752, false);
    }

}
