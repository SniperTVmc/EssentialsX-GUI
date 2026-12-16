package fr.snipertvmc.essentialsxgui.commands;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.inventories.CondenseInventory;
import org.bukkit.entity.Player;

public class CommandCondense extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandCondense() {
		super("condense", "econdense");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isOthersCondenseModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.condense");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		openInventory(player, EXGMessage.OPENING_CONDENSE_INVENTORY, () -> new CondenseInventory(player).open(player));
		return true;
	}


	// -------------------------------------------------- //
}