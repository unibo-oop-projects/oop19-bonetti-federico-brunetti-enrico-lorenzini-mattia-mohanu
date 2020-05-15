package ala.models;

public class GameBossLevelModel extends GameLevelModel{
	//Attributes:
	private final static double CERBERO_X = 1200;
	private final static double CERBERO_Y = 250;
	
	private final static double FIREBALL_X = -400;
	private final static double FIREBALL_Y = 400;
	private final static double FIREBALL_R = 0;
	
	private final static double FIRERAIN_X = 0;
	private final static double FIRERAIN_Y = -400;
	
	private CerberoModel cerberoModel;
	
	
	//Constructor:
	public GameBossLevelModel() {
		super();
		this.cerberoModel = new CerberoModel(CERBERO_X, CERBERO_Y, new FireBallModel(FIREBALL_X, FIREBALL_Y, FIREBALL_R), new FireRainModel(FIRERAIN_X, FIRERAIN_Y));
	}

	//Getters&Setters:
	public CerberoModel getCerberoModel() {
		return cerberoModel;
	}

	public void setCerberoModel(CerberoModel cerberoModel) {
		this.cerberoModel = cerberoModel;
	}

	public static double getCerberoX() {
		return CERBERO_X;
	}

	public static double getCerberoY() {
		return CERBERO_Y;
	}
	
}
