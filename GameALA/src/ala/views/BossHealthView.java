package ala.views;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

/**
 * BossHealthView class
 * 
 */
public class BossHealthView extends StatusBarView {
	private final static double BOSS_HEALTH_WIDTH = 1000;
	private final static double BOSS_HEALTH_HEIGHT = 20;
	private final static Color BOSS_HEALTH_COLOR = Color.RED;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param x
	  * @param y
	  * 
	  */
	public BossHealthView(Pane layer, double x, double y) {
		super(layer, x, y, BOSS_HEALTH_WIDTH, BOSS_HEALTH_HEIGHT, BOSS_HEALTH_COLOR);
	}
}
