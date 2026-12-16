package fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.ConfigurableInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;

public class ConfigurableJailEditingInventory extends ConfigurableInventory {


	// -------------------------------------------------- //


	private final ConfigurableItem previewJailItem;

	private final ConfigurableItem changeDisplayNameItem;
	private final ConfigurableItem changeIconItem;
	private final ConfigurableItem deleteJailItem;

	private final ConfigurableItem backItem;


	// -------------------------------------------------- //


	public ConfigurableJailEditingInventory(InventoryFile inventoryFile) {
		super(inventoryFile);


		// Items
		this.previewJailItem = inventoryFile.getItem("previewJailItem");

		this.changeDisplayNameItem = inventoryFile.getItem("changeDisplayNameItem");
		this.changeIconItem = inventoryFile.getItem("changeIconItem");
		this.deleteJailItem = inventoryFile.getItem("deleteJailItem");

		this.backItem = inventoryFile.getItem("backItem");
	}


	// -------------------------------------------------- //


	public ConfigurableItem getPreviewJailItem() {
		return previewJailItem;
	}

	public ConfigurableItem getChangeDisplayNameItem() {
		return changeDisplayNameItem;
	}
	public ConfigurableItem getChangeIconItem() {
		return changeIconItem;
	}
	public ConfigurableItem getDeleteJailItem() {
		return deleteJailItem;
	}

	public ConfigurableItem getBackItem() {
		return backItem;
	}


	// -------------------------------------------------- //
}
