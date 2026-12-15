package fr.snipertvmc.essentialsxgui.hooks;

import fr.snipertvmc.essentialsxgui.Main;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;

public class VaultHook {


	// -------------------------------------------------- //


	public boolean isSupported() {
		try {
			Class.forName("net.milkbowl.vault.permission.Permission");
			setupPermissions();
			return true;

		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	// -------------------------------------------------- //


	private Permission permission;
	private boolean hookAttempted = false;


	// -------------------------------------------------- //


	private void setupPermissions() {
		hookAttempted = true;
		Plugin vaultPlugin = Bukkit.getPluginManager().getPlugin("Vault");
		if (vaultPlugin == null || !vaultPlugin.isEnabled()) return;
		RegisteredServiceProvider<Permission> rsp = Bukkit.getServicesManager().getRegistration(Permission.class);
		if (rsp != null) permission = rsp.getProvider();
	}


	// -------------------------------------------------- //


	public Permission getPermission() {
		if (!hookAttempted) setupPermissions();
		return permission;
	}


	public String getPrimaryGroup(Player player) {
		if (player == null || !isSupported()) return null;

		String group = permission.getPrimaryGroup(player);
		if (group == null || group.isBlank()) return null;

		return group.toLowerCase();
	}


	public boolean isInPrimaryGroup(Player player, String groupName) {
		if (player == null || groupName == null || !isSupported()) return false;

		String primaryGroup = getPrimaryGroup(player);
		return primaryGroup != null && primaryGroup.equalsIgnoreCase(groupName);
	}


	// -------------------------------------------------- //


	public boolean isPlayerInGroup(Player player, String groupName) {
		if (player == null || groupName == null || !isSupported()) return false;

		String primaryGroup = Main.getInstance().getHookManager().getVaultHook().getPrimaryGroup(player);
		return primaryGroup != null && primaryGroup.equalsIgnoreCase(groupName);
	}


	// -------------------------------------------------- //
}