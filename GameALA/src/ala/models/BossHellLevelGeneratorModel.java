package ala.models;

/**
 * BossHellLevelGeneratorModel class
 * 
 */
public class BossHellLevelGeneratorModel extends NormalHellLevelGeneratorModel{
	//Attributes:
	//Inferno Boss static variables:
	private final static double CERBERO_SPAWN_X = 1200;//Da chiederee a Mirko come usare i chunk per posizionare il boss.
	private final static double CERBERO_SPAWN_Y = 250;
			
	private final static double FIREBALL_X = -400;
	private final static double FIREBALL_Y = 400;
	private final static double FIREBALL_R = 0;
			
	private final static double FIRERAIN_X = 0;
	private final static double FIRERAIN_Y = -400;
			
	private CerberoModel cerberoModel;
	
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param lvlNumber
	 * 
	 */
	public BossHellLevelGeneratorModel(int lvlNumber) {
		super(lvlNumber);
		
	    this.cerberoModel = new CerberoModel(CERBERO_SPAWN_X, CERBERO_SPAWN_Y, new FireBallModel(FIREBALL_X, FIREBALL_Y, FIREBALL_R, 8), new FireRainModel(FIRERAIN_X, FIRERAIN_Y));
	}

	//Getters&Setters:
	public CerberoModel getCerberoModel() {
		return cerberoModel;
	}

	public void setCerberoModel(CerberoModel cerberoModel) {
		this.cerberoModel = cerberoModel;
	}

	public static double getCerberoSpawnX() {
		return CERBERO_SPAWN_X;
	}

	public static double getCerberoSpawnY() {
		return CERBERO_SPAWN_Y;
	}

}
