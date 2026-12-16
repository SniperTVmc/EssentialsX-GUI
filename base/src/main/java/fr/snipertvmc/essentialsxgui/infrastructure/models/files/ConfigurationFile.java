package fr.snipertvmc.essentialsxgui.infrastructure.models.files;

import com.cryptomorin.xseries.XMaterial;
import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGEntryType;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGLang;
import fr.snipertvmc.essentialsxgui.libraries.exglib.Pair;
import fr.snipertvmc.essentialsxgui.utilities.ConsoleLogger;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class ConfigurationFile extends BaseFile {


	// -------------------------------------------------- //


	public ConfigurationFile(YamlConfiguration yamlConfiguration) {
		super(yamlConfiguration, "configuration.yml");
	}


	// -------------------------------------------------- //


	public boolean isDetailedLoading() {
		return getYamlConfiguration().getBoolean("general.detailedLoading", true);
	}

	public boolean checkForUpdates() {
		return getYamlConfiguration().getBoolean("general.checkForUpdates", true);
	}

	public EXGLang getLang() {
		String langString = getYamlConfiguration().getString("general.lang", EXGLang.ENGLISH.getKey());
		return EXGLang.getByKey(langString.toLowerCase());
	}

	public boolean isThemeValid() {
		String theme = getYamlConfiguration().getString("general.theme");
		File themeDirectory = new File(Main.getInstance().getDataFolder(), "themes/" + theme);
		String themePath = "themes/" + theme + "/theme.yml";
		boolean existsAsResource = Main.getInstance().getResource(themePath) != null;
		return (themeDirectory.exists() && themeDirectory.isDirectory()) || existsAsResource;
	}

	public String getTheme() {
		String theme = getYamlConfiguration().getString("general.theme");
		if (!isThemeValid()) {
			return "default";
		}
		return theme;
	}

	public ZoneId getDateTimezone() {
		String zoneIdString = getYamlConfiguration().getString("general.timezone", ZoneId.systemDefault().toString());
		try {
			return ZoneId.of(zoneIdString);

		} catch (Exception exception) {
			ConsoleLogger.warn("The timezone '" + zoneIdString + "' is not valid. Using the system default timezone instead.");
			return ZoneId.systemDefault();
		}
	}

	public boolean isOnlinePlayersOnly() {
		return getYamlConfiguration().getBoolean("general.onlinePlayersOnly", false);
	}

	public boolean useSkinsRestorerForPlayerHeads() {
		return getYamlConfiguration().getBoolean("general.useSkinsRestorerForPlayerHeads", false);
	}


	// -------------------------------------------------- //


	public boolean isHomesModuleEnabled() {
		return getYamlConfiguration().getBoolean("homes.enabled", false);
	}

	public boolean isKitsModuleEnabled() {
		return getYamlConfiguration().getBoolean("kits.enabled", false);
	}

	public boolean isWarpsModuleEnabled() {
		return getYamlConfiguration().getBoolean("warps.enabled", false);
	}

	public boolean isWhoisModuleEnabled() {
		return getYamlConfiguration().getBoolean("whois.enabled", false);
	}

	public boolean isEconomyBalanceTopModuleEnabled() {
		return getYamlConfiguration().getBoolean("economy.balanceTop.enabled", false);
	}
	public boolean isEconomyWorthModuleEnabled() {
		return getYamlConfiguration().getBoolean("economy.worth.enabled", false);
	}
	public boolean isEconomyEcoModuleEnabled() {
		return getYamlConfiguration().getBoolean("economy.eco.enabled", false);
	}
	public boolean isEconomyPayModuleEnabled() {
		return getYamlConfiguration().getBoolean("economy.pay.enabled", false);
	}
	public boolean isEconomySellModuleEnabled() {
		return getYamlConfiguration().getBoolean("economy.sell.enabled", false);
	}
	public boolean isPunishmentKickModuleEnabled() {
		return getYamlConfiguration().getBoolean("punishment.kick.enabled", false);
	}
	public boolean isPunishmentBanModuleEnabled() {
		return getYamlConfiguration().getBoolean("punishment.ban.enabled", false);
	}
	public boolean isPunishmentMuteModuleEnabled() {
		return getYamlConfiguration().getBoolean("punishment.mute.enabled", false);
	}
	public boolean isPunishmentJailModuleEnabled() {
		return getYamlConfiguration().getBoolean("punishment.jail.enabled", false);
	}
	public boolean isOthersCondenseModuleEnabled() {
		return getYamlConfiguration().getBoolean("others.condense.enabled", false);
	}
	public boolean isOthersListModuleEnabled() {
		return getYamlConfiguration().getBoolean("others.list.enabled", false);
	}


	// -------------------------------------------------- //


	public EXGEntryType getEntryType(String module, String entry) {
		String typeString = getYamlConfiguration().getString(module + "." + entry, "CHAT");
		try {
			EXGEntryType entryType = EXGEntryType.valueOf(typeString);
			if (entryType == EXGEntryType.DIALOG) {
				try {
					Class.forName("io.papermc.paper.dialog.Dialog");
				} catch (ClassNotFoundException e) {
					ConsoleLogger.warn("Using 'CHAT' entry type instead of 'DIALOG'. This server does not support dialogs.");
					ConsoleLogger.warn("Please update your server or change the entry type to a supported one in the configuration file.");
					return EXGEntryType.CHAT;
				}
			}
			return entryType;

		} catch (IllegalArgumentException exception) {
			ConsoleLogger.warn("The entry type '" + typeString + "' is not valid for the entry '" + entry + "' in the module '" + module + "'. Using the default type 'CHAT' instead.");
			return EXGEntryType.CHAT;
		}
	}

	public List<Pair<XMaterial, Integer>> getMaterialsList(String path) {

		List<String> materialsStringList = getYamlConfiguration().getStringList(path);
		List<Pair<XMaterial, Integer>> materialsList = new ArrayList<>();

		for (String materialString : materialsStringList) {
			String[] parts = materialString.split(":");
			String materialName = parts[0];
			int dataValue = 0;
			if (parts.length > 1) {
				try {
					dataValue = Integer.parseInt(parts[1]);
				} catch (NumberFormatException exception) {
					ConsoleLogger.warn("The data value '" + parts[1] + "' is not a valid integer for the material '" + materialName + "' in the path '" + path + "'. Using the default data value '0' instead.");
				}
			}
			if (XMaterial.matchXMaterial(materialName).isPresent()) {
				XMaterial material = XMaterial.matchXMaterial(materialName).get();
				materialsList.add(new Pair<>(material, dataValue));
			} else {
				ConsoleLogger.warn("The material '" + materialName + "' is not valid in the path '" + path + "'. Using the default material 'BEDROCK' instead.");
				materialsList.add(new Pair<>(XMaterial.BEDROCK, dataValue));
			}
		}

		return materialsList;
	}


	public String getCharacterList(String path) {
		if (path == null) return null;
		return getYamlConfiguration().getString(path, "regex:^[a-zA-Z0-9_ ]+$");
	}


	// -------------------------------------------------- //


	public int getMinNameLength() {
		return getYamlConfiguration().getInt("general.minNameLength", 3);
	}

	public int getMaxNameLength() {
		return getYamlConfiguration().getInt("general.maxNameLength", 32);
	}

	public boolean mustOpenKitAdminViewByDefault() {
		return getYamlConfiguration().getBoolean("kits.openKitAdminViewByDefault", false);
	}

	public boolean mustOpenWarpAdminViewByDefault() {
		return getYamlConfiguration().getBoolean("warps.openWarpAdminViewByDefault", false);
	}


	public int getDelayForTypingInChat() {
		return getYamlConfiguration().getInt("general.delayForTypingInChat", 10);
	}

	public boolean skipDataEntryProcess() {
		return getYamlConfiguration().getBoolean("general.skipDataEntryProcess", false);
	}

	public String getInstantCreationDefaultHomeName() {
		return getYamlConfiguration().getString("general.instantCreationDefaultValues.homeName", "home_%number%");
	}
	public String getInstantCreationDefaultKitName() {
		return getYamlConfiguration().getString("general.instantCreationDefaultValues.kitName", "kit_%number%");
	}
	public long getInstantCreationDefaultKitDelay() {
		return getYamlConfiguration().getLong("general.instantCreationDefaultValues.kitDelay", 3600L);
	}
	public String getInstantCreationDefaultWarpName() {
		return getYamlConfiguration().getString("general.instantCreationDefaultValues.warpName", "warp_%number%");
	}
	public String getInstantCreationDefaultJailName() {
		return getYamlConfiguration().getString("general.instantCreationDefaultValues.jailName", "jail_%number%");
	}


	public int getDialogButtonsWidth() {
		return getYamlConfiguration().getInt("general.dialogButtonsWidth", 150);
	}


	// -------------------------------------------------- //


	public int getBalanceTopUpdateInterval() {
		return getYamlConfiguration().getInt("economy.balanceTop.updateInterval", 60);
	}


	public boolean canSeeKit(Player player, String kitName) {
		return canSeeElement(player, kitName, "kits.kitsVisibleWithoutPermission", "essentials.kits." + kitName);
	}
	public boolean canSeeWarp(Player player, String warpName) {
		return canSeeElement(player, warpName, "warps.warpsVisibleWithoutPermission", "essentials.warps." + warpName);
	}

	private boolean canSeeElement(Player player, String elementName, String configPath, String permission) {
		Object visibleWithoutPermission = getYamlConfiguration().get(configPath);
		if (visibleWithoutPermission instanceof List<?> list) return list.contains(elementName) || player.hasPermission(permission);
		if (visibleWithoutPermission instanceof String str) return str.equals("ALL") || player.hasPermission(permission);
		return true;
	}


	public boolean hasCustomKitsOrder() {
		return getYamlConfiguration().get("kits.customKitsOrder") instanceof List<?>;
	}
	public List<String> getCustomKitsOrder() {
		return getYamlConfiguration().getStringList("kits.customKitsOrder");
	}


	public boolean hasCustomWarpsOrder() {
		return getYamlConfiguration().get("warps.customWarpsOrder") instanceof List<?>;
	}
	public List<String> getCustomWarpsOrder() {
		return getYamlConfiguration().getStringList("warps.customWarpsOrder");
	}


	public boolean hasCustomJailsOrder() {
		return getYamlConfiguration().get("punishment.jail.customJailsOrder") instanceof List<?>;
	}
	public List<String> getCustomJailsOrder() {
		return getYamlConfiguration().getStringList("punishment.jail.customJailsOrder");
	}


	public Pair<XMaterial, Integer> getDefaultHomeIcon() {
		return getDefaultIcon("homes.defaultHomeIcon", XMaterial.GRASS_BLOCK);
	}

	public Pair<XMaterial, Integer> getDefaultKitIcon() {
		return getDefaultIcon("kits.defaultKitIcon", XMaterial.CHEST);
	}

	public Pair<XMaterial, Integer> getDefaultWarpIcon() {
		return getDefaultIcon("warps.defaultWarpIcon", XMaterial.END_PORTAL_FRAME);
	}

	public Pair<XMaterial, Integer> getDefaultJailIcon() {
		return getDefaultIcon("punishment.jail.defaultJailIcon", XMaterial.IRON_BARS);
	}

	private Pair<XMaterial, Integer> getDefaultIcon(String path, XMaterial fallback) {
		String materialString = getYamlConfiguration().getString(path + ".material", fallback.name());
		int data = getYamlConfiguration().getInt(path + ".data", 0);
		return XMaterial.matchXMaterial(materialString)
				.map(material -> Pair.of(material, data))
				.orElseGet(() -> Pair.of(fallback, 0));
	}


	// -------------------------------------------------- //


	public boolean areSoundsEnabled() {
		return getYamlConfiguration().getBoolean("sounds.enabled", true);
	}

	public String getSound(String path) {
		return getYamlConfiguration().getString("sounds." + path, null);
	}


	// -------------------------------------------------- //


	public String getStorageType() {
		return getYamlConfiguration().getString("storage.type", "SQLite");
	}

	public String getStorageHost() {
		return getYamlConfiguration().getString("storage.mysql.host", "Host not found");
	}
	public String getStoragePort() {
		return getYamlConfiguration().getString("storage.mysql.port", "Port not found");
	}
	public String getStorageDatabase() {
		return getYamlConfiguration().getString("storage.mysql.database", "Database not found");
	}
	public String getStorageUsername() {
		return getYamlConfiguration().getString("storage.mysql.username", "Username not found");
	}
	public String getStoragePassword() {
		return getYamlConfiguration().getString("storage.mysql.password", "Password not found");
	}
	public String getStorageSettings() {
		return getYamlConfiguration().getString("storage.mysql.settings", "Settings not found");
	}
	public long getStorageMaximumPoolSize() {
		return getYamlConfiguration().getLong("storage.mysql.connectionPool.maximumPoolSize", 10L);
	}
	public long getStorageMinimumIdle() {
		return getYamlConfiguration().getLong("storage.mysql.connectionPool.minimumIdle", 10L);
	}
	public long getStorageMaxLifetime() {
		return getYamlConfiguration().getLong("storage.mysql.connectionPool.maxLifetime", 1800000L);
	}
	public long getStorageKeepaliveTime() {
		return getYamlConfiguration().getLong("storage.mysql.connectionPool.keepaliveTime", 0L);
	}
	public long getStorageConnectionTimeout() {
		return getYamlConfiguration().getLong("storage.mysql.connectionPool.connectionTimeout", 5000L);
	}
	public String getStorageTablePrefix() {
		return getYamlConfiguration().getString("storage.mysql.tablePrefix", "exg_");
	}


	// -------------------------------------------------- //
}
