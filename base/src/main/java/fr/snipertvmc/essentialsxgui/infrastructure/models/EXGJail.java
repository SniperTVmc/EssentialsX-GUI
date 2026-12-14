package fr.snipertvmc.essentialsxgui.infrastructure.models;

import com.cryptomorin.xseries.XMaterial;
import fr.snipertvmc.essentialsxgui.Main;
import fr.snipertvmc.essentialsxgui.libraries.exglib.Pair;

public class EXGJail extends EXGIcon {


	// -------------------------------------------------- //


	public EXGJail(String name) {
		super(name);

		Pair<XMaterial, Integer> defaultJailIcon = Main.getInstance().getConfiguration().getDefaultJailIcon();
		this.setMaterial(defaultJailIcon.getLeft());
		this.setData(defaultJailIcon.getRight().byteValue());
	}


	// -------------------------------------------------- //
}
