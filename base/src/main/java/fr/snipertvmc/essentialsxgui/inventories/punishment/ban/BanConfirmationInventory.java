package fr.snipertvmc.essentialsxgui.inventories.punishment.ban;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.ban.ConfigurableBanConfirmationInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.punishment.EXGPunishment;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.FastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.data.TimeUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.Map;

public class BanConfirmationInventory extends FastInv {


	// -------------------------------------------------- //


	private final ConfigurableBanConfirmationInventory config = (ConfigurableBanConfirmationInventory) Main.getInstance().getInventory(EXGInventory.BAN_CONFIRMATION);


	// -------------------------------------------------- //


	public BanConfirmationInventory(Player player, OfflinePlayer target, EXGPunishment banReason, long durationSeconds, boolean isBanIP) {
		super(
				Main.getInstance().getInventory(EXGInventory.BAN_CONFIRMATION).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.BAN_CONFIRMATION).getTitle()
						.build(player, Map.of(
								"targetName", target.getName()))
		);


		InventoriesUtils.insertBorderItems(player, config, this);


		if (isBanIP) {
			String targetIP = target.getPlayer().getAddress().getAddress().getHostAddress();
			if (config.getConfirmIPItem().isEnabled()) {
				setItem(config.getConfirmIPItem().getSlot(), config.getConfirmIPItem().build(player, Map.of(
						"targetIP", targetIP,
						"reasonName", banReason.getReason(),
						"reasonDescription", banReason.getDescription(),
						"banDuration", durationSeconds > 0 ? TimeUtils.formatDuration(durationSeconds) : MessagesUtils.getString(EXGMessage.PERMANENT)
				)), e -> {

					if (durationSeconds > 0) {
						player.performCommand("essentials:tempbanip " + targetIP + " " + banReason.getReason() + " " + durationSeconds);
					} else {
						player.performCommand("essentials:banip " + targetIP + " " + banReason.getReason());
					}

					SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
					player.closeInventory();
				});
			}

		} else {
			if (config.getConfirmPlayerItem().isEnabled()) {
				setItem(config.getConfirmPlayerItem().getSlot(), config.getConfirmPlayerItem().build(player, Map.of(
						"targetName", target.getName(),
						"reasonName", banReason.getReason(),
						"reasonDescription", banReason.getDescription(),
						"banDuration", durationSeconds > 0 ? TimeUtils.formatDuration(durationSeconds) : MessagesUtils.getString(EXGMessage.PERMANENT)
				)), e -> {

					if (durationSeconds > 0) {
						player.performCommand("essentials:tempban " + target.getName() + " " + durationSeconds  + " " + banReason.getReason());
					} else {
						player.performCommand("essentials:ban " + target.getName() + " " + banReason.getReason());
					}

					SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
					player.closeInventory();
				});
			}
		}

		if (config.getCancelItem().isEnabled()) {
			setItem(config.getCancelItem().getSlot(), config.getCancelItem().build(player), e -> {

				new BanDurationsInventory(player, target, banReason, isBanIP).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_BACK);
			});
		}
	}


	// -------------------------------------------------- //
}