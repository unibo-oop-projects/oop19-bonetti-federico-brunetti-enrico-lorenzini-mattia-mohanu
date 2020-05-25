package ala.controllers;

import java.util.List;

import ala.models.DrawNormalLevelModel;
import ala.models.HellShootingEnemyModel;
import ala.models.HellShootingMiniBossModel;
import ala.models.HellWalkingEnemyModel;
import ala.models.HellWalkingMiniBossModel;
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
import ala.views.DrawNormalLevelView;
import ala.views.HellShootingEnemyView;
import ala.views.HellShootingMiniBossView;
import ala.views.HellWalkingEnemyView;
import ala.views.HellWalkingMiniBossView;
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

public class DrawNormalLevelController {
	
	private DrawNormalLevelModel drawLevelModel;
	private DrawNormalLevelView drawLevelView;
	
	private List<GameObjectController> staticObjectsInScene; 
    private List<GameObjectAliveController> aliveCharactersInSceneControllers; 
    private List<DynamicGameObjectController> dynamicObjectsInScene;
    
    private LuciferBasicController luciferBasicController;
	
	public DrawNormalLevelController (DrawNormalLevelModel drawLevelModel, DrawNormalLevelView drawLevelView, List<GameObjectController> staticObjectsInScene, List<GameObjectAliveController> aliveCharactersInSceneControllers,List<DynamicGameObjectController> dynamicObjectsInScene, LuciferBasicController luciferBasicController) {
		this.drawLevelModel = drawLevelModel;
		this.drawLevelView = drawLevelView;
		this.staticObjectsInScene = staticObjectsInScene;
		this.aliveCharactersInSceneControllers = aliveCharactersInSceneControllers;
		this.dynamicObjectsInScene=dynamicObjectsInScene;
		
		this.initContentController();
	}
	
	private void initContentController() {
		//Enemies
	    for(int i=0; i<this.drawLevelView.getAliveCharactersInSceneViews().size();i++) {
	    	switch(this.drawLevelModel.getAliveCharactersInSceneModels().get(i).getType()) {
		    case 3: switch(this.drawLevelModel.getLvlType()){ //spawn walking enemy chunk
                          case 1: this.aliveCharactersInSceneControllers.add(new HellWalkingEnemyController(
      	    					  (HellWalkingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (HellWalkingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInSceneControllers.add(new PurgatoryWalkingEnemyController(
      	    					  (PurgatoryWalkingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (PurgatoryWalkingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInSceneControllers.add(new ParadiseWalkingEnemyController(
      	    					  (ParadiseWalkingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (ParadiseWalkingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                     }
                     break;
            case 4: switch(this.drawLevelModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInSceneControllers.add(new HellShootingEnemyController(
      	    					  (HellShootingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (HellShootingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInSceneControllers.add(new PurgatoryShootingEnemyController(
      	    					  (PurgatoryShootingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (PurgatoryShootingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInSceneControllers.add(new ParadiseShootingEnemyController(
      	    					  (ParadiseShootingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (ParadiseShootingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                    }
                    break;
            case 5: switch(this.drawLevelModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInSceneControllers.add(new HellWalkingMiniBossController(
      	    					  (HellWalkingMiniBossModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (HellWalkingMiniBossView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInSceneControllers.add(new PurgatoryWalkingMiniBossController(
      	    					  (PurgatoryWalkingMiniBossModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (PurgatoryWalkingMiniBossView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInSceneControllers.add(new ParadiseWalkingMiniBossController(
      	    					  (ParadiseWalkingMiniBossModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (ParadiseWalkingMiniBossView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                    }
                    break;
            case 6: switch(this.drawLevelModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInSceneControllers.add(new HellShootingMiniBossController(
      	    					  (HellShootingMiniBossModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (HellShootingMiniBossView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInSceneControllers.add(new PurgatoryShootingMiniBossController(
      	    					  (PurgatoryShootingMiniBossModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (PurgatoryShootingMiniBossView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInSceneControllers.add(new ParadiseShootingMiniBossController(
      	    					  (ParadiseShootingMiniBossModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
      	  	    				  (ParadiseShootingMiniBossView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
            }
            break;
	    		}
			}
	    
	        //Lucifer:
	    	switch(this.drawLevelModel.getLvlType()) {
	    	    case 1: this.luciferBasicController = new LuciferController((LuciferModel)this.drawLevelModel.getLuciferBasicModel(), (LuciferView)this.drawLevelView.getLuciferBasicView(), this.dynamicObjectsInScene);
        	    break;
                case 2: this.luciferBasicController = new LuciferController((LuciferModel)this.drawLevelModel.getLuciferBasicModel(), (LuciferView)this.drawLevelView.getLuciferBasicView(), this.dynamicObjectsInScene);
        	    break;
                case 3: this.luciferBasicController = new LuciferFlyController((LuciferFlyModel)this.drawLevelModel.getLuciferBasicModel(), (LuciferFlyView)this.drawLevelView.getLuciferBasicView(), this.dynamicObjectsInScene);
        	    break;
	    	}
	    
	}

	//Getter & Setter
	public DrawNormalLevelModel getDrawLevelModel() {
		return drawLevelModel;
	}

	public DrawNormalLevelView getDrawLevelView() {
		return drawLevelView;
	}

	public List<GameObjectAliveController> getAliveCharactersInScene() {
		return aliveCharactersInSceneControllers;
	}

	public List<GameObjectController> getStaticObjectsInScene() {
		return staticObjectsInScene;
	}

	public LuciferBasicController getLuciferBasicController() {
		return luciferBasicController;
	}
    
}
