package fr.snipertvmc.essentialsxgui.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGJail;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail.ConfigurableJailConfirmationInventory;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.FastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.data.TimeUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.entity.Player;

import java.util.Map;

public class JailConfirmationInventory extends FastInv {


	// -------------------------------------------------- //


	private final ConfigurableJailConfirmationInventory config = (ConfigurableJailConfirmationInventory) Main.getInstance().getInventory(EXGInventory.JAIL_CONFIRMATION);


	// -------------------------------------------------- //


	public JailConfirmationInventory(Player player, Player target, EXGJail jail, long durationSeconds) {
		super(
				Main.getInstance().getInventory(EXGInventory.JAIL_CONFIRMATION).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.JAIL_CONFIRMATION).getTitle()
						.build(player, Map.of(
								"targetName", target.getName()))
		);


		InventoriesUtils.insertBorderItems(player, config, this);


		if (config.getConfirmItem().isEnabled()) {
			setItem(config.getConfirmItem().getSlot(), config.getConfirmItem().build(player, Map.of(
					"targetName", target.getName(),
					"jailName", jail.getName(),
					"jailDisplayName", jail.getDisplayName(),
					"jailDuration", durationSeconds > 0 ? TimeUtils.formatDuration(durationSeconds) : MessagesUtils.getString(EXGMessage.PERMANENT)
			)), e -> {

				if (durationSeconds > 0) {
					player.performCommand("essentials:jail " + target.getName() + " " + jail.getName()  + " " + durationSeconds);
				} else {
					player.performCommand("essentials:jail " + target.getName() + " " + jail.getName());
				}

				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
				player.closeInventory();
			});
		}

		if (config.getCancelItem().isEnabled()) {
			setItem(config.getCancelItem().getSlot(), config.getCancelItem().build(player), e -> {

				new JailDurationsInventory(player, target, jail).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_BACK);
			});
		}
	}


	// -------------------------------------------------- //
}