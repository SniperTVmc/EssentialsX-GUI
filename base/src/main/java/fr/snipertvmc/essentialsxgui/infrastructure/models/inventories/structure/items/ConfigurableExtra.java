package fr.snipertvmc.essentialsxgui.infrastructure.models.inventories.structure.items;

import com.earth2me.essentials.utils.VersionUtil;
import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.libraries.fastinv.ItemBuilder;
import net.skinsrestorer.api.PropertyUtils;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.*;

public class ConfigurableExtra {


	// -------------------------------------------------- //


	private String skullOwner;
	private Integer customModelData;

	private Map<String, ClickType> clickActions = new HashMap<>();

	private Integer updateItemInterval = 0;
	private Double amountValue;


	// -------------------------------------------------- //


	public ConfigurableExtra() {}


	public ConfigurableExtra(ConfigurationSection configurationSection) {
		this(configurationSection, 0);
	}


	public ConfigurableExtra(ConfigurationSection configurationSection, int index) {

		if (configurationSection == null) return;

		this.skullOwner = configurationSection.getString("skullOwner", null);
		boolean hasCustomModelDatas = configurationSection.get("customModelData") instanceof List;
		this.customModelData = hasCustomModelDatas ? configurationSection.getIntegerList("customModelData").get(index) : configurationSection.getInt("customModelData", 0);

		if (configurationSection.isSet("clickActions")) {
			configurationSection.getConfigurationSection("clickActions").getKeys(false).forEach(key -> {
				String clickTypeString = configurationSection.getString("clickActions." + key);
				ClickType clickType = ClickType.valueOf(clickTypeString);
				clickActions.put(key, clickType);
			});
		}

		this.updateItemInterval = configurationSection.getInt("updateItemInterval", 0);
		boolean hasAmountValues = configurationSection.get("amountValue") instanceof List;
		this.amountValue = hasAmountValues ? configurationSection.getDoubleList("amountValue").get(index) : configurationSection.getDouble("amountValue", 0.0);
	}


	public ConfigurableExtra(ConfigurableExtra extra) {
		this.skullOwner = extra.getSkullOwner();
		this.customModelData = extra.getCustomModelData();

		this.clickActions = new HashMap<>(extra.getClickActions());

		this.updateItemInterval = extra.getUpdateItemInterval();
		this.amountValue = extra.getAmountValue();
	}


	// -------------------------------------------------- //


	public boolean hasSkullOwner() {
		return skullOwner != null && !skullOwner.isEmpty();
	}
	public String getSkullOwner() {
		return skullOwner;
	}
	public boolean hasCustomModelData() {
		return customModelData != null;
	}
	public Integer getCustomModelData() {
		return customModelData;
	}

	public boolean hasClickActions() {
		return !clickActions.isEmpty();
	}
	public Map<String, ClickType> getClickActions() {
		return clickActions;
	}

	public boolean hasUpdateItemInterval() {
		return updateItemInterval > 0;
	}
	public Integer getUpdateItemInterval() {
		return updateItemInterval;
	}
	public boolean hasAmountValue() {
		return amountValue != null;
	}
	public Double getAmountValue() {
		return amountValue;
	}


	// -------------------------------------------------- //


	public ConfigurableExtra setSkullOwner(String skullOwner) {
		this.skullOwner = skullOwner;
		return this;
	}


	// -------------------------------------------------- //


	public void applyExtra(ItemBuilder itemBuilder) {
		applySkullOwner(itemBuilder);
		applyCustomModelData(itemBuilder);
	}


	// -------------------------------------------------- //


	private void applySkullOwner(ItemBuilder itemBuilder) {
		if (skullOwner == null || skullOwner.isEmpty()) return;

		itemBuilder.meta(SkullMeta.class, skullMeta -> {
			if (Main.getInstance().getHookManager().getSkinsRestorerHook().isSupported() && Main.getInstance().getConfiguration().useSkinsRestorerForPlayerHeads()) {
				Optional<SkinProperty> skinProperty = Main.getInstance().getHookManager().getSkinsRestorerHook().getSkinProperty(skullOwner);
				if (skinProperty.isPresent()) {
					applySkinProperty(skullMeta, skullOwner, skinProperty.get());
					return;
				}
			}
			skullMeta.setOwner(skullOwner);
		});
	}


	private void applySkinProperty(SkullMeta skullMeta, String ownerName, SkinProperty property) {
		String textureUrl = PropertyUtils.getSkinTextureUrl(property);
		if (textureUrl != null && !textureUrl.isEmpty()) {
			try {
				org.bukkit.profile.PlayerProfile profile = Bukkit.createPlayerProfile(UUID.randomUUID(), ownerName);
				org.bukkit.profile.PlayerTextures textures = profile.getTextures();
				textures.setSkin(new java.net.URL(textureUrl));
				profile.setTextures(textures);
				skullMeta.setOwnerProfile(profile);
				return;
			} catch (java.net.MalformedURLException ignored) {
			}
		}

		skullMeta.setOwner(ownerName);
	}


	private void applyCustomModelData(ItemBuilder itemBuilder) {
		if (VersionUtil.getServerBukkitVersion().isLowerThanOrEqualTo(VersionUtil.v1_14_R01)) return;
		if (customModelData != null) {
			itemBuilder.meta(meta -> meta.setCustomModelData(customModelData));
		}
	}


	// -------------------------------------------------- //


	public boolean isCorrectClick(ClickType clickType, String actionName) {
		if (!clickActions.containsKey(actionName)) {
			return false;
		}
		return clickType.name().equals(clickActions.get(actionName).name());
	}


	// -------------------------------------------------- //


	public void applyVariables(Map<String, String> variables) {
		variables.forEach((key, value) -> {
			if (skullOwner != null) {
				skullOwner = skullOwner.replace("{" + key + "}", value);
			}
		});
	}


	// -------------------------------------------------- //


	@Override
	public String toString() {
		return "ConfigurableExtra{" +
				"skullOwner='" + skullOwner + '\'' +
				", customModelData=" + customModelData +
				", clickActions=" + clickActions +
				", updateItemInterval=" + updateItemInterval +
				", amountValue=" + amountValue +
				'}';
	}


	// -------------------------------------------------- //
}
