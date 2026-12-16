package fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.list;

import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.ConfigurablePaginatedInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;

public class ConfigurableListGroupsInventory extends ConfigurablePaginatedInventory {


	// -------------------------------------------------- //

	private final ConfigurableItem globalItem;

	private final ConfigurableItem groupItem;

	private final ConfigurableItem closeItem;


	// -------------------------------------------------- //


	public ConfigurableListGroupsInventory(InventoryFile inventoryFile) {
		super(inventoryFile);


		// Items
		this.globalItem = inventoryFile.getItem("globalItem");

		this.groupItem = inventoryFile.getItem("groupItem");

		this.closeItem = inventoryFile.getItem("closeItem");
	}


	// -------------------------------------------------- //


	public ConfigurableItem getGlobalItem() {
		return globalItem;
	}

	public ConfigurableItem getGroupItem() {
		return groupItem;
	}

	public ConfigurableItem getCloseItem() {
		return closeItem;
	}


	// -------------------------------------------------- //
}
