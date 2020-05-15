package ala.views;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class LuciferStaminaView extends StatusBarView{
	private final static double LUCIFER_STAMINA_WIDTH = 60;
	private final static double LUCIFER_STAMINA_HEIGHT = 10;
	private final static Color LUCIFER_STAMINA_COLOR = Color.BLUE;
	
	public LuciferStaminaView(Pane layer, double x, double y) {
		super(layer, x, y, LUCIFER_STAMINA_WIDTH, LUCIFER_STAMINA_HEIGHT, LUCIFER_STAMINA_COLOR);
	}
}
