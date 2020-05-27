package ala.models;

public class BossPurgatoryLevelGeneratorModel extends NormalPurgatoryLevelGeneratorModel {
	//Attributes:
	//Inferno Boss static variables:
	private final static double CAINO_SPAWN_X = 640;
	private final static double CAINO_SPAWN_Y = -200;
	
	private final static double MOON_SPAWN_X = 0;
	private final static double MOON_SPAWN_Y = -100;
	
	private final static double FIREBALL_SPAWN_X = 0;
	private final static double FIREBALL_SPAWN_Y = -200;
	private final static double FIREBALL_ROTATION = 270;
	
	private CainoModel cainoModel;
	
	//Constructor:
	public BossPurgatoryLevelGeneratorModel(int lvlNumber) {
		super(lvlNumber);
		this.cainoModel = new CainoModel(CAINO_SPAWN_X, CAINO_SPAWN_Y, new MoonModel(MOON_SPAWN_X, MOON_SPAWN_Y), new FireBallModel(FIREBALL_SPAWN_X, FIREBALL_SPAWN_Y, FIREBALL_ROTATION, this.cainoModel.getType()));
	}

	//Getters&Setters:
	public static double getCainoSpawnX() {
		return CAINO_SPAWN_X;
	}

	public static double getCainoSpawnY() {
		return CAINO_SPAWN_Y;
	}

	public CainoModel getCainoModel() {
		return cainoModel;
	}

}
