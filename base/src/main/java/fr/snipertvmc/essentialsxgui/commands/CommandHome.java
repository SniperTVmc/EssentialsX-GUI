package fr.snipertvmc.essentialsxgui.commands;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.homes.HomesInventory;
import org.bukkit.entity.Player;

public class CommandHome extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandHome() {
		super("home", "homes", "ehome", "ehomes");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isHomesModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.home");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_HOMES_INVENTORY, () -> new HomesInventory(player, null, null).open(player));
		return true;
	}


	// -------------------------------------------------- //
}