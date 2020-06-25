package ala.models;

/**
 * LuciferFlyModel class
 * 
 */
public class LuciferFlyModel extends LuciferBasicModel {

	//Attributes:
	private static final double LUCIFER_X_SPEED = 15;
	private static final double LUCIFER_Y_SPEED = -1;
	
	//Constructors:
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * 
	  */
	public LuciferFlyModel(double x, double y) {
		super(x, y, LUCIFER_X_SPEED, LUCIFER_Y_SPEED);
	}

	//Getters and setters:
	public static double getLuciferXSpeed() {
		return LUCIFER_X_SPEED;
	}

	public static double getLuciferYSpeed() {
		return LUCIFER_Y_SPEED;
	}
}
