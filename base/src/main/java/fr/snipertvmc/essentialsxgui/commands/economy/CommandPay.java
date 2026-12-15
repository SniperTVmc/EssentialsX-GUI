package fr.snipertvmc.essentialsxgui.commands.economy;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGEcoAction;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.economy.EcoAmountInventory;
import fr.snipertvmc.essentialsxgui.inventories.economy.EcoPlayersInventory;
import fr.snipertvmc.essentialsxgui.inventories.economy.PayAmountInventory;
import fr.snipertvmc.essentialsxgui.inventories.economy.PayPlayersInventory;
import fr.snipertvmc.essentialsxgui.inventories.whois.WhoisViewInventory;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.Map;

public class CommandPay extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandPay() {
		super("pay", "epay");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isEconomyEcoModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.pay");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 1) return false;
		if (args.length > 0) {
			if ((args[0].equalsIgnoreCase("*") || args[0].equalsIgnoreCase("**"))) {
				if (!player.hasPermission("essentials.pay.multiple")) {
					TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.NO_PERMISSION));
					return true;
				}
				openInventory(player, EXGMessage.OPENING_PAY_INVENTORY, () -> new PayAmountInventory(player, null).open(player));
				return true;
			}
			OfflinePlayer targetPlayer = findTarget(player, args[0]);
			if (targetPlayer == null) return true;
			if (targetPlayer.getName().equals(player.getName())) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.CANNOT_SELECT_YOURSELF));
				return true;
			}
			openInventory(player, EXGMessage.OPENING_PAY_INVENTORY, () -> new PayAmountInventory(player, targetPlayer).open(player));
			return true;
		}
		openInventory(player, EXGMessage.OPENING_PAY_INVENTORY, () -> new PayPlayersInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}