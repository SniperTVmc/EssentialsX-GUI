package fr.snipertvmc.essentialsxgui.commands.punishment;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.punishment.kick.KickPlayersInventory;
import fr.snipertvmc.essentialsxgui.inventories.punishment.kick.KickReasonsInventory;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class CommandKick extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandKick() {
		super("kick", "ekick");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isPunishmentKickModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.kick");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 1) return false;
		if (args.length > 0) {
			OfflinePlayer targetPlayer = findTarget(player, args[0]);
			if (targetPlayer == null) return true;
			if (targetPlayer.getName().equals(player.getName())) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.CANNOT_SELECT_YOURSELF));
				return true;
			}
			openInventory(player, EXGMessage.OPENING_KICK_INVENTORY, () -> new KickReasonsInventory(player, targetPlayer).open(player));
			return true;
		}
		openInventory(player, EXGMessage.OPENING_KICK_INVENTORY, () -> new KickPlayersInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}