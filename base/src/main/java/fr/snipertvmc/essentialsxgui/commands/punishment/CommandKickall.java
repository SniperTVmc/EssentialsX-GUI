package fr.snipertvmc.essentialsxgui.commands.punishment;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.punishment.kick.KickReasonsInventory;
import org.bukkit.entity.Player;

public class CommandKickall extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandKickall() {
		super("kickall", "ekickall");
	}


	// -------------------------------------------------- //

	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isPunishmentKickModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.kickall");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_KICK_INVENTORY, () -> new KickReasonsInventory(player, null).open(player));
		return true;
	}


	// -------------------------------------------------- //
}