package fr.snipertvmc.essentialsxgui.managers;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGLang;
import fr.snipertvmc.essentialsxgui.infrastructure.models.files.ConfigurationFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.files.InventoryFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.files.MessagesFile;
import fr.snipertvmc.essentialsxgui.infrastructure.models.files.ThemeFile;
import fr.snipertvmc.essentialsxgui.utilities.ConsoleLogger;
import fr.snipertvmc.essentialsxgui.utilities.parsers.configuration.ConfigurationParser;
import fr.snipertvmc.essentialsxgui.utilities.parsers.inventories.ConfigurableInventoryParser;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class FilesManager {


	// -------------------------------------------------- //


	private ConfigurationFile configurationFile;
	private MessagesFile messagesFile;
	private ThemeFile themeFile;
	private Set<InventoryFile> inventoriesFiles = new HashSet<>();

	private final String configurationFileVersion = "2.0";
	private final String messagesFileVersion = "2.0";
	private final String themesFileVersion = "1.0";


	// -------------------------------------------------- //


	public void loadFiles() {
		ConsoleLogger.console("\t§6EssentialsX-GUI: §7Loading files...");

		int errorsCount = 0;
		errorsCount += loadAndCheckConfiguration(false);
		loadAndCheckMessages(false);
		errorsCount += loadAndCheckTheme(false);
		errorsCount += loadAndCheckInventories(false);

		String errorsMessage = errorsCount > 0 ? "§c" + errorsCount + " error(s)" : "§a0 errors";

		ConsoleLogger.console("\t§6EssentialsX-GUI: §7Files loading §fcompleted§7 with " + errorsMessage + ".");
	}


	public int reloadFiles() {
		ConsoleLogger.console("\t§6EssentialsX-GUI: §7Reloading files...");

		int errorsCount = 0;
		errorsCount += loadAndCheckConfiguration(true);
		loadAndCheckMessages(true);
		loadAndCheckTheme(true);
		inventoriesFiles = new HashSet<>();
		errorsCount += loadAndCheckInventories(true);

		String errorsMessage = errorsCount > 0 ? "§c" + errorsCount + " error(s)" : "§a0 errors";

		ConsoleLogger.console("\t§6EssentialsX-GUI: §7Files reloading §fcompleted§7 with " + errorsMessage + ".");
		return errorsCount;
	}


	// -------------------------------------------------- //


	private boolean loadYAMLFile(String filePath) {

		try {
			File file = new File(Main.getInstance().getDataFolder(), filePath);

			if (!file.exists()) {
				file.getParentFile().mkdirs();

				if (!filePath.startsWith("lang/messages_")) {
					Main.getInstance().saveResource(filePath, false);

				} else {
					if (Main.getInstance().getResource(filePath) != null) {
						Main.getInstance().saveResource(filePath, false);

					} else {
						try (InputStream in = Main.getInstance().getResource("lang/messages_en.yml")) {
							if (in != null) {
								Files.copy(in, file.toPath());
							}
						}
						if ((configurationFile.isDetailedLoading())) ConsoleLogger.console("\t§6EssentialsX-GUI: §7Creating " + filePath + " file with default English language file...");
					}
				}
			}

			YamlConfiguration yamlFile = YamlConfiguration.loadConfiguration(file);

			if (filePath.equals("configuration.yml")) configurationFile = new ConfigurationFile(yamlFile);
			else if (filePath.startsWith("lang/messages_")) messagesFile = new MessagesFile(yamlFile, configurationFile.getLang());
			else if (filePath.equals("themes/" + configurationFile.getTheme() + "/theme.yml")) themeFile = new ThemeFile(yamlFile);
			else inventoriesFiles.add(new InventoryFile(yamlFile, filePath));
			return true;

		} catch (Exception e) {
			ConsoleLogger.console("\t§6EssentialsX-GUI: §cError while loading " + filePath + ": " + e.getMessage());
			return false;
		}
	}


	private void createBackupYAMLFile(String filePath) {
		Date currentDate = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		String formattedDate = dateFormat.format(currentDate);

		File fileToBackup = new File(Main.getInstance().getDataFolder(), filePath);
		if (fileToBackup.exists()) {

			String fileName = filePath.split("/")[filePath.split("/").length - 1];
			File backupFile = new File(fileToBackup.getParent(), formattedDate + "_" + fileName);
			if (!backupFile.exists()) {

				try {
					boolean success = fileToBackup.renameTo(backupFile);

					if (success) {
						loadYAMLFile(filePath);
					}

				} catch (SecurityException e) {
					throw new RuntimeException("Error while creating backup file: " + e.getMessage());
				}
			}

		} else {
			loadYAMLFile(filePath);
		}
	}


	// -------------------------------------------------- //


	public void checkUpdateForFile(String filePath) {

		String fileVersion;
		String latestVersion;

		if (filePath.equals("configuration.yml")) {
			fileVersion = getConfigurationFile().getFileVersion();
			latestVersion = configurationFileVersion;

		} else if (filePath.startsWith("lang/messages_")) {
			fileVersion = getMessagesFile().getFileVersion();
			latestVersion = messagesFileVersion;

		} else if (filePath.equals("themes/" + configurationFile.getTheme() + "/theme.yml")) {
			fileVersion = getThemeFile().getFileVersion();
			latestVersion = themesFileVersion;

		} else {
			String relativePath = filePath.replace("themes/" + configurationFile.getTheme() + "/", "");
			EXGInventory inventory = EXGInventory.getByPath(relativePath);
			fileVersion = getInventoryFile(inventory).getFileVersion();
			latestVersion = inventory.getFileVersion();
		}

		if (!fileVersion.equals(latestVersion)) {
			Main.getInstance().getFilesManager().createBackupYAMLFile(filePath);
		}
	}


	// -------------------------------------------------- //


	public int loadAndCheckConfiguration(boolean reload) {
		loadYAMLFile("configuration.yml");
		checkUpdateForFile("configuration.yml");
		int errorsCount = ConfigurationParser.isConfigurationValid(configurationFile, false);
		String label = reload ? "Reloaded" : "Loaded";
		if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §8- §fconfiguration.yml: §a" + label);
		return errorsCount;
	}


	public void loadAndCheckMessages(boolean reload) {
		EXGLang lang = configurationFile.getLang();
		String langFileName = "messages_" + lang.getKey() + ".yml";
		loadYAMLFile("lang/" + langFileName);
		checkUpdateForFile("lang/" + langFileName);
		String label = reload ? "Reloaded" : "Loaded";
		if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §8- §f" + langFileName + ": §a" + label);
	}


	public int loadAndCheckTheme(boolean reload) {
		String themePath = "themes/" + configurationFile.getTheme() + "/";
		loadYAMLFile(themePath + "theme.yml");
		checkUpdateForFile(themePath + "theme.yml");
		int errorsCount = 0;
		String label = reload ? "Reloaded" : "Loaded";
		if (!configurationFile.isThemeValid()) ConsoleLogger.console("\t§6EssentialsX-GUI: §cThe selected theme is not valid. Using the default theme instead.");
		if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §7Loading theme: §f" + themeFile.getName() + ": §a" + label);
		if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §8- §f" + themeFile.getDescription());
		if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §8- §f" + themeFile.getAuthors());
		if (Main.getInstance().getDescription().getVersion().equals(themeFile.getPluginVersion())) {
			if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §7The theme is §acompatible §7with the plugin version.");
		} else {
			if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §cThe theme is §cnot compatible §7with the plugin version and could cause §cerrors §7or §cbugs§7.");
			else ConsoleLogger.console("\t§6EssentialsX-GUI: §7Selected theme is §cnot compatible §7with the plugin version and could cause §cerrors §7or §cbugs§7.");
			if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §cCheck the wiki for more information about the theme compatibility.");
			errorsCount++;
		}
		return errorsCount;
	}


	public int loadAndCheckInventories(boolean reload) {
		int errorsCount = 0;
		String themePath = "themes/" + configurationFile.getTheme() + "/";
		for (EXGInventory inventory : EXGInventory.values()) {
			if (!loadYAMLFile(themePath + inventory.getFilePath())) continue;
			checkUpdateForFile(themePath + inventory.getFilePath());
			errorsCount += ConfigurableInventoryParser.isConfigurableInventoryValid(getInventoryFile(inventory), false);
			String label = reload ? "Reloaded" : "Loaded";
			if (configurationFile.isDetailedLoading()) ConsoleLogger.console("\t§6EssentialsX-GUI: §8- §f" + themePath + inventory.getFileName() + ".yml: §a" + label);
		}
		Main.getInstance().getInventoriesManager().loadInventories();
		return errorsCount;
	}


	// -------------------------------------------------- //


	public ConfigurationFile getConfigurationFile() {
		return configurationFile;
	}
	public MessagesFile getMessagesFile() {
		return messagesFile;
	}
	public ThemeFile getThemeFile() {
		return themeFile;
	}
	public InventoryFile getInventoryFile(EXGInventory inventory) {
		String expectedPath = "themes/" + configurationFile.getTheme() + "/" + inventory.getFilePath();
		return inventoriesFiles.stream()
				.filter(inventoryFile -> inventoryFile.getFilePath().equalsIgnoreCase(expectedPath))
				.findFirst()
				.orElse(null);
	}


	// -------------------------------------------------- //
}
