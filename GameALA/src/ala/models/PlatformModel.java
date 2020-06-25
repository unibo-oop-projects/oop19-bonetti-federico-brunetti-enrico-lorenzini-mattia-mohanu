package ala.models;

/**
 * PlatformModel class
 * 
 */
public class PlatformModel extends GameObjectModel {
	
	//Attributes:
	private static final double PLATFORM_HEIGHT = 100;
	private static final double PLATFORM_WIDTH = 540;
	private static final int PLATFORM_DAMAGE_ON_CONTACT = 0;
	private static final double PLATFORM_R = 0;
	private static final int PLATFORM_TYPE = 1;

	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * 
	  */
	public PlatformModel(double x, double y) {
		super(x, y, PLATFORM_R, PLATFORM_TYPE, PLATFORM_WIDTH, PLATFORM_HEIGHT, PLATFORM_DAMAGE_ON_CONTACT);
	}
	

}
