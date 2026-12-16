package fr.snipertvmc.essentialsxgui.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGJail;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail.ConfigurableJailPlayerJailInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.PaginatedFastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class JailPlayerJailInventory extends PaginatedFastInv {


	// -------------------------------------------------- //


	private final ConfigurableJailPlayerJailInventory config = (ConfigurableJailPlayerJailInventory) Main.getInstance().getInventory(EXGInventory.JAIL_PLAYER_JAIL);


	// -------------------------------------------------- //


	public JailPlayerJailInventory(Player player, EXGJail jail) {
		super(
				Main.getInstance().getInventory(EXGInventory.JAIL_PLAYER_JAIL).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.JAIL_PLAYER_JAIL).getTitle()
						.build(player, Map.of(
								"jailName", jail.getName(),
								"jailDisplayName", jail.getDisplayName()))
		);


		InventoriesUtils.insertBorderItems(player, config, this);
		InventoriesUtils.initializePaginatedInventory(player, config, this, config.getInventoryScheme());


		Main.getInstance().getServerDataManager().updateServerJails();

		List<Player> onlinePlayers = Bukkit.getOnlinePlayers().stream()
				.map(p -> (Player) p)
				.filter(p -> Main.getInstance().getEssentials().getUser(p).getJail() == null)
				.filter(p -> !p.hasPermission("essentials.exempt") && !p.hasPermission("essentials.jail.exempt"))
				.filter(p -> !Objects.equals(p.getName(), player.getName()))
				.sorted(Comparator.comparing(Player::getName))
				.toList();

		if (onlinePlayers.isEmpty() && config.getNoPlayersItem().isEnabled()) {
			addContent(config.getNoPlayersItem().build(player));
		}

		for (Player target : onlinePlayers) {

			ConfigurableItem playerItem = config.getPlayerItem().get();
			addContent(playerItem
					.build(player, Map.of(
							"targetName", target.getName(),
							"jailName", jail.getName(),
							"jailDisplayName", jail.getDisplayName()
					)), e -> {

				new JailDurationsInventory(player, target, jail).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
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


	@Override
	protected void onPageChange(int page) {
		Player player = this.getInventory().getViewers().isEmpty() ? null : (Player) this.getInventory().getViewers().getFirst();
		InventoriesUtils.updateCurrentPageItem(player, config, this);
		SoundsUtils.playSound(player, EXGSound.GUI_PAGE_CHANGE);
	}


	// -------------------------------------------------- //
}
