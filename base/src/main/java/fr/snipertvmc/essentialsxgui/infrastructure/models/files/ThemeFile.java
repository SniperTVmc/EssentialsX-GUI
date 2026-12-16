package fr.snipertvmc.essentialsxgui.infrastructure.models.files;

import org.bukkit.configuration.file.YamlConfiguration;

import java.util.List;

public class ThemeFile extends BaseFile {


	// -------------------------------------------------- //


	public ThemeFile(YamlConfiguration yamlConfiguration) {
		super(yamlConfiguration, "theme.yml");
	}


	// -------------------------------------------------- //


	public String getName() {
		return getYamlConfiguration().getString("name");
	}

	public String getDescription() {
		return getYamlConfiguration().getString("description");
	}

	public List<String> getAuthors() {
		return getYamlConfiguration().getStringList("authors");
	}

	public String getPluginVersion() {
		return getYamlConfiguration().getString("pluginVersion");
	}


	// -------------------------------------------------- //
}
