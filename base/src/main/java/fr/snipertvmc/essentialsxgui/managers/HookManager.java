package fr.snipertvmc.essentialsxgui.managers;

import fr.snipertvmc.essentialsxgui.hooks.*;

public class HookManager {


	// -------------------------------------------------- //


	private EssentialsHook essentialsHook = null;
	private PlaceholderAPIHook placeholderAPIHook = null;
	private SkinsRestorerHook skinsRestorerHook = null;
	private VaultHook vaultHook = null;
	private WorldGuardHook  worldGuardHook = null;


	// -------------------------------------------------- //


	public HookManager() {
		if (isEssentialsSupported()) essentialsHook = new EssentialsHook();
		if (isPlaceholderAPISupported()) placeholderAPIHook = new PlaceholderAPIHook();
		if (isSkinsRestorerSupported()) skinsRestorerHook = new SkinsRestorerHook();
		if (isVaultSupported()) vaultHook = new VaultHook();
		if (isWorldGuardSupported()) worldGuardHook = new WorldGuardHook();
	}


	// -------------------------------------------------- //


	public EssentialsHook getEssentialsHook() {
		return essentialsHook;
	}
	public PlaceholderAPIHook getPlaceholderAPIHook() {
		return placeholderAPIHook;
	}
	public SkinsRestorerHook getSkinsRestorerHook() {
		return skinsRestorerHook;
	}
	public VaultHook getVaultHook() {
		return vaultHook;
	}
	public WorldGuardHook getWorldGuardHook() {
		return worldGuardHook;
	}


	// -------------------------------------------------- //


	public boolean isEssentialsSupported() {
		try {
			Class.forName("com.earth2me.essentials.Essentials");
			return true;
		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	public boolean isPlaceholderAPISupported() {
		try {
			Class.forName("me.clip.placeholderapi.PlaceholderAPI");
			return true;
		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	public boolean isSkinsRestorerSupported() {
		try {
			Class.forName("net.skinsrestorer.api.SkinsRestorer");
			return true;
		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	public boolean isVaultSupported() {
		try {
			Class.forName("net.milkbowl.vault.permission.Permission");
			return true;
		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	public boolean isWorldGuardSupported() {
		try {
			Class.forName("com.sk89q.worldguard.WorldGuard");
			return true;
		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	// -------------------------------------------------- //
}
