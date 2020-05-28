package ala.models;

public class BossParadiseLevelGeneratorModel extends NormalParadiseLevelGeneratorModel { //fare view e controllers dei vari gamebosslevel
	//Attributes:
	//Inferno Boss static variables:
	private final static double MICHELE_SPAWN_X = 400;
	private final static double MICHELE_SPAWN_Y = -450;
	
	private final static double FIREBALL_SPAWN_X = 0;
	private final static double FIREBALL_SPAWN_Y = -200;
	private final static double FIREBALL_ROTATION = 270;
	
	private MicheleModel micheleModel;
	
	//Constructor:
	public BossParadiseLevelGeneratorModel(int lvlNumber) {
		super(lvlNumber);
		
		this.micheleModel = new MicheleModel(MICHELE_SPAWN_X, MICHELE_SPAWN_Y, new FireBallModel(FIREBALL_SPAWN_X, FIREBALL_SPAWN_Y, FIREBALL_ROTATION, this.micheleModel.getType()));
	}

	//Getters&Setters:
	public static double getMicheleSpawnX() {
		return MICHELE_SPAWN_X;
	}

	public static double getMicheleSpawnY() {
		return MICHELE_SPAWN_Y;
	}

	public MicheleModel getMicheleModel() {
		return micheleModel;
	}
}
