package fr.snipertvmc.essentialsxgui.commands.economy;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGEcoAction;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.economy.EcoAmountInventory;
import fr.snipertvmc.essentialsxgui.inventories.economy.EcoPlayersInventory;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.Map;

public class CommandEco extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandEco() {
		super("eco", "economy", "eeco", "eeconomy");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isEconomyEcoModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.eco");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 2) return false;

		if (args.length == 2) {
			EXGEcoAction ecoAction = switch (args[0].toLowerCase()) {
				case "give", "add" -> EXGEcoAction.GIVE;
				case "take", "remove" -> EXGEcoAction.TAKE;
				case "set" -> EXGEcoAction.SET;
				case "reset" -> EXGEcoAction.RESET;
				default -> null;
			};

			if (ecoAction == null) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ARGUMENT_NOT_FOUND, Map.of("argument", args[0])));
				return true;
			}

			OfflinePlayer targetPlayer = findTarget(player, args[1]);
			if (targetPlayer == null) return true;
			if (targetPlayer.getName().equals(player.getName())) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.CANNOT_SELECT_YOURSELF));
				return true;
			}

			openInventory(player, EXGMessage.OPENING_ECO_INVENTORY, () -> new EcoAmountInventory(player, targetPlayer, ecoAction).open(player));
			return true;
		}

		openInventory(player, EXGMessage.OPENING_ECO_INVENTORY, () -> new EcoPlayersInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}