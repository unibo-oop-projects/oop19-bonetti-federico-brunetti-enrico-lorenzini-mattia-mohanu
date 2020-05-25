package ala.models;


public class DrawParadiseBossModel {

	//Attributes:
	private static final int CHUNK_WIDTH = 60;//Da usare per generare il boss.
	private static final int CHUNCK_HEIGHT = 120;
		
	//Michele static variables:
	private final static double MICHELE_SPAWN_X = 400;//Non ne ho idea da chiedere a Mirko
	private final static double MICHELE_SPAWN_Y = -450;
		
	private final static double FIREBALL_SPAWN_X = 0;
	private final static double FIREBALL_SPAWN_Y = -200;
	private final static double FIREBALL_ROTATION = 270;
	
	private MicheleModel micheleModel;
	
	//Constructor:
	public DrawParadiseBossModel(int lvlNumber, MicheleModel micheleModel) {
		this.micheleModel = micheleModel;
		
		initContentModel(lvlNumber);
	}
	
	//Getters&Setters:
	public MicheleModel getMicheleModel() {
		return micheleModel;
	}
	
	//Methods:
	private void initContentModel(int lvlNumber) {
		switch (lvlNumber) {
		case 1: readAndGenerateBoss(LevelDataModel.getLevel1());
			
	        
		}
	}
	
	private void readAndGenerateBoss(String[] lvlMap) {
		for(int j = 0; j < lvlMap[0].length(); j++) {
			switch(lvlMap[0].charAt(j)) {
			    case 0: break;
			    case 8: this.micheleModel = new MicheleModel(MICHELE_SPAWN_X, MICHELE_SPAWN_Y, new FireBallModel(FIREBALL_SPAWN_X, FIREBALL_SPAWN_Y, FIREBALL_ROTATION, this.micheleModel.getType()));
                        break;
			}
		}
	}
}
