package fr.snipertvmc.essentialsxgui.events.command;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.AbstractEssentialsCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class EssentialsCommandListener implements Listener {


	// -------------------------------------------------- //


	@EventHandler(ignoreCancelled = true)
	public void onPlayerCommandPreprocess(PlayerCommandPreprocessEvent event) {
		String[] parts = event.getMessage().trim().split("\\s+");
		if (parts.length == 0 || parts[0].isEmpty()) return;

		String label = parts[0]
				.replaceFirst("^/", "")
				.replaceFirst("(?i)^essentials:", "")
				.toLowerCase();

		AbstractEssentialsCommand command = Main.getInstance().getCommandManager().getCommand(label);
		if (command == null) return;

		String[] args = new String[parts.length - 1];
		System.arraycopy(parts, 1, args, 0, args.length);

		if (command.tryExecute(event.getPlayer(), label, args)) {
			event.setCancelled(true);
		}
	}


	// -------------------------------------------------- //
}