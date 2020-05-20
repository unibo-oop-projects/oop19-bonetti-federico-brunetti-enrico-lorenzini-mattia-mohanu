package ala.models;

public class BossParadiseLevelGeneratorModel extends NormalParadiseLevelGeneratorModel { //fare view e controllers dei vari gamebosslevel
	//Attributes:
	
	//Inferno Boss static variables:
	private final static double MICHELE_SPAWN_X = 1200;
	private final static double MICHELE_SPAWN_Y = 250;
	
	//Constructor:
	public BossParadiseLevelGeneratorModel() {
		super();
	}

	

	//Getters&Setters:
	public static double getMicheleSpawnX() {
		return MICHELE_SPAWN_X;
	}

	public static double getMicheleSpawnY() {
		return MICHELE_SPAWN_Y;
	}
	
}
