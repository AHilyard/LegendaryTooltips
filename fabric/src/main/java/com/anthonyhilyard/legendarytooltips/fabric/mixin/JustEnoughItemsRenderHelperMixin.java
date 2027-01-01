package com.anthonyhilyard.legendarytooltips.fabric.mixin;

import java.util.List;

import com.anthonyhilyard.iceberg.util.ITooltipAccess;
import com.mojang.datafixers.util.Either;
import mezz.jei.fabric.platform.RenderHelper;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

@Mixin(RenderHelper.class)
public class JustEnoughItemsRenderHelperMixin
{
	@Inject(method = "renderTooltip",
			at = @At(value = "HEAD"), require = 0)
	private void setTooltipStack(GuiGraphicsExtractor graphics,
		List<Either<FormattedText, TooltipComponent>> elements,
		int x, int y,
		Font font,
		ItemStack itemStack,
		ClientTooltipPositioner positioner,
		CallbackInfoReturnable<Boolean> info)
	{
		((ITooltipAccess)graphics).setIcebergTooltipStack(itemStack);
	}
}
