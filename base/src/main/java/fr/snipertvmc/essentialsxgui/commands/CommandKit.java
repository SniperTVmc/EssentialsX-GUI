package fr.snipertvmc.essentialsxgui.commands;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGPermission;
import fr.snipertvmc.essentialsxgui.inventories.kits.KitsAdminViewInventory;
import fr.snipertvmc.essentialsxgui.inventories.kits.KitsPlayerViewInventory;
import org.bukkit.entity.Player;

public class CommandKit extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandKit() {
		super("kit", "kits", "ekit", "ekits");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isKitsModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.kit");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		if (player.hasPermission(EXGPermission.KITS_ADMIN.get()) && Main.getInstance().getConfiguration().mustOpenKitAdminViewByDefault()) {
			openInventory(player, EXGMessage.OPENING_ADMIN_KITS_INVENTORY, () -> new KitsAdminViewInventory(player, null, null).open(player));
		} else {
			openInventory(player, EXGMessage.OPENING_PLAYER_KITS_INVENTORY, () -> new KitsPlayerViewInventory(player, null, null).open(player));
		}
		return true;
	}


	// -------------------------------------------------- //
}