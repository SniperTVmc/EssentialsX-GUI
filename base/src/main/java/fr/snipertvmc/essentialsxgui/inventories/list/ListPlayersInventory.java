package fr.snipertvmc.essentialsxgui.inventories.list;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGMessage;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.list.ConfigurableListPlayersInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.PaginatedFastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.MessagesUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ListPlayersInventory extends PaginatedFastInv {


	// -------------------------------------------------- //


	private final ConfigurableListPlayersInventory config = (ConfigurableListPlayersInventory) Main.getInstance().getInventory(EXGInventory.LIST_PLAYERS);


	// -------------------------------------------------- //


	public ListPlayersInventory(Player player, String groupName) {
		this(player, groupName, resolvePlayers(player, groupName));
	}


	private ListPlayersInventory(Player player, String groupName, List<Player> groupOnlinePlayers) {
		super(
				Main.getInstance().getInventory(EXGInventory.LIST_PLAYERS).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.LIST_PLAYERS).getTitle()
						.build(player, Map.of(
								"groupOnlineCount", String.valueOf(groupOnlinePlayers.size()),
								"groupName", groupName == null
										? MessagesUtils.getString(EXGMessage.ALL_PLAYERS)
										: groupName))
		);


		InventoriesUtils.insertBorderItems(player, config, this);
		InventoriesUtils.initializePaginatedInventory(player, config, this, config.getInventoryScheme());


		for (Player groupOnlinePlayer : groupOnlinePlayers) {
			ConfigurableItem playerItem = config.getPlayerItem().get();
			addContent(playerItem
					.build(player, Map.of(
							"playerName", groupOnlinePlayer.getName()
					))
			);
		}

		if (config.getBackItem().isEnabled()) {
			setItem(config.getBackItem().getSlot(), config.getBackItem().build(player), e -> {

				new ListGroupsInventory(player).open(player);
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


	private static List<Player> resolvePlayers(Player viewer, String groupName) {
		var vaultHook = Main.getInstance().getHookManager().getVaultHook();
		var essentialsHook = Main.getInstance().getHookManager().getEssentialsHook();

		return Bukkit.getOnlinePlayers().stream()
				.map(p -> (Player) p)
				.filter(p -> groupName == null || (Main.getInstance().getHookManager().isVaultSupported() && vaultHook.isPlayerInGroup(p, groupName)))
				.filter(p -> essentialsHook.isPlayerVisible(viewer, p))
				.sorted(Comparator.comparing(Player::getName))
				.toList();
	}


	// -------------------------------------------------- //
}
