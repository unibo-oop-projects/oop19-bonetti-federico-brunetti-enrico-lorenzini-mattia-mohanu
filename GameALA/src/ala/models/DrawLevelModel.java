package ala.models;

import java.util.List;

public class DrawLevelModel  {
	
	private List<GameObjectModel> staticObjectsInSceneModels;
	private List<StandardEnemyModel> aliveCharactersInSceneModels;
	
	private int lvlNumber;
	private String lvlType;
	
	
	public DrawLevelModel(int lvlNumber, String lvlType, List<GameObjectModel> staticObjectsInSceneModels,List<StandardEnemyModel> aliveCharactersInSceneModels) {
		
		this.staticObjectsInSceneModels = staticObjectsInSceneModels;
		this.aliveCharactersInSceneModels = aliveCharactersInSceneModels;
		this.lvlNumber = lvlNumber;
		this.lvlType = lvlType;
		
		this.initContentModel();
		
	}
	
	private void initContentModel() {
		switch (this.lvlNumber) {
		case 1:
			//this cycle generate the level from top to bottom
	        for (int i = 0; i < LevelDataModel.getLevel1().length; i++) {
	            String line = LevelDataModel.getLevel1()[i];
	            for (int j = 0; j < line.length(); j++) {
	                switch (line.charAt(j)) {
	                    case '0':	//let empty chunk
	                        break;
	                    case '1':	//spawn platform chunk
	                    	staticObjectsInSceneModels.add(new PlatformModel(j*60,i*60));
	                        break;
	                    case '2':	//spawn shooting enemy chunk
	                    	aliveCharactersInSceneModels.add(new ParadiseShootingEnemyModel(j*60,i*60,0));
	                        break;
	                        //ecc...
	                }
	            }
	        }
		}
	}

	//Getter
	public List<GameObjectModel> getStaticObjectsInSceneModels() {
		return staticObjectsInSceneModels;
	}

	public List<StandardEnemyModel> getAliveCharactersInSceneModels() {
		return aliveCharactersInSceneModels;
	}

	public String getLvlType() {
		return lvlType;
	}
}
