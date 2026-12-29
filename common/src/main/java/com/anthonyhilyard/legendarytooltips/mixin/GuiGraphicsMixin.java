package com.anthonyhilyard.legendarytooltips.mixin;

import java.util.ArrayList;
import java.util.List;

import com.anthonyhilyard.iceberg.util.Tooltips;
import com.anthonyhilyard.iceberg.util.Tooltips.TooltipInfo;
import com.anthonyhilyard.legendarytooltips.config.LegendaryTooltipsConfig;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

@Mixin(value = GuiGraphicsExtractor.class, priority = 1001)
public class GuiGraphicsMixin
{
	@ModifyVariable(method = "tooltip", at = @At("HEAD"), argsOnly = true)
	private List<ClientTooltipComponent> applyLegendaryFormatting(List<ClientTooltipComponent> original, Font font)
	{
		// Capture only the shared arguments of the vanilla and mod loader overloads.
		List<ClientTooltipComponent> components = new ArrayList<>(original);
		if (components.isEmpty() || font == null) return components;

		boolean enforceWidth = LegendaryTooltipsConfig.getInstance().enforceMinimumWidth.get();
		boolean centerTitle = LegendaryTooltipsConfig.getInstance().centeredTitle.get();

		if (centerTitle || enforceWidth)
		{
			int minWidth = enforceWidth ? 48 : 0;
			int currentWidth = new TooltipInfo(components, font, 1).getMaxLineWidth(minWidth);

			if (centerTitle)
			{
				return Tooltips.centerTitle(components, font, currentWidth);
			}
			List<ClientTooltipComponent> padded = Tooltips.centerTitle(components, font, currentWidth, 1);
			components.set(0, padded.get(0));
		}
		return components;
	}
}