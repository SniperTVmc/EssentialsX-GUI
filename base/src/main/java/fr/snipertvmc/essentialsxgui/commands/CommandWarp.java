package fr.snipertvmc.essentialsxgui.commands;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGPermission;
import fr.snipertvmc.essentialsxgui.inventories.warps.WarpsAdminViewInventory;
import fr.snipertvmc.essentialsxgui.inventories.warps.WarpsPlayerViewInventory;
import org.bukkit.entity.Player;

public class CommandWarp extends AbstractEssentialsCommand {


	// -------------------------------------------------- //


	public CommandWarp() {
		super("warp", "warps", "ewarp", "ewarps");
	}


	// -------------------------------------------------- //


	@Override
	protected boolean isModuleEnabled() {
		return Main.getInstance().getConfiguration().isWarpsModuleEnabled();
	}


	@Override
	protected boolean hasPermission(Player player) {
		return player.hasPermission("essentials.warp");
	}


	@Override
	protected boolean execute(Player player, String label, String[] args) {
		if (args.length > 0) return false;
		if (player.hasPermission(EXGPermission.WARPS_ADMIN.get()) && Main.getInstance().getConfiguration().mustOpenWarpAdminViewByDefault()) {
			openInventory(player, EXGMessage.OPENING_ADMIN_WARPS_INVENTORY, () -> new WarpsAdminViewInventory(player, null, null).open(player));
		} else {
			openInventory(player, EXGMessage.OPENING_PLAYER_WARPS_INVENTORY, () -> new WarpsPlayerViewInventory(player, null, null).open(player));
		}
		return true;
	}


	// -------------------------------------------------- //
}