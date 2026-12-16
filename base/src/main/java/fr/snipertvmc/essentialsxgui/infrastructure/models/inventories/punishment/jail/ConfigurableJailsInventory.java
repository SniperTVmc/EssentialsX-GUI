package fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.ConfigurablePaginatedInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;

public class ConfigurableJailsInventory extends ConfigurablePaginatedInventory {


	// -------------------------------------------------- //


	private final ConfigurableItem jailItem;
	private final ConfigurableItem noJailsItem;

	private final ConfigurableItem createJailItem;
	private final ConfigurableItem searchJailItem;
	private final ConfigurableItem cancelSearchJailItem;
	private final ConfigurableItem noSearchJailResultsItem;

	private final ConfigurableItem closeItem;


	// -------------------------------------------------- //


	public ConfigurableJailsInventory(InventoryFile inventoryFile) {
		super(inventoryFile);


		// Items
		this.jailItem = inventoryFile.getItem("jailItem");
		this.noJailsItem = inventoryFile.getItem("noJailsItem");

		this.createJailItem = inventoryFile.getItem("createJailItem");
		this.searchJailItem = inventoryFile.getItem("searchJailItem");
		this.cancelSearchJailItem = inventoryFile.getItem("cancelSearchJailItem");
		this.noSearchJailResultsItem = inventoryFile.getItem("noSearchJailResultsItem");

		this.closeItem = inventoryFile.getItem("closeItem");
	}


	// -------------------------------------------------- //


	public ConfigurableItem getJailItem() {
		return jailItem;
	}
	public ConfigurableItem getNoJailsItem() {
		return noJailsItem;
	}

	public ConfigurableItem getCreateJailItem() {
		return createJailItem;
	}
	public ConfigurableItem getSearchJailItem() {
		return searchJailItem;
	}
	public ConfigurableItem getCancelSearchJailItem() {
		return cancelSearchJailItem;
	}
	public ConfigurableItem getNoSearchJailResultsItem() {
		return noSearchJailResultsItem;
	}

	public ConfigurableItem getCloseItem() {
		return closeItem;
	}


	// -------------------------------------------------- //
}
