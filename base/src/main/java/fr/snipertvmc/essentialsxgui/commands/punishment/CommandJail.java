package fr.snipertvmc.essentialsxgui.commands.punishment;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.punishment.jail.JailsInventory;
import org.bukkit.entity.Player;

public class CommandJail extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandJail() {
		super("jail", "ejail", "jails", "ejails", "togglejail", "etogglejail", "tjail", "etjail");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isPunishmentJailModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.togglejail");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_JAIL_INVENTORY, () -> new JailsInventory(player, null, null).open(player));
		return true;
	}


	// -------------------------------------------------- //
}