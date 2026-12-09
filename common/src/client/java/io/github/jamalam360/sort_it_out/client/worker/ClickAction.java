package io.github.jamalam360.sort_it_out.client.worker;

import io.github.jamalam360.sort_it_out.SortItOut;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.ItemStack;

public record ClickAction(
		int containerId,
		int slotId,
		ItemStack newSlotItem,
		ItemStack newCarriedItem
) {
	private static final int PRIMARY_BUTTON = 0;
	private static final int SECONDARY_BUTTON = 1;

	public boolean execute(Minecraft minecraft) {
		minecraft.gameMode.handleInventoryMouseClick(
				this.containerId(),
				this.slotId(),
				getPlaceButton(newSlotItem, newCarriedItem),
				ClickType.PICKUP,
				minecraft.player
		);

		ItemStack carried = minecraft.player.containerMenu.getCarried();
		ItemStack slot = minecraft.player.containerMenu.getSlot(this.slotId()).getItem();
		if (!ItemStack.matches(this.newCarriedItem(), carried)) {
			SortItOut.LOGGER.info("Expected to be carrying {}, but found {}", this.newCarriedItem(), carried);
			return false;
		} else if (!ItemStack.matches(this.newSlotItem(), slot)) {
			SortItOut.LOGGER.info("Expected slot to contain {}, but found {}", this.newSlotItem(), slot);
			return false;
		} else {
			return true;
		}
	}

	private static int getPlaceButton(ItemStack stack1, ItemStack stack2) {
		if ((stack1.getItem() instanceof BundleItem && !stack2.isEmpty()) || (stack2.getItem() instanceof BundleItem && !stack1.isEmpty())) {
			return SECONDARY_BUTTON;
		} else {
			return PRIMARY_BUTTON;
		}
	}
}
