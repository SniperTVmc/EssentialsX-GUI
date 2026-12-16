package fr.snipertvmc.essentialsxgui.commands.economy;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.economy.SellInventory;
import org.bukkit.entity.Player;

public class CommandSell extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandSell() {
		super("sell", "esell");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isEconomySellModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.sell") && player.hasPermission("essentials.sell.bulk");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_SELL_INVENTORY, () -> new SellInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}