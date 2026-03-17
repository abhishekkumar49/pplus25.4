package com.csc.fsg.life.pw.client.plaf;

import java.awt.Color;

/* Modifications: T0111 */

public class PWWMATheme extends WMATheme implements
        IPWTheme {

	private static Color _menuBackground = new Color(44, 66, 114);

	private static Color _tabBackground = new Color(206, 214, 229);

	public String getName() {
		return "PW WMA";
	}

	public Color getTitlebarBackground() {
		return Color.BLACK;
	}

	public Color getTitlebarForeground() {
		return Color.WHITE;
	}

	public Color getMenubarBackground() {
		return _menuBackground;
	}

	public Color getMenubarForeground() {
		return Color.WHITE;
	}

	public Color getTabSelectedBackground() {
		return Color.WHITE;
	}

	public Color getTabUnselectedBackground() {
		return _tabBackground;
	}
}
