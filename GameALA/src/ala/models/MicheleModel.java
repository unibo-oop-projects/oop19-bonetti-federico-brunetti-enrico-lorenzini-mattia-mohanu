package ala.models;

/**
 * MicheleModel class
 * 
 */
public class MicheleModel extends GameObjectAliveModel {
	
	//Attributes:
	private static final int MICHELE_TYPE = 8;
	private static final double MICHELE_HEIGHT = 256;
	private static final double MICHELE_WIDTH = 256;
	private static final double START_D = 0;
	private static final double MICHELE_ROTATION = 0;
	private static final double MICHELE_MAX_HEALTH = 500;
	private static final double DAMAGE_ON_CONTACT = 0.5;

	private LightBallModel lightBallModel;

	//Constructors:
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * @param lightBallModel
	  * 
	  */
	public MicheleModel(double x, double y, LightBallModel lightBallModel) {
		super(x, y, MICHELE_ROTATION , MICHELE_TYPE, MICHELE_WIDTH, MICHELE_HEIGHT, START_D, START_D, START_D, MICHELE_MAX_HEALTH, DAMAGE_ON_CONTACT);
		this.lightBallModel = lightBallModel;
	}

	//Getters and setters
	public LightBallModel getLightBallModel() {
		return lightBallModel;
	}
}
