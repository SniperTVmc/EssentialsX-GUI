package fr.snipertvmc.essentialsxgui.managers;

import fr.snipertvmc.essentialsxgui.hooks.*;

public class HookManager {


	// -------------------------------------------------- //


	private final EssentialsHook essentialsHook;
	private final PlaceholderAPIHook placeholderAPIHook;
	private final SkinsRestorerHook skinsRestorerHook;
	private final VaultHook vaultHook;
	private final WorldGuardHook  worldGuardHook;


	// -------------------------------------------------- //


	public HookManager() {
		essentialsHook = new EssentialsHook();
		placeholderAPIHook = new PlaceholderAPIHook();
		skinsRestorerHook = new SkinsRestorerHook();
		vaultHook = new VaultHook();
		worldGuardHook = new WorldGuardHook();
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
}
