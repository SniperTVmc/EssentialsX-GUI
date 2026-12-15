package fr.snipertvmc.essentialsxgui.commands;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.list.ListGroupsInventory;
import org.bukkit.entity.Player;

public class CommandList extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandList() {
		super("list", "elist", "who", "ewho", "plist", "eplist", "playerlist", "eplayerlist", "online", "eonline");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isOthersListModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.list");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_LIST_INVENTORY, () -> new ListGroupsInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}