package com.anthonyhilyard.legendarytooltips.fabric.mixin;

import java.util.ArrayList;
import java.util.List;

import com.llamalad7.mixinextras.sugar.Local;
import mezz.jei.fabric.platform.RenderHelper;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.anthonyhilyard.iceberg.events.client.RenderTooltipEvents;
import com.anthonyhilyard.iceberg.util.ITooltipAccess;
import com.mojang.datafixers.util.Either;

import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

@Mixin(RenderHelper.class)
public class JustEnoughItemsRenderHelperMixin
{
	@ModifyVariable(method = "renderTooltip", at = @At("HEAD"), argsOnly = true, require = 0)
	private List<Either<FormattedText, TooltipComponent>> formatTooltipComponents(
			List<Either<FormattedText, TooltipComponent>> elements, GuiGraphicsExtractor graphics,
			@Local(argsOnly = true) ItemStack itemStack)
	{
		((ITooltipAccess)graphics).setIcebergTooltipStack(itemStack);
		if (itemStack.isEmpty() || elements.isEmpty())
		{
			return elements;
		}

		// Let JEI lay out the gathered elements, including images supplied by addons.
		var result = RenderTooltipEvents.GATHER.invoker().onGather(itemStack, graphics.guiWidth(), graphics.guiHeight(),
				new ArrayList<>(elements), -1, 0);
		return result.result() == InteractionResult.PASS ? result.tooltipElements() : List.of();
	}
}
