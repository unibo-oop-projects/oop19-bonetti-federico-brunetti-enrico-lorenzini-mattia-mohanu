package ala.controllers;

import java.util.ArrayList;
import java.util.List;

import ala.models.HellShootingEnemyModel;
import ala.models.HellShootingMiniBossModel;
import ala.models.HellWalkingEnemyModel;
import ala.models.HellWalkingMiniBossModel;
import ala.models.LevelGeneratorPatternModel;
import ala.models.LuciferFlyModel;
import ala.models.LuciferModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.models.ParadiseShootingMiniBossModel;
import ala.models.ParadiseWalkingEnemyModel;
import ala.models.ParadiseWalkingMiniBossModel;
import ala.models.PurgatoryShootingEnemyModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import ala.views.HellShootingEnemyView;
import ala.views.HellShootingMiniBossView;
import ala.views.HellWalkingEnemyView;
import ala.views.HellWalkingMiniBossView;
import ala.views.LevelGeneratorPatternView;
import ala.views.LuciferFlyView;
import ala.views.LuciferView;
import ala.views.ParadiseShootingEnemyView;
import ala.views.ParadiseShootingMiniBossView;
import ala.views.ParadiseWalkingEnemyView;
import ala.views.ParadiseWalkingMiniBossView;
import ala.views.PurgatoryShootingEnemyView;
import ala.views.PurgatoryShootingMiniBossView;
import ala.views.PurgatoryWalkingEnemyView;
import ala.views.PurgatoryWalkingMiniBossView;

public class LevelGeneratorPatternController {
	
	//Attributes:
	private LevelGeneratorPatternModel levelGeneratorPatternModel;//It isn't accessible from out of the class because if the controller wants to access it schould go to dirce access the model without pass from the view.
  	private LevelGeneratorPatternView levelGeneratorPatternview;
  	
    //Sprites(GameObjects) container except for Boss related objects:
    private List<GameObjectController> staticObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<DynamicGameObjectController> dynamicObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<GameObjectAliveController> aliveCharactersInScene; 
    
    //Lucifer:
    private LuciferBasicController luciferBasicController;
    
    //Constructor:
    public LevelGeneratorPatternController(LevelGeneratorPatternModel levelGeneratorPatternModel, LevelGeneratorPatternView levelGeneratorPatternView) {
    	this.staticObjectsInScene = new ArrayList<GameObjectController>();
        this.aliveCharactersInScene = new ArrayList<GameObjectAliveController>();
        this.dynamicObjectsInScene = new ArrayList<DynamicGameObjectController>();
        
        this.levelGeneratorPatternModel = levelGeneratorPatternModel;
        this.levelGeneratorPatternview = levelGeneratorPatternView;
        
        initContentController();
    }

    //Methos:
    private void initContentController() {
		//Enemies
	    for(int i=0; i<this.levelGeneratorPatternview.getStandardEnemyViews().size();i++) {
	    	switch(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i).getType()) {
		    case 3: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn walking enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellWalkingEnemyController(
      	    					  (HellWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellWalkingEnemyView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryWalkingEnemyController(
      	    					  (PurgatoryWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryWalkingEnemyView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseWalkingEnemyController(
      	    					  (ParadiseWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseWalkingEnemyView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                     }
                     break;
            case 4: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellShootingEnemyController(
      	    					  (HellShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellShootingEnemyView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryShootingEnemyController(
      	    					  (PurgatoryShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryShootingEnemyView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseShootingEnemyController(
      	    					  (ParadiseShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseShootingEnemyView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                    }
                    break;
            case 5: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellWalkingMiniBossController(
      	    					  (HellWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellWalkingMiniBossView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryWalkingMiniBossController(
      	    					  (PurgatoryWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryWalkingMiniBossView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseWalkingMiniBossController(
      	    					  (ParadiseWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseWalkingMiniBossView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                    }
                    break;
            case 6: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellShootingMiniBossController(
      	    					  (HellShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellShootingMiniBossView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryShootingMiniBossController(
      	    					  (PurgatoryShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryShootingMiniBossView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseShootingMiniBossController(
      	    					  (ParadiseShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseShootingMiniBossView)(this.levelGeneratorPatternview.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                     }
                     break;
	    	}
		}
	    
	        //Lucifer:
	    	switch(this.levelGeneratorPatternModel.getLvlType()) {
	    	    case 1: this.luciferBasicController = new LuciferController((LuciferModel)this.levelGeneratorPatternModel.getLuciferBasicModel(), (LuciferView)this.levelGeneratorPatternview.getLuciferBasicView(), this.dynamicObjectsInScene);
	    	    System.out.println("controller creato");
	    	    break;
                case 2: this.luciferBasicController = new LuciferController((LuciferModel)this.levelGeneratorPatternModel.getLuciferBasicModel(), (LuciferView)this.levelGeneratorPatternview.getLuciferBasicView(), this.dynamicObjectsInScene);
        	    break;
                case 3: this.luciferBasicController = new LuciferFlyController((LuciferFlyModel)this.levelGeneratorPatternModel.getLuciferBasicModel(), (LuciferFlyView)this.levelGeneratorPatternview.getLuciferBasicView(), this.dynamicObjectsInScene);
        	    break;
	    	}
	    
	}
    
    //getters&Setters:
	public List<GameObjectController> getStaticObjectsInScene() {
		return staticObjectsInScene;
	}

	public List<DynamicGameObjectController> getDynamicObjectsInScene() {
		return dynamicObjectsInScene;
	}

	public List<GameObjectAliveController> getAliveCharactersInScene() {
		return aliveCharactersInScene;
	}

	public LevelGeneratorPatternModel getLevelGeneratorPatternModel() {
		return levelGeneratorPatternModel;
	}

	public LevelGeneratorPatternView getLevelGeneratorPatternview() {
		return levelGeneratorPatternview;
	}

	public LuciferBasicController getLuciferBasicController() {
		return luciferBasicController;
	}
}
