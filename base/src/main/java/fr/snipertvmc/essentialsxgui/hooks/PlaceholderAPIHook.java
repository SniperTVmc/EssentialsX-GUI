package fr.snipertvmc.essentialsxgui.hooks;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

import java.util.List;

public class PlaceholderAPIHook {


	// -------------------------------------------------- //


	public String setPlaceholders(Player player, String text) {
		return PlaceholderAPI.setPlaceholders(player, text);
	}


	public List<String> setPlaceholders(Player player, List<String> text) {
		return PlaceholderAPI.setPlaceholders(player, text);
	}


	// -------------------------------------------------- //
}
