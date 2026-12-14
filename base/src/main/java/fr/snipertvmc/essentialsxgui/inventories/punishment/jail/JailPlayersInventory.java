package fr.snipertvmc.essentialsxgui.inventories.punishment.jail;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.EXGIcon;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.punishment.jail.ConfigurableJailPlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.PaginatedFastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.entity.Player;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class JailPlayersInventory extends PaginatedFastInv {


	// -------------------------------------------------- //


	private final ConfigurableJailPlayersInventory config = (ConfigurableJailPlayersInventory) Main.getInstance().getInventory(EXGInventory.JAIL_PLAYERS);


	// -------------------------------------------------- //


	public JailPlayersInventory(Player player) {
		super(
				Main.getInstance().getInventory(EXGInventory.JAIL_PLAYERS).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.JAIL_PLAYERS).getTitle()
						.build(player)
		);


		InventoriesUtils.insertBorderItems(player, config, this);
		InventoriesUtils.insertCloseItem(player, config.getCloseItem(), this);
		InventoriesUtils.initializePaginatedInventory(player, config, this, config.getInventoryScheme());


		List<Player> jailedPlayers = Main.getInstance().getEssentials().getJailedPlayers().stream()
				.sorted(Comparator.comparing(Player::getName))
				.toList();

		if (jailedPlayers.isEmpty() && config.getNoPlayersItem().isEnabled()) {
			addContent(config.getNoPlayersItem().build(player));
		}

		for (Player jailedPlayer : jailedPlayers) {

			String jailName = Main.getInstance().getEssentials().getUser(jailedPlayer).getJail();
			String jailDisplayName = Main.getInstance().getEXGServer().getJails().stream()
					.filter(jail -> jail.getName().equals(jailName))
					.findFirst()
					.map(EXGIcon::getDisplayName)
					.orElse(jailName);

			ConfigurableItem playerItem = config.getPlayerItem().get();
			addContent(playerItem
					.build(player, Map.of(
							"targetName", jailedPlayer.getName(),
							"jailName", jailName,
							"jailDisplayName", jailDisplayName
					)), e -> {

				e.getWhoClicked().closeInventory();
				player.performCommand("essentials:unjail " + jailedPlayer.getName());
				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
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
