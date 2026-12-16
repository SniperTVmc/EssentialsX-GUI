package fr.snipertvmc.essentialsxgui.managers;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.ConfigurableCondenseInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.economy.*;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.homes.ConfigurableHomeEditingInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.homes.ConfigurableHomesInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.kits.*;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.list.ConfigurableListGroupsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.list.ConfigurableListPlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.others.ConfigurableDataEntryGUI;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.ban.ConfigurableBanConfirmationInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.ban.ConfigurableBanDurationsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.ban.ConfigurableBanPlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.ban.ConfigurableBanReasonsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail.*;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.kick.ConfigurableKickConfirmationInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.kick.ConfigurableKickPlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.kick.ConfigurableKickReasonsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.mute.ConfigurableMuteConfirmationInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.mute.ConfigurableMuteDurationsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.mute.ConfigurableMutePlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.mute.ConfigurableMuteReasonsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.ConfigurableInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.warps.ConfigurableWarpEditingInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.warps.ConfigurableWarpPlayerTeleportInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.warps.ConfigurableWarpsAdminViewInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.warps.ConfigurableWarpsPlayerViewInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.whois.ConfigurableWhoisPlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.whois.ConfigurableWhoisViewInventory;
import fr.snipertvmc.essentialsxgui.utilities.ConsoleLogger;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InventoriesManager {


	// -------------------------------------------------- //


	private Map<EXGInventory, ConfigurableInventory> inventories;


	// -------------------------------------------------- //


	public void loadInventories() {

		inventories = new HashMap<>();

		inventories.put(EXGInventory.BALANCE_TOP, new ConfigurableBalanceTopInventory(getInventoryFile(EXGInventory.BALANCE_TOP)));
		inventories.put(EXGInventory.ECO_ACTION, new ConfigurableEcoActionInventory(getInventoryFile(EXGInventory.ECO_ACTION)));
		inventories.put(EXGInventory.ECO_AMOUNT, new ConfigurableEcoAmountInventory(getInventoryFile(EXGInventory.ECO_AMOUNT)));
		inventories.put(EXGInventory.ECO_PLAYERS, new ConfigurableEcoPlayersInventory(getInventoryFile(EXGInventory.ECO_PLAYERS)));
		inventories.put(EXGInventory.PAY_AMOUNT, new ConfigurablePayAmountInventory(getInventoryFile(EXGInventory.PAY_AMOUNT)));
		inventories.put(EXGInventory.PAY_PLAYERS, new ConfigurablePayPlayersInventory(getInventoryFile(EXGInventory.PAY_PLAYERS)));
		inventories.put(EXGInventory.SELL, new ConfigurableSellInventory(getInventoryFile(EXGInventory.SELL)));
		inventories.put(EXGInventory.WORTH, new ConfigurableWorthInventory(getInventoryFile(EXGInventory.WORTH)));
		inventories.put(EXGInventory.WORTH_ALL, new ConfigurableWorthAllInventory(getInventoryFile(EXGInventory.WORTH_ALL)));
		inventories.put(EXGInventory.WORTH_INVENTORY, new ConfigurableWorthInventoryInventory(getInventoryFile(EXGInventory.WORTH_INVENTORY)));

		inventories.put(EXGInventory.HOME_EDITING, new ConfigurableHomeEditingInventory(getInventoryFile(EXGInventory.HOME_EDITING)));
		inventories.put(EXGInventory.HOMES, new ConfigurableHomesInventory(getInventoryFile(EXGInventory.HOMES)));

		inventories.put(EXGInventory.KIT_EDITING, new ConfigurableKitEditingInventory(getInventoryFile(EXGInventory.KIT_EDITING)));
		inventories.put(EXGInventory.KIT_EDITOR, new ConfigurableKitEditorInventory(getInventoryFile(EXGInventory.KIT_EDITOR)));
		inventories.put(EXGInventory.KIT_PLAYER_GIVE, new ConfigurableKitPlayerGiveInventory(getInventoryFile(EXGInventory.KIT_PLAYER_GIVE)));
		inventories.put(EXGInventory.KIT_PREVIEW, new ConfigurableKitPreviewInventory(getInventoryFile(EXGInventory.KIT_PREVIEW)));
		inventories.put(EXGInventory.KITS_ADMIN_VIEW, new ConfigurableKitsAdminViewInventory(getInventoryFile(EXGInventory.KITS_ADMIN_VIEW)));
		inventories.put(EXGInventory.KITS_PLAYER_VIEW, new ConfigurableKitsPlayerViewInventory(getInventoryFile(EXGInventory.KITS_PLAYER_VIEW)));

		inventories.put(EXGInventory.LIST_GROUPS, new ConfigurableListGroupsInventory(getInventoryFile(EXGInventory.LIST_GROUPS)));
		inventories.put(EXGInventory.LIST_PLAYERS, new ConfigurableListPlayersInventory(getInventoryFile(EXGInventory.LIST_PLAYERS)));

		inventories.put(EXGInventory.DATA_ENTRY_GUI, new ConfigurableDataEntryGUI(getInventoryFile(EXGInventory.DATA_ENTRY_GUI)));

		inventories.put(EXGInventory.WARP_EDITING, new ConfigurableWarpEditingInventory(getInventoryFile(EXGInventory.WARP_EDITING)));
		inventories.put(EXGInventory.WARP_PLAYER_TELEPORT, new ConfigurableWarpPlayerTeleportInventory(getInventoryFile(EXGInventory.WARP_PLAYER_TELEPORT)));
		inventories.put(EXGInventory.WARPS_ADMIN_VIEW, new ConfigurableWarpsAdminViewInventory(getInventoryFile(EXGInventory.WARPS_ADMIN_VIEW)));
		inventories.put(EXGInventory.WARPS_PLAYER_VIEW, new ConfigurableWarpsPlayerViewInventory(getInventoryFile(EXGInventory.WARPS_PLAYER_VIEW)));

		inventories.put(EXGInventory.WHOIS_PLAYERS, new ConfigurableWhoisPlayersInventory(getInventoryFile(EXGInventory.WHOIS_PLAYERS)));
		inventories.put(EXGInventory.WHOIS_VIEW, new ConfigurableWhoisViewInventory(getInventoryFile(EXGInventory.WHOIS_VIEW)));

		inventories.put(EXGInventory.BAN_CONFIRMATION, new ConfigurableBanConfirmationInventory(getInventoryFile(EXGInventory.BAN_CONFIRMATION)));
		inventories.put(EXGInventory.BAN_DURATIONS, new ConfigurableBanDurationsInventory(getInventoryFile(EXGInventory.BAN_DURATIONS)));
		inventories.put(EXGInventory.BAN_PLAYERS, new ConfigurableBanPlayersInventory(getInventoryFile(EXGInventory.BAN_PLAYERS)));
		inventories.put(EXGInventory.BAN_REASONS, new ConfigurableBanReasonsInventory(getInventoryFile(EXGInventory.BAN_REASONS)));
		inventories.put(EXGInventory.KICK_CONFIRMATION, new ConfigurableKickConfirmationInventory(getInventoryFile(EXGInventory.KICK_CONFIRMATION)));
		inventories.put(EXGInventory.KICK_PLAYERS, new ConfigurableKickPlayersInventory(getInventoryFile(EXGInventory.KICK_PLAYERS)));
		inventories.put(EXGInventory.KICK_REASONS, new ConfigurableKickReasonsInventory(getInventoryFile(EXGInventory.KICK_REASONS)));
		inventories.put(EXGInventory.MUTE_CONFIRMATION, new ConfigurableMuteConfirmationInventory(getInventoryFile(EXGInventory.MUTE_CONFIRMATION)));
		inventories.put(EXGInventory.MUTE_DURATIONS, new ConfigurableMuteDurationsInventory(getInventoryFile(EXGInventory.MUTE_DURATIONS)));
		inventories.put(EXGInventory.MUTE_PLAYERS, new ConfigurableMutePlayersInventory(getInventoryFile(EXGInventory.MUTE_PLAYERS)));
		inventories.put(EXGInventory.MUTE_REASONS, new ConfigurableMuteReasonsInventory(getInventoryFile(EXGInventory.MUTE_REASONS)));
		inventories.put(EXGInventory.JAIL_CONFIRMATION, new ConfigurableJailConfirmationInventory(getInventoryFile(EXGInventory.JAIL_CONFIRMATION)));
		inventories.put(EXGInventory.JAIL_DURATIONS, new ConfigurableJailDurationsInventory(getInventoryFile(EXGInventory.JAIL_DURATIONS)));
		inventories.put(EXGInventory.JAIL_EDITING, new ConfigurableJailEditingInventory(getInventoryFile(EXGInventory.JAIL_EDITING)));
		inventories.put(EXGInventory.JAIL_PLAYER_JAIL, new ConfigurableJailPlayerJailInventory(getInventoryFile(EXGInventory.JAIL_PLAYER_JAIL)));
		inventories.put(EXGInventory.JAIL_PLAYERS, new ConfigurableJailPlayersInventory(getInventoryFile(EXGInventory.JAIL_PLAYERS)));
		inventories.put(EXGInventory.JAILS, new ConfigurableJailsInventory(getInventoryFile(EXGInventory.JAILS)));


		inventories.put(EXGInventory.CONDENSE, new ConfigurableCondenseInventory(getInventoryFile(EXGInventory.CONDENSE)));
	}


	private InventoryFile getInventoryFile(EXGInventory inventory) {
		return Main.getInstance().getFilesManager().getInventoryFile(inventory);
	}


	public InventoryFile getInventoryFileByItemPath(String itemPath) {
		String inventoryNameFromItemPath = itemPath.split("\\.")[0];
		Optional<EXGInventory> result = Arrays.stream(EXGInventory.values())
				.filter(inventory -> inventory.getFileName().equalsIgnoreCase(inventoryNameFromItemPath))
				.findFirst();
		if (result.isPresent()) return getInventoryFile(result.get());
		if (itemPath.contains(".items.")) ConsoleLogger.warn("No inventory file was found for item path '" + itemPath + "'.");
		return null;
	}


	public ConfigurableInventory getInventory(EXGInventory inventory) {
		return inventories.get(inventory);
	}


	// -------------------------------------------------- //
}
