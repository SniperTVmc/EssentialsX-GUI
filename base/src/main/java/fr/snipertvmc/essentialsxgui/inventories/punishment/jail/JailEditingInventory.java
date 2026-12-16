package fr.snipertvmc.essentialsxgui.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGEntryType;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGEntrySettings;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGJail;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail.ConfigurableJailEditingInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.FastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import fr.snipertvmc.essentialsxgui.utilities.data.DataEntryUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JailEditingInventory extends FastInv {


	// -------------------------------------------------- //


	private final ConfigurableJailEditingInventory config = (ConfigurableJailEditingInventory) Main.getInstance().getInventory(EXGInventory.JAIL_EDITING);


	// -------------------------------------------------- //


	public JailEditingInventory(Player player, EXGJail jail) {
		super(
				Main.getInstance().getInventory(EXGInventory.JAIL_EDITING).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.JAIL_EDITING).getTitle()
						.build(player, Map.of(
								"player", player.getName(),
								"jailName", jail.getName(),
								"jailDisplayName", jail.getDisplayName()))
		);


		InventoriesUtils.insertBorderItems(player, config, this);


		if (config.getPreviewJailItem().isEnabled()) {

			ConfigurableItem previewJailItem = config.getPreviewJailItem().get();
			previewJailItem.setMaterial(jail.getMaterial().name());
			previewJailItem.setData(jail.getData());

			ItemStack previewJailItemStack;

			if (jail.getCustomItemStack() != null) {
				previewJailItemStack = jail.getCustomItemStack().clone();
				ItemMeta meta = previewJailItemStack.getItemMeta();

				meta.setDisplayName(previewJailItem.getDisplayName()
						.replace("{jailDisplayName}", jail.getDisplayName())
						.replace("{jailName}", jail.getName()));

				meta.setLore(previewJailItem.getLore().stream()
						.map(line -> line
								.replace("{jailDisplayName}", jail.getDisplayName())
								.replace("{jailName}", jail.getName()))
						.collect(Collectors.toList()));

				previewJailItemStack.setItemMeta(meta);

			} else {
				previewJailItemStack = previewJailItem
						.build(player, Map.of(
								"jailDisplayName", jail.getDisplayName(),
								"jailName", jail.getName()
						));
			}

			setItem(config.getPreviewJailItem().getSlot(), previewJailItemStack);
		}


		if (config.getChangeDisplayNameItem().isEnabled()) {
			setItem(config.getChangeDisplayNameItem().getSlot(), config.getChangeDisplayNameItem()
					.build(player, Map.of(
							"jailName", jail.getName(),
							"jailDisplayName", jail.getDisplayName()
					)), e -> {

				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
				changeJailDisplayName(player, jail);
			});
		}


		if (config.getChangeIconItem().isEnabled()) {
			setItem(config.getChangeIconItem().getSlot(), config.getChangeIconItem()
					.build(player, Map.of(
							"jailName", jail.getName()
					)), e -> {

				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
				changeJailIcon(player, jail);
			});
		}

		if (config.getDeleteJailItem().isEnabled()) {
			setItem(config.getDeleteJailItem().getSlot(), config.getDeleteJailItem()
					.build(player, Map.of(
							"jailName", jail.getName(),
							"jailDisplayName", jail.getDisplayName()
					)), e -> {

				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
				deleteJail(player, jail);
			});
		}


		if (config.getBackItem().isEnabled()) {
			setItem(config.getBackItem().getSlot(), config.getBackItem().build(player), e -> {

				new JailsInventory(player, null, null).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_BACK);
			});
		}
	}


	// -------------------------------------------------- //


	public void changeJailDisplayName(Player player, EXGJail jail) {

		if (!Main.getInstance().getChatManager().canDoChat(player)) {
			return;
		}

		EXGEntryType entryType = Main.getInstance().getConfiguration().getEntryType("jails", "changeJailDisplayNameEntryType");
		if (entryType == EXGEntryType.CHAT) {
			player.closeInventory();
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ENTER_NEW_DISPLAY_NAME_CHAT));
		}

		EXGEntrySettings entrySettings = new EXGEntrySettings(entryType)
				.setAcceptedTypes(List.of(EXGEntryType.CHAT, EXGEntryType.ANVIL, EXGEntryType.DIALOG))
				.setEntryDisplayName(MessagesUtils.getString(EXGMessage.ENTER_NEW_DISPLAY_NAME))
				.setCharactersListPath("punishment.jails.changeJailDisplayNameCharactersList")
				.setMinLength(Main.getInstance().getConfiguration().getMinNameLength())
				.setMaxLength(Main.getInstance().getConfiguration().getMaxNameLength());

		DataEntryUtils.processStringEntry(player, entrySettings,

				result -> {

					jail.setDisplayName(result.getLeft());
					TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.DISPLAY_NAME_CHANGED,
							Map.of("newDisplayName", result.getLeft())
					));
					new JailEditingInventory(player, jail).open(player);
					SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);

				}, entry -> new JailEditingInventory(player, jail).open(player)
		);
	}


	public void changeJailIcon(Player player, EXGJail jail) {

		if (!Main.getInstance().getChatManager().canDoChat(player)) {
			return;
		}

		EXGEntryType entryType = Main.getInstance().getConfiguration().getEntryType("jails", "changeJailIconEntryType");
		if (entryType == EXGEntryType.CHAT) {
			player.closeInventory();
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ENTER_NEW_ICON_NAME_CHAT));

		} else if (entryType == EXGEntryType.ITEM_IN_HAND) {

			ItemStack itemInHand = player.getInventory().getItem(player.getInventory().getHeldItemSlot());

			if (itemInHand == null || itemInHand.getType() == Material.AIR) {
				TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ITEM_CANT_BE_AIR));
				new JailEditingInventory(player, jail).open(player);
				SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
				return;
			}

			jail.setCustomItemStack(itemInHand);
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ICON_CHANGED, Map.of("newIcon", itemInHand.getType().name())));
			new JailEditingInventory(player, jail).open(player);
			SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);
			return;
		}

		EXGEntrySettings entrySettings = new EXGEntrySettings(entryType)
				.setAcceptedTypes(List.of(EXGEntryType.CHAT, EXGEntryType.ANVIL, EXGEntryType.GUI, EXGEntryType.DIALOG))
				.setEntryDisplayName(MessagesUtils.getString(EXGMessage.ENTER_NEW_ICON_NAME))
				.setMaterialsListPath("punishment.jails.changeJailIconMaterialsList")
				.setMinLength(Main.getInstance().getConfiguration().getMinNameLength())
				.setMaxLength(Main.getInstance().getConfiguration().getMaxNameLength());

		DataEntryUtils.processMaterialEntry(player, entrySettings,

				result -> {

					jail.setCustomItemStack(null);
					jail.setMaterial(result.getLeft().getLeft());
					jail.setData(result.getLeft().getRight());

					TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.ICON_CHANGED, Map.of("newIcon", result.getLeft().getLeft().name())));
					new JailEditingInventory(player, jail).open(player);
					SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);

				}, entry -> new JailEditingInventory(player, jail).open(player)
		);
	}


	public void deleteJail(Player player, EXGJail jail) {

		if (!Main.getInstance().getChatManager().canDoChat(player)) {
			return;
		}

		EXGEntryType entryType = Main.getInstance().getConfiguration().getEntryType("punishment.jails", "deleteJailEntryType");
		if (entryType == EXGEntryType.CHAT) {
			player.closeInventory();
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.CONFIRM_DELETE_JAIL_CHAT, Map.of("jailName", jail.getName())));
		}

		EXGEntrySettings entrySettings = new EXGEntrySettings(entryType)
				.setAcceptedTypes(List.of(EXGEntryType.CHAT, EXGEntryType.ANVIL, EXGEntryType.DIALOG))
				.setEntryDisplayName(MessagesUtils.getString(EXGMessage.CONFIRM_DELETE_JAIL))
				.setEqualsToSomething("confirm");

		DataEntryUtils.processStringEntry(player, entrySettings,

				result -> {

					try {
						Main.getInstance().getEssentials().getJails().removeJail(jail.getName());
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_DELETED, Map.of("jailName", jail.getName())));
						new JailsInventory(player, null, null).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);

					} catch (Exception e) {
						TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.JAIL_DELETE_ERROR));
						new JailEditingInventory(player, jail).open(player);
						SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
					}

				}, entry -> new JailEditingInventory(player, jail).open(player)
		);
	}


	// -------------------------------------------------- //
}
