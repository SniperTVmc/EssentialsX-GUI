package fr.snipertvmc.essentialsxgui.inventories.list;

import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.enums.EXGSound;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.list.ConfigurableListGroupsInventory;
import fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items.ConfigurableItem;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.PaginatedFastInv;
import fr.snipertvmc.essentialsxgui.utilities.InventoriesUtils;
import fr.snipertvmc.essentialsxgui.utilities.other.SoundsUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ListGroupsInventory extends PaginatedFastInv {


	// -------------------------------------------------- //



	private final ConfigurableListGroupsInventory config = (ConfigurableListGroupsInventory) Main.getInstance().getInventory(EXGInventory.LIST_GROUPS);


	// -------------------------------------------------- //


	public ListGroupsInventory(Player player) {
		super(
				Main.getInstance().getInventory(EXGInventory.LIST_GROUPS).getRows() * 9,
				Main.getInstance().getInventory(EXGInventory.LIST_GROUPS).getTitle()
						.build(player, Map.of(
								"onlineCount", String.valueOf(Bukkit.getOnlinePlayers().size())))
		);


		InventoriesUtils.insertBorderItems(player, config, this);
		InventoriesUtils.insertCloseItem(player, config.getCloseItem(), this);
		InventoriesUtils.initializePaginatedInventory(player, config, this, config.getInventoryScheme());


		if (config.getGlobalItem().isEnabled()) {
			addContent(config.getGlobalItem()
					.build(player, Map.of(
							"onlineCount", String.valueOf(Bukkit.getOnlinePlayers().size())
					)), e -> {

				new ListPlayersInventory(player, null).open(player);
				SoundsUtils.playSound(player, EXGSound.GUI_CLICK);
			});
		}

		List<String> onlineGroupsName = Main.getInstance().getHookManager().getEssentialsHook().getOnlineGroupsName().stream()
				.sorted()
				.toList();

		for (String groupName : onlineGroupsName.stream().sorted(Comparator.naturalOrder()).toList()) {
			int groupOnlineCount = (int) Bukkit.getOnlinePlayers().stream()
					.map(p -> (Player) p)
					.filter(p -> Main.getInstance().getHookManager().isVaultSupported() && Main.getInstance().getHookManager().getVaultHook().isPlayerInGroup(p, groupName))
					.filter(p -> Main.getInstance().getHookManager().getEssentialsHook().isPlayerVisible(player, p))
					.count();
			if (groupOnlineCount == 0) continue;

			ConfigurableItem groupItem = config.getGroupItem().get();
			addContent(groupItem
					.build(player, Map.of(
							"groupOnlineCount", String.valueOf(groupOnlineCount),
							"groupName", groupName
					)), e -> {

				new ListPlayersInventory(player, groupName).open(player);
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
