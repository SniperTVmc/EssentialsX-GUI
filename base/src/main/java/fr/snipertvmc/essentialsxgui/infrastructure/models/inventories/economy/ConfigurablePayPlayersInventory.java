package fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.economy;

import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.ConfigurablePaginatedInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;

public class ConfigurablePayPlayersInventory extends ConfigurablePaginatedInventory {


	// -------------------------------------------------- //


	private final ConfigurableItem noPlayersItem;

	private final ConfigurableItem playerItem;
	private final ConfigurableItem allPlayersItems;

	private final ConfigurableItem togglePaymentsItem;

	private final ConfigurableItem closeItem;


	// -------------------------------------------------- //


	public ConfigurablePayPlayersInventory(InventoryFile inventoryFile) {
		super(inventoryFile);


		// Items
		this.noPlayersItem = inventoryFile.getItem("noPlayersItem");

		this.playerItem = inventoryFile.getItem("playerItem");
		this.allPlayersItems = inventoryFile.getItem("allPlayersItem");

		this.togglePaymentsItem = inventoryFile.getItem("togglePaymentsItem");

		this.closeItem = inventoryFile.getItem("closeItem");
	}


	// -------------------------------------------------- //


	public ConfigurableItem getNoPlayersItem() {
		return noPlayersItem;
	}

	public ConfigurableItem getPlayerItem() {
		return playerItem;
	}
	public ConfigurableItem getAllPlayersItems() {
		return allPlayersItems;
	}

	public ConfigurableItem getTogglePaymentsItem() {
		return togglePaymentsItem;
	}

	public ConfigurableItem getCloseItem() {
		return closeItem;
	}


	// -------------------------------------------------- //
}
