package ala.views;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

/**
 * LuciferFinalAttackBarView class
 * 
 */
public class LuciferFinalAttackBarView extends StatusBarView {
	//Attributes:
	private final static double FINAL_ATTACK_BAR_WIDTH = 120;
	private final static double FINAL_ATTACK_BAR_HEIGHT = 10;
	private final static Color FINAL_ATTACK_BAR_COLOR = Color.YELLOW;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param x
	  * @param y
	  * 
	  */
	public LuciferFinalAttackBarView(Pane layer, double x, double y) {
		super(layer, x, y, FINAL_ATTACK_BAR_WIDTH, FINAL_ATTACK_BAR_HEIGHT, FINAL_ATTACK_BAR_COLOR);
	}
}
