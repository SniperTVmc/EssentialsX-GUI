package fr.snipertvmc.essentialsxgui.utilities.parsers.configuration.modules;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.utilities.parsers.configuration.ConfigurationPropertyParser;
import org.bukkit.configuration.ConfigurationSection;

public class PunishmentConfigurationParser {


	// -------------------------------------------------- //


	public static int isPunishmentModuleValid(ConfigurationSection punishmentModule, boolean silence) {
		int errorsCount = 0;



		// Validate the punishment section
		if (!ConfigurationPropertyParser.isSectionValid(punishmentModule, "punishment", silence)) return 1;


		// Get the punishment sections
		ConfigurationSection kickSection = punishmentModule.getConfigurationSection("kick");
		ConfigurationSection banSection = punishmentModule.getConfigurationSection("ban");
		ConfigurationSection muteSection = punishmentModule.getConfigurationSection("mute");
		ConfigurationSection jailSection = punishmentModule.getConfigurationSection("jail");


		// Validate the punishment module properties
		errorsCount += isKickModuleValid(kickSection, silence);
		errorsCount += isBanModuleValid(banSection, silence);
		errorsCount += isMuteModuleValid(muteSection, silence);
		errorsCount += isJailModuleValid(jailSection, silence);
		return errorsCount;
	}


	// -------------------------------------------------- //


	private static int isKickModuleValid(ConfigurationSection kickSection, boolean silence) {
		int errorsCount = 0;
		if (!ConfigurationPropertyParser.isSectionValid(kickSection, "punishment.kick", silence)) return 1;
		if (!ConfigurationPropertyParser.isBooleanValid(kickSection.get("enabled"), "punishment.kick.enabled", silence)) errorsCount++;
		if (!Main.getInstance().getConfiguration().isPunishmentKickModuleEnabled()) return 0;
		return errorsCount;
	}


	private static int isBanModuleValid(ConfigurationSection banSection, boolean silence) {
		int errorsCount = 0;
		if (!ConfigurationPropertyParser.isSectionValid(banSection, "punishment.ban", silence)) return 1;
		if (!ConfigurationPropertyParser.isBooleanValid(banSection.get("enabled"), "punishment.ban.enabled", silence)) errorsCount++;
		if (!Main.getInstance().getConfiguration().isPunishmentBanModuleEnabled()) return 0;
		return errorsCount;
	}


	private static int isMuteModuleValid(ConfigurationSection muteSection, boolean silence) {
		int errorsCount = 0;
		if (!ConfigurationPropertyParser.isSectionValid(muteSection, "punishment.mute", silence)) return 1;
		if (!ConfigurationPropertyParser.isBooleanValid(muteSection.get("enabled"), "punishment.mute.enabled", silence)) errorsCount++;
		if (!Main.getInstance().getConfiguration().isPunishmentMuteModuleEnabled()) return 0;
		return errorsCount;
	}


	private static int isJailModuleValid(ConfigurationSection jailSection, boolean silence) {
		int errorsCount = 0;
		if (!ConfigurationPropertyParser.isSectionValid(jailSection, "punishment.jail", silence)) return 1;
		if (!ConfigurationPropertyParser.isBooleanValid(jailSection.get("enabled"), "punishment.jail.enabled", silence)) errorsCount++;
		if (!Main.getInstance().getConfiguration().isPunishmentJailModuleEnabled()) return 0;
		if (!ConfigurationPropertyParser.isMultipleChoiceValueValid(jailSection.get("createNewJailEntryType"), "jails.createNewJailEntryType", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isMultipleChoiceValueValid(jailSection.get("searchJailEntryType"), "jails.searchJailEntryType", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isMultipleChoiceValueValid(jailSection.get("changeJailDisplayNameEntryType"), "jails.changeJailDisplayNameEntryType", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isMultipleChoiceValueValid(jailSection.get("changeJailIconEntryType"), "jails.changeJailIconEntryType", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isMaterialsListValid(jailSection.get("changeJailIconMaterialsList"), "jails.changeJailIconMaterialsList", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isCharactersListValid(jailSection.get("changeJailDisplayNameCharactersList"), "jails.changeJailDisplayNameCharactersList", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isMultipleChoiceValueValid(jailSection.get("deleteJailEntryType"), "jails.deleteJailEntryType", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isElementsListValid(jailSection.get("customJailsOrder"), "jails.customJailsOrder", silence)) errorsCount++;
		if (!ConfigurationPropertyParser.isDefaultIconValid(jailSection.getConfigurationSection("defaultJailIcon"), "jails.defaultJailIcon", silence)) errorsCount++;
		return errorsCount;
	}


	// -------------------------------------------------- //
}
