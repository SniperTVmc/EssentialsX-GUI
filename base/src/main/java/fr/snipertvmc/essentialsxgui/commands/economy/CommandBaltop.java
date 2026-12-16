package fr.snipertvmc.essentialsxgui.commands.economy;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.economy.BalanceTopInventory;
import org.bukkit.entity.Player;

public class CommandBaltop extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandBaltop() {
		super("baltop", "balancetop", "ebaltop", "ebalancetop");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isEconomyBalanceTopModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.balancetop");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_BALANCE_TOP_INVENTORY, () -> new BalanceTopInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}