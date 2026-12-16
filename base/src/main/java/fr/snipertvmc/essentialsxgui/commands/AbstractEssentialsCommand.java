package fr.snipertvmc.essentialsxgui.commands;

import com.earth2me.essentials.User;
import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.net.InetSocketAddress;
import java.util.List;
import java.util.Map;

public abstract class AbstractEssentialsCommand {


	// -------------------------------------------------- //


	private final List<String> aliases;


	// -------------------------------------------------- //


	public AbstractEssentialsCommand(String... aliases) {
		this.aliases = List.of(aliases);
	}


	// -------------------------------------------------- //


	public List<String> getAliases() {
		return aliases;
	}


	// -------------------------------------------------- //


	public final boolean tryExecute(Player player, String label, String[] args) {
		if (!isModuleEnabled()) {
			return false;
		}
		if (!hasPermission(player)) {
			return false;
		}
		return execute(player, label, args);
	}


	// -------------------------------------------------- //


	protected abstract boolean isModuleEnabled();

	protected abstract boolean hasPermission(Player player);

	protected abstract boolean execute(Player player, String label, String[] args);


	// -------------------------------------------------- //


	protected void openInventory(Player player, EXGMessage message, Runnable openAction) {
		TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(message));
		openAction.run();
		SoundsUtils.playSound(player, EXGSound.GUI_OPEN);
	}


	protected OfflinePlayer findTarget(Player sender, String targetName) {
		OfflinePlayer target = Main.getInstance().getServer().getOfflinePlayer(targetName);
		boolean isUnknown = Main.getInstance().getEssentials().getUser(targetName) == null;
		if ((Main.getInstance().getConfiguration().isOnlinePlayersOnly() && !target.isOnline() || isUnknown)) {
			TextUtils.sendMessageToCommandSender(sender, MessagesUtils.getString(EXGMessage.PLAYER_NOT_FOUND, Map.of("player", targetName)));
			return null;
		}
		return target;
	}


	protected boolean isExempt(Player sender, OfflinePlayer target, String specificExemptPerm, boolean checkIp) {
		if (target.getName().equals(sender.getName())) return true;
		User user = Main.getInstance().getEssentials().getOfflineUser(target.getName());
		if (user.isAuthorized("essentials.exempt") || user.isAuthorized(specificExemptPerm)) return true;
		if (checkIp && target.isOnline()) {
			String senderIP = getHostAddress(sender);
			String targetIP = getHostAddress(target);
			return senderIP != null && senderIP.equals(targetIP);
		}
		return false;
	}


	protected void sendCannotPunish(Player sender, String targetName) {
		TextUtils.sendMessageToCommandSender(sender, MessagesUtils.getString(EXGMessage.CANT_PUNISH_THIS_PLAYER, Map.of("player", targetName)));
	}


	// -------------------------------------------------- //


	private String getHostAddress(OfflinePlayer player) {
		if (!player.isOnline()) return null;
		InetSocketAddress address = player.getPlayer().getAddress();
		return (address != null && address.getAddress() != null) ? address.getAddress().getHostAddress() : null;
	}


	// -------------------------------------------------- //
}