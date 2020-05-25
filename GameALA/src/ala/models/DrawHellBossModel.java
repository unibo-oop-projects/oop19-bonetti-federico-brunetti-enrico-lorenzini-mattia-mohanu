package ala.models;

public class DrawHellBossModel {

	//We choose to create different classes in order to be able to manage every single level settings.
	
    //Attributes:
	//private static final int CHUNK_WIDTH = 60;
	//private static final int CHUNCK_HEIGHT = 120;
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
	public DrawHellBossModel(int lvlNumber, CerberoModel cerberoModel) {
		this.cerberoModel = cerberoModel;
		
		initContentModel(lvlNumber);
	}
	
	private void initContentModel(int lvlNumber) {
		switch (lvlNumber) {
		case 1: readAndGenerateBoss(LevelDataModel.getLevel1());
			
	        
		}
	}
	//Getters:
	public CerberoModel getCerberoModel() {
		return cerberoModel;
	}
	
	//Methods:
	private void readAndGenerateBoss(String[] lvlMap) {
		for(int j = 0; j < lvlMap[0].length(); j++) {
			switch(lvlMap[0].charAt(j)) {
			    case 0: break;
			    case 8: this.cerberoModel = new CerberoModel(CERBERO_SPAWN_X, CERBERO_SPAWN_Y, new FireBallModel(FIREBALL_X, FIREBALL_Y, FIREBALL_R, this.cerberoModel.getFirstHead().getType()), new FireRainModel(FIRERAIN_X, FIRERAIN_Y));
                        break;
			}
		}
	}

	
}
