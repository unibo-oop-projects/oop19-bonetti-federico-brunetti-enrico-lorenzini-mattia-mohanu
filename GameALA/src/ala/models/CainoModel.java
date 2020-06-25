package ala.models;

/**
 * CainoModel class
 * 
 */
public class CainoModel extends GameObjectAliveModel {
	//Attributes:
	private static final int CAINO_TYPE = 8;
	private static final double CAINO_HEIGHT = 172;
	private static final double CAINO_WIDTH = 86;
	private static final double CAINO_D = 0;
	private static final double CAINO_ROTATION = 0;
	private static final double CAINO_MAX_HEALTH = 300;
	private static final double CAINO_ON_CONTACT = 1;
	
	private MoonModel moonModel;
	private AsteroidModel asteroidModel;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * @param moonModel
	 * @param asteroidModel
	 * 
	 */
	public CainoModel(double x, double y, MoonModel moonModel, AsteroidModel asteroidModel) {
		super(x, y, CAINO_ROTATION , CAINO_TYPE, CAINO_WIDTH, CAINO_HEIGHT, CAINO_D, CAINO_D, CAINO_D, CAINO_MAX_HEALTH, CAINO_ON_CONTACT);
		this.moonModel = moonModel;
		this.asteroidModel = asteroidModel;
	}
	
	//Getters and setters:
	public MoonModel getMoonModel() {
		return moonModel;
	}
	
	public AsteroidModel getAsteroidModel() {
		return asteroidModel;
	}
}
