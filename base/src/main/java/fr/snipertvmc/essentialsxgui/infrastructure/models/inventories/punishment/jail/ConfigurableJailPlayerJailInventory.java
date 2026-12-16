package fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.ConfigurablePaginatedInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;

public class ConfigurableJailPlayerJailInventory extends ConfigurablePaginatedInventory {


	// -------------------------------------------------- //


	private final ConfigurableItem noPlayersItem;

	private final ConfigurableItem playerItem;

	private final ConfigurableItem backItem;


	// -------------------------------------------------- //


	public ConfigurableJailPlayerJailInventory(InventoryFile inventoryFile) {
		super(inventoryFile);


		// Items
		this.noPlayersItem = inventoryFile.getItem("noPlayersItem");

		this.playerItem = inventoryFile.getItem("playerItem");

		this.backItem = inventoryFile.getItem("backItem");
	}


	// -------------------------------------------------- //


	public ConfigurableItem getNoPlayersItem() {
		return noPlayersItem;
	}

	public ConfigurableItem getPlayerItem() {
		return playerItem;
	}

	public ConfigurableItem getBackItem() {
		return backItem;
	}


	// -------------------------------------------------- //
}
