package fr.snipertvmc.essentialsxgui.inventories.economy;

import com.earth2me.essentials.utils.NumberUtil;
import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.economy.ConfigurablePayPlayersInventory;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.PaginatedFastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class PayPlayersInventory extends PaginatedFastInv {


	// -------------------------------------------------- //


	private final ConfigurablePayPlayersInventory config = (ConfigurablePayPlayersInventory) Main.getInstance().getInventory(EXGInventory.PAY_PLAYERS);


	// -------------------------------------------------- //


	public PayPlayersInventory(Player player) {
		super(
				Main.getInstance().getInventory(EXGInventory.PAY_PLAYERS).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.PAY_PLAYERS).getTitle()
						.build(player)
		);


		InventoriesUtils.insertBorderItems(player, config, this);
		InventoriesUtils.insertCloseItem(player, config.getCloseItem(), this);
		InventoriesUtils.initializePaginatedInventory(player, config, this, config.getInventoryScheme());


		List<Player> onlinePlayers = Bukkit.getOnlinePlayers().stream()
				.map(p -> (Player) p)
				.filter(p -> !p.getName().equals(player.getName()))
				.sorted(Comparator.comparing(Player::getName))
				.toList();

		if (onlinePlayers.isEmpty() && config.getNoPlayersItem().isEnabled()) {
			addContent(config.getNoPlayersItem().build(player));
		}

		if (!onlinePlayers.isEmpty() && player.hasPermission("essentials.pay.multiple") && config.getAllPlayersItems().isEnabled()) {
			addContent(config.getAllPlayersItems()
					.build(player), e -> {

				new PayAmountInventory(player, null).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
			});
		}

		for (Player onlinePlayer : onlinePlayers) {

			BigDecimal playerBalanceValue = Main.getInstance().getEssentials().getUser(onlinePlayer).getMoney();
			String playerBalance = NumberUtil.displayCurrency(playerBalanceValue, Main.getInstance().getEssentials());

			addContent(config.getPlayerItem()
					.build(player, Map.of(
							"targetName", onlinePlayer.getName(),
							"playerBalance", playerBalance)
					), e -> {

				new PayAmountInventory(player, onlinePlayer).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
			});
		}

		if (player.hasPermission("essentials.paytoggle") && config.getTogglePaymentsItem().isEnabled()) {
			setItem(config.getTogglePaymentsItem().getSlot(), config.getTogglePaymentsItem()
					.build(player, Map.of(
							"paymentsStatus", Main.getInstance().getEssentials().getUser(player).isAcceptingPay()
									? MessagesUtils.getString(EXGMessage.YES)
									: MessagesUtils.getString(EXGMessage.NO))
					), e -> {

				player.performCommand("essentials:paytoggle");
				new PayPlayersInventory(player).open(player);
				SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);
			});
		}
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
