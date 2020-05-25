package ala.models;

import java.util.List;

public class DrawNormalLevelModel  {
	//Attributes:
	private static final int CHUNK_WIDTH = 60;
	private static final int CHUNCK_HEIGHT = 120;
	
	private List<GameObjectModel> staticObjectsInSceneModels;
	private List<StandardEnemyModel> aliveCharactersInSceneModels;
	
	private int lvlNumber;
	private int lvlType;
	
    private LuciferBasicModel luciferBasicModel; //This shouldn't be accessible from external code for semantica.
	
	public DrawNormalLevelModel(int lvlNumber, int lvlType, List<GameObjectModel> staticObjectsInSceneModels,List<StandardEnemyModel> aliveCharactersInSceneModels, LuciferBasicModel luciferBasicModel) {
		
		this.staticObjectsInSceneModels = staticObjectsInSceneModels;
		this.aliveCharactersInSceneModels = aliveCharactersInSceneModels;
		this.lvlNumber = lvlNumber;
		this.lvlType = 1;
		
		this.luciferBasicModel = luciferBasicModel;
		this.initContentModel();
		
	}
	
	public void initContentModel() {
		switch (this.lvlNumber) {
		    case 1: readMapAndGenerateLevel(LevelDataModel.getLevel1());
		    luciferBasicModel = new LuciferModel(0, 0);
		    break;
		    case 2: readMapAndGenerateLevel(LevelDataModel.getLevel2());
		    luciferBasicModel = new LuciferModel(0, 0);
		    break;
		    case 3: readMapAndGenerateLevel(LevelDataModel.getLevel3());
		    luciferBasicModel = new LuciferFlyModel(0, 0);
		    break;
		}
	}

	//this method generate the level from top to bottom
	private void readMapAndGenerateLevel(String[] levelMap) {
		for (int i = 1; i < levelMap.length; i++) {//Start from the second line because the first is always to let empty or for setting the boss spawn position.
            String line = levelMap[i];
            for (int j = 0; j < line.length(); j++) {
                switch (line.charAt(j)) {
                    case '0':	//let empty chunk
                        break;
                    case '1': //spawn platform chunk
                    	staticObjectsInSceneModels.add(new PlatformModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                        break;
                    case '2': //spawn bonus objects, not implemented yet
                    	 break;
                    case '3': switch(this.lvlType){ //spawn walking enemy chunk
            		              case 1: aliveCharactersInSceneModels.add(new HellWalkingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
    		                      break;
    		                      case 2: aliveCharactersInSceneModels.add(new PurgatoryWalkingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
	                              break;
    		                      case 3: aliveCharactersInSceneModels.add(new ParadiseWalkingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
	                              break;
    	                      }
                    	      break;
                    case '4': switch(this.lvlType){ //spawn shooting enemy chunk
		                          case 1: aliveCharactersInSceneModels.add(new HellShootingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 2: aliveCharactersInSceneModels.add(new PurgatoryShootingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 3: aliveCharactersInSceneModels.add(new ParadiseShootingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                              }
      	                      break;
                    case '5': switch(this.lvlType){ //spawn shooting enemy chunk
                                  case 1: aliveCharactersInSceneModels.add(new HellWalkingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 2: aliveCharactersInSceneModels.add(new PurgatoryWalkingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 3: aliveCharactersInSceneModels.add(new ParadiseWalkingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                              }
                              break;
                    case '6': switch(this.lvlType){ //spawn shooting enemy chunk
                                  case 1: aliveCharactersInSceneModels.add(new HellShootingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 2: aliveCharactersInSceneModels.add(new PurgatoryShootingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 3: aliveCharactersInSceneModels.add(new ParadiseShootingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                              }
                              break;
                    case '7': switch(this.lvlType) {
                              case 1: this.luciferBasicModel = new LuciferModel(j*CHUNK_WIDTH, i*CHUNCK_HEIGHT);
                              case 2: this.luciferBasicModel = new LuciferModel(j*CHUNK_WIDTH, i*CHUNCK_HEIGHT);
                              case 3: this.luciferBasicModel = new LuciferFlyModel(j*CHUNK_WIDTH, i*CHUNCK_HEIGHT);
                              }
                    	      break;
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

	public int getLvlType() {
		return lvlType;
	}

	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}
	
	
}
