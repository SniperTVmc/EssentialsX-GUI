package fr.snipertvmc.essentialsxgui.inventories.economy;

import com.earth2me.essentials.User;
import com.earth2me.essentials.utils.NumberUtil;
import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.economy.ConfigurablePayAmountInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.FastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.TextUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class PayAmountInventory extends FastInv {


	// -------------------------------------------------- //


	private final ConfigurablePayAmountInventory config = (ConfigurablePayAmountInventory) Main.getInstance().getInventory(EXGInventory.PAY_AMOUNT);

	private double totalAmountValue = 0;
	private double playerBalanceValue = 0;


	// -------------------------------------------------- //


	public PayAmountInventory(Player player, OfflinePlayer target) {
		super(
				Main.getInstance().getInventory(EXGInventory.PAY_AMOUNT).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.PAY_AMOUNT).getTitle()
						.build(player, Map.of(
								"targetName", target == null ? MessagesUtils.getString(EXGMessage.ALL_PLAYERS) : target.getName()))
		);


		InventoriesUtils.insertBorderItems(player, config, this);


		this.playerBalanceValue = Main.getInstance().getEssentials().getUser(player).getMoney().doubleValue();


		if (config.getCancelActionItem().isEnabled()) {
			setItem(config.getCancelActionItem().getSlot(), config.getCancelActionItem()
					.build(player), e -> {

				new PayPlayersInventory(player).open(player);
				SoundsUtils.playSound(player, EXGSound.ACTION_CANCELED);
			});
		}


		addAmountItems(player, target);
		addConfirmItem(player, target);
	}


	// -------------------------------------------------- //


	private void addAmountItems(Player player, OfflinePlayer target) {

		String playerBalance = NumberUtil.displayCurrency(BigDecimal.valueOf(this.playerBalanceValue), Main.getInstance().getEssentials());
		String playerNewBalance = NumberUtil.displayCurrency(BigDecimal.valueOf(this.playerBalanceValue - this.totalAmountValue), Main.getInstance().getEssentials());
		String totalAmount = NumberUtil.displayCurrency(BigDecimal.valueOf(this.totalAmountValue), Main.getInstance().getEssentials());

		// true -> AddItem, false -> RemoveItem
		Map<ConfigurableItem, Boolean> amountItems = new HashMap<>();

		if (config.getAddItems().stream().anyMatch(ConfigurableItem::isEnabled)) {
			config.getAddItems().forEach(addItem -> amountItems.put(addItem, true));
		}
		if (config.getRemoveItems().stream().anyMatch(ConfigurableItem::isEnabled)) {
			config.getRemoveItems().forEach(removeItem -> amountItems.put(removeItem, false));
		}

		for (ConfigurableItem amountItem : amountItems.keySet()) {
			ConfigurableItem amountItemCopy = amountItem.get();

			double amountValue = amountItemCopy.getExtra().getAmountValue();
			String amount = NumberUtil.displayCurrency(BigDecimal.valueOf(amountValue), Main.getInstance().getEssentials());

			setItem(amountItemCopy.getSlot(), amountItemCopy
					.build(player, Map.of(
							"playerBalance", playerBalance,
							"amount", amount,
							"totalAmount", totalAmount)
					), e -> {


				// Calculate total amount
				if (amountItems.get(amountItem)) this.totalAmountValue += amountValue;
				else this.totalAmountValue -= amountValue;


				// Check if total amount can be updated (not negative and not exceeding max balance)
				if (canUpdateTotalAmount(player, target)) SoundsUtils.playSound(player, EXGSound.GUI_CLICK);


				// Update items to display new total amount and new target balance if action is confirmed
				addAmountItems(player, target);
				addConfirmItem(player, target);
			});
		}
	}


	private void addConfirmItem(Player player, OfflinePlayer target) {

		if (config.getConfirmActionItem().isEnabled()) {

			String playerBalance = NumberUtil.displayCurrency(BigDecimal.valueOf(this.playerBalanceValue), Main.getInstance().getEssentials());
			String playerNewBalance = NumberUtil.displayCurrency(BigDecimal.valueOf(this.playerBalanceValue - this.totalAmountValue), Main.getInstance().getEssentials());
			String totalAmount = NumberUtil.displayCurrency(BigDecimal.valueOf(this.totalAmountValue), Main.getInstance().getEssentials());

			String amount = NumberUtil.displayCurrency(BigDecimal.valueOf(this.totalAmountValue), Main.getInstance().getEssentials());

			setItem(config.getConfirmActionItem().getSlot(), config.getConfirmActionItem()
					.build(player, Map.of(
							"playerBalance", playerBalance,
							"amount", amount,
							"totalAmount", totalAmount)
					), e -> {

				executeAction(player, target);

				player.closeInventory();
				SoundsUtils.playSound(player, EXGSound.ACTION_SUCCESS);
			});
		}
	}


	private boolean canUpdateTotalAmount(Player player, OfflinePlayer target) {

		// Negative amount
		if (this.totalAmountValue < 0) {
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.AMOUNT_MUST_BE_POSITIVE));
			SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
			this.totalAmountValue = 0;
			return false;
		}

		// Total amount exceeds player's balance
		if (this.totalAmountValue > this.playerBalanceValue && !player.hasPermission("essentials.eco.loan")) {
			TextUtils.sendMessageToCommandSender(player, MessagesUtils.getString(EXGMessage.NOT_ENOUGH_MONEY));
			this.totalAmountValue = Math.max(0, this.playerBalanceValue);
			SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
			return false;
		}

		// Total amount exceeds target's max balance
		if (target != null) {
			User targetUser = Main.getInstance().getEssentials().getUser(target.getUniqueId());
			BigDecimal maxMoney = Main.getInstance().getEssentials().getSettings().getMaxMoney();

			if (targetUser != null && maxMoney != null) {
				double targetCurrentBalance = targetUser.getMoney().doubleValue();
				double maxAllowedBalance = maxMoney.doubleValue();

				if (targetCurrentBalance + this.totalAmountValue > maxAllowedBalance) {
					this.totalAmountValue = Math.max(0, maxAllowedBalance - targetCurrentBalance);
					SoundsUtils.playSound(player, EXGSound.ACTION_FAILURE);
					return false;
				}
			}
		}

		return true;
	}


	private void executeAction(Player player, OfflinePlayer target) {
		if (Main.getInstance().getEssentials().getUser(player).isPromptingPayConfirm()) {
			Main.getInstance().getEssentials().getUser(player).setPromptingPayConfirm(false);
		}
		String command;
		if (target == null) {
			if (player.hasPermission("essentials.pay.offline")) {
				command = "essentials:pay ** " + this.totalAmountValue;
			} else {
				command = "essentials:pay * " + this.totalAmountValue;
			}
		} else {
			command = "essentials:pay " + target.getName() + " " + this.totalAmountValue;
		}
		player.performCommand(command);
	}


	// -------------------------------------------------- //
}