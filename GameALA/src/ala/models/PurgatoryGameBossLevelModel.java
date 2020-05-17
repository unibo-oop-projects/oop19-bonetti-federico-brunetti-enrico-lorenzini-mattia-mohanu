package ala.models;

public class PurgatoryGameBossLevelModel extends GameLevelModel{
	//Attributes:
	
	//Inferno Boss static variables:
	private final static double CAINO_SPAWN_X = 1200;
	private final static double CAINO_SPAWN_Y = 250;

	//Constructor:
	public PurgatoryGameBossLevelModel() {
		super();
	}

	//Getters&Setters:
	public static double getCainoSpawnX() {
		return CAINO_SPAWN_X;
	}

	public static double getCainoSpawnY() {
		return CAINO_SPAWN_Y;
	}
	

}
