package ala.views;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

/**
 * LuciferHealthView class
 * 
 */
public class LuciferHealthView extends StatusBarView{
	//Attributes:
	private final static double LUCIFER_HEALTH_BAR_WIDTH = 100;//This width isn't vincolate to the effective life of the carachter.
	private final static double LUCIFER_HEALTH_BAR_HEIGHT = 10;
	private final static Color LUCIFER_HEALTH_COLOR = Color.GREEN;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param x
	  * @param y
	  * 
	  */
	public LuciferHealthView(Pane layer, double x, double y) {
		super(layer, x, y, LUCIFER_HEALTH_BAR_WIDTH, LUCIFER_HEALTH_BAR_HEIGHT, LUCIFER_HEALTH_COLOR);
	}
}
