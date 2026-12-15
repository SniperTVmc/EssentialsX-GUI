package fr.snipertvmc.essentialsxgui.managers;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.commands.*;
import fr.snipertvmc.essentialsxgui.commands.economy.CommandBaltop;
import fr.snipertvmc.essentialsxgui.commands.economy.CommandEco;
import fr.snipertvmc.essentialsxgui.commands.economy.CommandSell;
import fr.snipertvmc.essentialsxgui.commands.economy.CommandWorth;
import fr.snipertvmc.essentialsxgui.commands.punishment.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandManager {


	// -------------------------------------------------- //


	private final Map<String, AbstractEssentialsCommand> commandsByAlias = new HashMap<>();


	// -------------------------------------------------- //


	public CommandManager() {
		registerAll(List.of(
				new CommandHome(),
				new CommandKit(),
				new CommandWarp(),
				new CommandWhois(),

				new CommandBaltop(),
				new CommandWorth(),
				new CommandEco(),
				new CommandSell(),

				new CommandKick(),
				new CommandKickall(),
				new CommandBan(),
				new CommandTempban(),
				new CommandBanip(),
				new CommandMute(),
				new CommandJail(),
				new CommandJailedplayers(),

				new CommandCondense()
		));


		// Vault-based commands
		if (Main.getInstance().getHookManager().getVaultHook().isSupported()) {
			registerAll(List.of(
					new CommandList()
			));
		}
	}


	// -------------------------------------------------- //


	public int getRegisteredCommandsCount() {
		return commandsByAlias.size();
	}


	public AbstractEssentialsCommand getCommand(String alias) {
		return commandsByAlias.get(alias.toLowerCase());
	}


	public void registerAll(List<AbstractEssentialsCommand> commands) {
		for (AbstractEssentialsCommand command : commands) {
			for (String alias : command.getAliases()) {
				commandsByAlias.put(alias.toLowerCase(), command);
			}
		}
	}


	// -------------------------------------------------- //
}
