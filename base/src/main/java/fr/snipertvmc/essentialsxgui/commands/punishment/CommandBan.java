package fr.snipertvmc.essentialsxgui.commands.punishment;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.punishment.ban.BanPlayersInventory;
import fr.snipertvmc.essentialsxgui.inventories.punishment.ban.BanReasonsInventory;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class CommandBan extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandBan() {
		super("ban", "eban");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isPunishmentBanModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.ban");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 1) return false;
		if (args.length > 0) {
			OfflinePlayer targetPlayer = findTarget(player, args[0]);
			if (targetPlayer == null) return true;
			if (isExempt(player, targetPlayer, "essentials.ban.exempt", false)) {
				sendCannotPunish(player, args[0]);
				return true;
			}
			if (targetPlayer.getName().equals(player.getName())) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.CANNOT_SELECT_YOURSELF));
				return true;
			}
			if (!targetPlayer.isOnline() && !player.hasPermission("essentials.ban.offline")) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.PLAYER_NOT_FOUND));
				return true;
			}
			openInventory(player, EXGMessage.OPENING_BAN_INVENTORY, () -> new BanReasonsInventory(player, targetPlayer, false).open(player));
			return true;
		}
		openInventory(player, EXGMessage.OPENING_BAN_INVENTORY, () -> new BanPlayersInventory(player, false).open(player));
		return true;
	}


	// -------------------------------------------------- //
}