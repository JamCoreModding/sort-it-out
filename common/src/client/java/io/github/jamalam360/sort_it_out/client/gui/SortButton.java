package io.github.jamalam360.sort_it_out.client.gui;

import io.github.jamalam360.sort_it_out.SortItOut;
import io.github.jamalam360.sort_it_out.client.SortItOutClient;
import io.github.jamalam360.sort_it_out.client.worker.ClientSortWorker;
import net.minecraft.client.gui.components.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public class SortButton extends SpriteIconButton {
	private static final int WIDTH = 11;
	private static final int HEIGHT = 11;
	private static final Component ANNOTATION = Component.translatable("text.sort_it_out.sort");
	private static final ScaledWidgetSprites SPRITES = new ScaledWidgetSprites(new WidgetSprites(SortItOut.id("sort_button"), SortItOut.id("sort_button_hovered")), WIDTH, HEIGHT);
	private final AbstractContainerMenu menu;
	private final Slot slot;

	public SortButton(int x, int y, AbstractContainerMenu menu, Slot slot) {
		super(x, y, WIDTH, HEIGHT, ANNOTATION, SPRITES, DisplayState.ICON_ONLY, SortButton::onPress, null, (_) -> ANNOTATION.copy(), true);
		this.menu = menu;
		this.slot = slot;
	}

	private static void onPress(Button button) {
		if (button instanceof SortButton sortButton) {
			if (ClientSortWorker.INSTANCE.isWorking()) {
				return;
			}

			SortItOutClient.sortOnEitherSide(sortButton.menu, sortButton.slot);
			sortButton.setLoading(false);
		} else {
			throw new IllegalStateException("SortButton::onPress called with non SortButton argument");
		}
	}
}
