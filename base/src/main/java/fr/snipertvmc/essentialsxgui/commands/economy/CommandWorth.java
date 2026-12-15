package fr.snipertvmc.essentialsxgui.commands.economy;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.economy.WorthInventory;
import org.bukkit.entity.Player;

public class CommandWorth extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandWorth() {
		super("worth", "price", "eworth", "eprice");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isEconomyWorthModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.worth");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_WORTH_INVENTORY, () -> new WorthInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}