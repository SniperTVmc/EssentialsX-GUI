package fr.snipertvmc.essentialsxgui.commands.punishment;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.punishment.mute.MutePlayersInventory;
import fr.snipertvmc.essentialsxgui.inventories.punishment.mute.MuteReasonsInventory;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class CommandMute extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandMute() {
		super("mute", "emute");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isPunishmentMuteModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.mute");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 1) return false;
		if (args.length > 0) {
			OfflinePlayer targetPlayer = findTarget(player, args[0]);
			if (targetPlayer == null) return true;
			if (isExempt(player, targetPlayer, "essentials.mute.exempt", false)) {
				sendCannotPunish(player, args[0]);
				return true;
			}
			if (targetPlayer.getName().equals(player.getName())) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.CANNOT_SELECT_YOURSELF));
				return true;
			}
			if (!targetPlayer.isOnline() && !player.hasPermission("essentials.mute.offline")) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.PLAYER_NOT_FOUND));
				return true;
			}
			openInventory(player, EXGMessage.OPENING_MUTE_INVENTORY, () -> new MuteReasonsInventory(player, targetPlayer).open(player));
			return true;
		}
		openInventory(player, EXGMessage.OPENING_MUTE_INVENTORY, () -> new MutePlayersInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}