package fr.snipertvmc.essentialsxgui.commands.punishment;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.punishment.jail.JailPlayersInventory;
import org.bukkit.entity.Player;

public class CommandJailedplayers extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandJailedplayers() {
		super("jailedplayers", "ejailedplayers", "ejp", "ejailed", "unjail", "eunjail");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isPunishmentJailModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.jails");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_JAIL_INVENTORY, () -> new JailPlayersInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}