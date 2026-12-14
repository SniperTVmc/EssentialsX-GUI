package fr.snipertvmc.essentialsxgui.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGEntryType;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGEntrySettings;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGJail;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail.ConfigurableJailsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.PaginatedFastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import fr.snipertvmc.essentialsxgui.utilities.data.DataEntryUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class JailsInventory extends PaginatedFastInv {


	// -------------------------------------------------- //


	private final ConfigurableJailsInventory config = (ConfigurableJailsInventory) Main.getInstance().getInventory(EXGInventory.JAILS);


	// -------------------------------------------------- //


	public JailsInventory(Player player, String jailSearch, Set<EXGJail> definedJails) {
		super(
				Main.getInstance().getInventory(EXGInventory.JAILS).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.JAILS).getTitle()
						.build(player)
		);


		InventoriesUtils.insertBorderItems(player, config, this);
		InventoriesUtils.insertCloseItem(player, config.getCloseItem(), this);
		InventoriesUtils.initializePaginatedInventory(player, config, this, config.getInventoryScheme());


		Main.getInstance().getServerDataManager().updateServerJails();

		Set<EXGJail> jails = jailSearch != null ? definedJails :

				Main.getInstance().getEXGServer().getJails()
						.stream()
						.sorted(Comparator.comparing(EXGJail::getName))
						.collect(Collectors.toCollection(LinkedHashSet::new));


		defineJailsItems(player, jails, jailSearch);
		defineCreateJailItem(player);
		defineSearchJailItem(player, jails, jailSearch);
	}


	// -------------------------------------------------- //


	private void defineJailsItems(Player player, Set<EXGJail> jails, String jailSearch) {

		for (EXGJail jail : jails) {

			ConfigurableItem jailItem = config.getJailItem().get();
			ItemStack jailItemStack = InventoriesUtils.getCustomItemStack(jailItem, jail, "jail", player);

			addContent(jailItemStack, e -> {

				if (jailItem.getExtra().isCorrectClick(e.getClick(), "teleportJail")) {
					new JailPlayerJailInventory(player, jail).open(player);

				} else if (jailItem.getExtra().isCorrectClick(e.getClick(), "editJail")) {
					new JailEditingInventory(player, jail).open(player);

				} else if (jailItem.getExtra().isCorrectClick(e.getClick(), "deleteJail")) {
					new JailEditingInventory(player, jail).deleteJail(player, jail);
				}

				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
			});
		}

		if (jails.isEmpty()) {

			if (jailSearch == null) {
				addContent(config.getNoJailsItem().build(player));

			} else {
				addContent(config.getNoSearchJailResultsItem()
						.build(player, Map.of(
								"jailSearch", jailSearch
						)));
			}
		}
	}


	private void defineCreateJailItem(Player player) {

		if (config.getCreateJailItem().isEnabled()) {
			setItem(config.getCreateJailItem().getSlot(), config.getCreateJailItem()
					.build(player), e -> {

				if (Main.getInstance().getPlayerManager().getPlayer(player).canDo("setjail", "essentials.setjail")) {
					createNewJail(player);
					SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
					return;
				}

				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.NO_PERMISSION, null));
				SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
			});
		}
	}


	private void defineSearchJailItem(Player player, Set<EXGJail> jails, String jailSearch) {

		if (jailSearch == null) {
			if (config.getSearchJailItem().isEnabled() && !jails.isEmpty()) {
				setItem(config.getSearchJailItem().getSlot(), config.getSearchJailItem()
						.build(player), e -> {

					searchJail(player);
					SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
				});
			}

		} else {
			if (config.getCancelSearchJailItem().isEnabled()) {
				setItem(config.getCancelSearchJailItem().getSlot(), config.getCancelSearchJailItem()
						.build(player), e -> {

					new JailsInventory(player, null, null).open(player);
					SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
				});
			}
		}
	}


	// -------------------------------------------------- //


	private void createNewJail(Player player) {

		if (Main.getInstance().getConfiguration().skipDataEntryProcess()) {
			String instantCreationDefaultJailName = Main.getInstance().getConfiguration().getInstantCreationDefaultJailName();
			int jailNumber = 1;

			if (instantCreationDefaultJailName.contains("%number%")) {

				List<String> jailsName = Main.getInstance().getServerManager().getEXGServer().getJails().stream()
						.map(EXGJail::getName)
						.toList();

				while (jailsName.contains(instantCreationDefaultJailName.replace("%number%", String.valueOf(jailNumber)))) {
					jailNumber++;
				}
			}

			String finalJailName = instantCreationDefaultJailName
					.replace("%number%", String.valueOf(jailNumber))
					.replace(" ", "_");

			try {
				Main.getInstance().getEssentialsManager().createJailWithPlayer(player, finalJailName);
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_CREATED, Map.of("jailName", finalJailName)));
				new JailsInventory(player, null, null).open(player);
				SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);

			} catch (Exception e) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_CREATION_ERROR));
				new JailsInventory(player, null, null).open(player);
				SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
			}
			return;
		}

		if (!Main.getInstance().getChatManager().canDoChat(player)) {
			return;
		}

		EXGEntryType entryType = Main.getInstance().getConfiguration().getEntryType("punishment.jails", "createNewJailEntryType");
		if (entryType == EXGEntryType.CHAT) {
			player.closeInventory();
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ENTER_NEW_JAIL_NAME_CHAT));
		}

		EXGEntrySettings entrySettings = new EXGEntrySettings(entryType)
				.setAcceptedTypes(List.of(EXGEntryType.CHAT, EXGEntryType.ANVIL, EXGEntryType.DIALOG))
				.setEntryDisplayName(MessagesUtils.getString(EXGMessage.ENTER_NEW_JAIL_NAME))
				.setMinLength(Main.getInstance().getConfiguration().getMinNameLength())
				.setMaxLength(Main.getInstance().getConfiguration().getMaxNameLength());

		DataEntryUtils.processStringEntry(player, entrySettings,

				result -> {

					Pattern pattern = Pattern.compile("^[a-zA-Z0-9 _-]+$");
					if (!pattern.matcher(result.getLeft()).matches()) {
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.INVALID_NAME));
						new JailsInventory(player, null, null).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
						return;
					}

					Set<EXGJail> jails = Main.getInstance().getEXGServer().getJails();
					String jailName = result.getLeft().toLowerCase().replace(" ", "_").replace("-", "_");

					if (jails.stream().anyMatch(jail -> jail.getName().equalsIgnoreCase(jailName))) {
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_NAME_ALREADY_EXISTS, null));
						new JailsInventory(player, null, null).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
						return;
					}

					try {
						Main.getInstance().getEssentialsManager().createJailWithPlayer(player, jailName.replace(" ", "_"));
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_CREATED, Map.of("jailName", jailName)));
						new JailsInventory(player, null, null).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);

					} catch (Exception e) {
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_CREATION_ERROR));
						new JailsInventory(player, null, null).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
					}

				}, entry -> new JailsInventory(player, null, null).open(player)
		);
	}


	private void searchJail(Player player) {

		if (!Main.getInstance().getChatManager().canDoChat(player)) {
			return;
		}

		EXGEntryType entryType = Main.getInstance().getConfiguration().getEntryType("punishment.jails", "searchJailEntryType");
		if (entryType == EXGEntryType.CHAT) {
			player.closeInventory();
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.SEARCH_JAIL_CHAT));
		}

		EXGEntrySettings entrySettings = new EXGEntrySettings(entryType)
				.setAcceptedTypes(List.of(EXGEntryType.CHAT, EXGEntryType.ANVIL, EXGEntryType.DIALOG))
				.setEntryDisplayName(MessagesUtils.getString(EXGMessage.SEARCH_JAIL))
				.setMinLength(1)
				.setMaxLength(Main.getInstance().getConfiguration().getMaxNameLength());

		DataEntryUtils.processStringEntry(player, entrySettings,

				result -> {

					Set<EXGJail> searchJails = Main.getInstance().getEXGServer().getJails()
							.stream()
							.filter(jail -> jail.getDisplayName().toLowerCase().contains(result.getLeft().toLowerCase()) ||
									jail.getName().toLowerCase().contains(result.getLeft().toLowerCase()))
							.sorted(Comparator.comparing(EXGJail::getName))
							.collect(Collectors.toCollection(LinkedHashSet::new));

					if (searchJails.isEmpty()) {
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.NO_JAIL_FOUND));
						new JailsInventory(player, result.getLeft(), searchJails).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
						return;
					}

					new JailsInventory(player, result.getLeft(), searchJails).open(player);
					SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);

				}, entry -> new JailsInventory(player, null, null).open(player)
		);
	}


	// -------------------------------------------------- //


	@Override
	protected void onPageChange(int page) {
		Player player = this.getInventory().getViewers().isEmpty() ? null : (Player) this.getInventory().getViewers().getFirst();
		InventoriesUtils.updateCurrentPageItem(player, config, this);
		SoundsUtils.playSound(player, EXGSound.GUI_PAGE_CHANGE);
	}


	// -------------------------------------------------- //
}
