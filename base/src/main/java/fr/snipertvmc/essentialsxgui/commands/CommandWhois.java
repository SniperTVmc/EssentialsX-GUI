package fr.snipertvmc.essentialsxgui.commands;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.whois.WhoisPlayersInventory;
import fr.snipertvmc.essentialsxgui.inventories.whois.WhoisViewInventory;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class CommandWhois extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandWhois() {
		super("whois", "ewhois");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isWhoisModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.whois");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 1) return false;
		if (args.length > 0) {
			OfflinePlayer targetPlayer = findTarget(player, args[0]);
			if (targetPlayer == null) return true;

			openInventory(player, EXGMessage.OPENING_WHOIS_INVENTORY, () -> new WhoisViewInventory(player, targetPlayer).open(player));
			return true;
		}
		openInventory(player, EXGMessage.OPENING_WHOIS_INVENTORY, () -> new WhoisPlayersInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}