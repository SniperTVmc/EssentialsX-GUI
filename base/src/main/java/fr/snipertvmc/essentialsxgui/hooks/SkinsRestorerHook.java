package fr.snipertvmc.essentialsxgui.hooks;

import net.skinsrestorer.api.SkinsRestorer;
import net.skinsrestorer.api.SkinsRestorerProvider;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import java.util.Optional;
import java.util.UUID;

public class SkinsRestorerHook {


	// -------------------------------------------------- //


	private SkinsRestorer skinsRestorer;


	// -------------------------------------------------- //


	public boolean isSupported() {
		try {
			Class.forName("net.skinsrestorer.api.SkinsRestorer");
			skinsRestorer = SkinsRestorerProvider.get();
			return true;

		} catch (ClassNotFoundException e) {
			return false;
		}
	}


	// -------------------------------------------------- //


	public Optional<SkinProperty> getSkinProperty(String owner) {
		if (skinsRestorer == null || owner == null || owner.isEmpty()) return Optional.empty();

		try {
			UUID uuid = parseUuidOrNull(owner);
			String name = owner;

			if (uuid == null) {
				OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(owner);
				uuid = offlinePlayer.getUniqueId();
				if (offlinePlayer.getName() != null) name = offlinePlayer.getName();
			}

			return skinsRestorer.getPlayerStorage().getSkinForPlayer(uuid, name);

		} catch (DataRequestException e) {
			return Optional.empty();
		}
	}


	// -------------------------------------------------- //


	private UUID parseUuidOrNull(String value) {
		try {
			return UUID.fromString(value);
		} catch (IllegalArgumentException ignored) {
			return null;
		}
	}


	// -------------------------------------------------- //
}
