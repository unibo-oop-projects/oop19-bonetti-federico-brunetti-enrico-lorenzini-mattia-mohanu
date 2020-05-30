package ala.controllers;

import java.util.ArrayList;
import java.util.Iterator;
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
    //Sprites(GameObjects) container except for Boss related objects:
    private List<GameObjectController> staticObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<DynamicGameObjectController> dynamicObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<GameObjectAliveController> aliveCharactersInScene; 
    
    private LevelGeneratorPatternModel levelGeneratorPatternModel;
    private LevelGeneratorPatternView levelGeneratorPatternView;
    
    //Lucifer:
    private LuciferBasicController luciferBasicController;
    
    //Constructor:
    public LevelGeneratorPatternController(LevelGeneratorPatternModel levelGeneratorPatternModel, LevelGeneratorPatternView levelGeneratorPatternView) {
    	this.staticObjectsInScene = new ArrayList<GameObjectController>();
        this.aliveCharactersInScene = new ArrayList<GameObjectAliveController>();
        this.dynamicObjectsInScene = new ArrayList<DynamicGameObjectController>();
        
        this.levelGeneratorPatternModel = levelGeneratorPatternModel;
        this.levelGeneratorPatternView = levelGeneratorPatternView;
        
        initContentController();
    }

    //Methos:
    private void initContentController() {
		//Enemies
	    for(int i=0; i<this.levelGeneratorPatternView.getStandardEnemyViews().size();i++) {
	    	switch(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i).getType()) {
		    case 3: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn walking enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellWalkingEnemyController(
      	    					  (HellWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellWalkingEnemyView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryWalkingEnemyController(
      	    					  (PurgatoryWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryWalkingEnemyView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseWalkingEnemyController(
      	    					  (ParadiseWalkingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseWalkingEnemyView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                     }
                     break;
            case 4: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellShootingEnemyController(
      	    					  (HellShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellShootingEnemyView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryShootingEnemyController(
      	    					  (PurgatoryShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryShootingEnemyView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseShootingEnemyController(
      	    					  (ParadiseShootingEnemyModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseShootingEnemyView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                    }
                    break;
            case 5: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellWalkingMiniBossController(
      	    					  (HellWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellWalkingMiniBossView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryWalkingMiniBossController(
      	    					  (PurgatoryWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryWalkingMiniBossView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseWalkingMiniBossController(
      	    					  (ParadiseWalkingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseWalkingMiniBossView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                    }
                    break;
            case 6: switch(this.levelGeneratorPatternModel.getLvlType()){ //spawn shooting enemy chunk
                          case 1: this.aliveCharactersInScene.add(new HellShootingMiniBossController(
      	    					  (HellShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (HellShootingMiniBossView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 2: this.aliveCharactersInScene.add(new PurgatoryShootingMiniBossController(
      	    					  (PurgatoryShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (PurgatoryShootingMiniBossView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                          case 3: this.aliveCharactersInScene.add(new ParadiseShootingMiniBossController(
      	    					  (ParadiseShootingMiniBossModel)(this.levelGeneratorPatternModel.getStandardEnemyModels().get(i)),
      	  	    				  (ParadiseShootingMiniBossView)(this.levelGeneratorPatternView.getStandardEnemyViews().get(i)),
      	  	    				  this.dynamicObjectsInScene));
                                  break;
                     }
                     break;
	    	}
		}
	    
	        //Lucifer:
	    	switch(this.levelGeneratorPatternModel.getLvlType()) {
	    	    case 1: this.luciferBasicController = new LuciferController((LuciferModel)this.levelGeneratorPatternModel.getLuciferBasicModel(), (LuciferView)this.levelGeneratorPatternView.getLuciferBasicView(), this.dynamicObjectsInScene);
	    	    break;
                case 2: this.luciferBasicController = new LuciferController((LuciferModel)this.levelGeneratorPatternModel.getLuciferBasicModel(), (LuciferView)this.levelGeneratorPatternView.getLuciferBasicView(), this.dynamicObjectsInScene);
        	    break;
                case 3: this.luciferBasicController = new LuciferFlyController((LuciferFlyModel)this.levelGeneratorPatternModel.getLuciferBasicModel(), (LuciferFlyView)this.levelGeneratorPatternView.getLuciferBasicView(), this.dynamicObjectsInScene);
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

	public LevelGeneratorPatternView getLevelGeneratorPatternView() {
		return levelGeneratorPatternView;
	}

	public LuciferBasicController getLuciferBasicController() {
		return luciferBasicController;
	}
	
	//Methods:
	//These are all general methods, that group behaviors we usually want to be the same in all the levels.
	public void removeGameObjectsIfNotVisible() {
		Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
		
		while( iterOnDynamicObjects.hasNext()) {

			 DynamicGameObjectController dynamicGameObjectController = iterOnDynamicObjects.next();

			 // check upper screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getY() > this.levelGeneratorPatternView.getLuciferCamera().getTranslateY() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8 && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 7) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
				 break;
			 }
			 
			 // check lower screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getY() < this.levelGeneratorPatternView.getLuciferCamera().getTranslateY() + this.levelGeneratorPatternView.getGameLevelScene().getHeight())  && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8 && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 7) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
				 break;
			 }
			 
			 // check left screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getX() + dynamicGameObjectController.getGameObjectModel().getWidth() < this.levelGeneratorPatternView.getLuciferCamera().getTranslateX()) && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
				 break;
			 }

			 // check right screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getX() > this.levelGeneratorPatternView.getLuciferCamera().getTranslateX() + this.levelGeneratorPatternView.getGameLevelScene().getWidth()) && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
				 break;
			 }

		   }
	}
	
	//Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects:
	public void checkLuciferCollisions() {
			       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
			       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
			       while( iterOnAliveHittedObjects.hasNext()) {
				    //Search for collisions with static objects in scene.
			    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
					     if( ((LuciferController)getLuciferBasicController()).getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
						     ((LuciferController)getLuciferBasicController()).gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
					     }
					    	 
				   }
			 
				   //menage the collsionos between 2 attacks.
				   //Search for collisions with dynamic objects in scene.
				   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
				   while(iterOnDynamicObjects.hasNext()) {
					    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
				    	if( ((LuciferController)getLuciferBasicController()).getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && ((LuciferController)getLuciferBasicController()).getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
						    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + ((LuciferController)getLuciferBasicController()).getGameObjectModel().getType());
						    	 //The alive object get damage
						    	 ((LuciferController)getLuciferBasicController()).gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    	 //The dynamic object is deleted
							     iterOnDynamicObjects.remove();
							     dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	
						}
						    	 
						     
				    }
				    
				    //Search for collisions with static objects in scene.
				    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
				    while(iterOnStaticObjects.hasNext()) {
				    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
					     if( ((LuciferController)getLuciferBasicController()).getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
					    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + ((LuciferController)getLuciferBasicController()).getGameObjectModel().getType());
					    	 if(staticObjectHitted.getGameObjectModel().getType() == 1)//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	//block lucifer Y if he is on a new platform.
									if(((LuciferController)getLuciferBasicController()).getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
						    			 ((LuciferController)getLuciferBasicController()).getLuciferModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
						    		 }
						    	}
					     }
				    }
	}
		
	//Collisions between Enemies and Other enemies , staticObjects or Dynamic objects:
	public void checkAliveObjectInSceneCollisions() {
		Iterator<GameObjectAliveController> iterOnAliveObjects = getAliveCharactersInScene().iterator();
		while(iterOnAliveObjects.hasNext()) {
			
		       GameObjectAliveController aliveCharacterInScene = iterOnAliveObjects.next();
		       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
		       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
		       while( iterOnAliveHittedObjects.hasNext()) {
			    //Search for collisions with static objects in scene.
		    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
				     if( aliveCharacterInScene.getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted != aliveCharacterInScene && aliveCharacterInScene.getGameObjectView().getLayer() != aliveCharacterHitted.getGameObjectView().getLayer() && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
				    	 aliveCharacterInScene.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
				     }
				    	 
			   }
		 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( aliveCharacterInScene.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && aliveCharacterInScene.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
					    	 //the alive object get damage
					    	 aliveCharacterInScene.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    	 //The dynamic object is deleted
						     iterOnDynamicObjects.remove();
						     dynamicObjectHitted.getGameObjectView().removeFromLayer();
					 }
			    }
			    
			    //Search for collisions with static objects in scene.
			    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
			    while(iterOnStaticObjects.hasNext()) {
			    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
				     if( aliveCharacterInScene.getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
				    	 if(staticObjectHitted.getGameObjectModel().getType() == 8)//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
					    	{
				    		 	//block lucifer Y if he is on a new platform.
								if(aliveCharacterInScene.getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
									aliveCharacterInScene.getGameObjectModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
					    		 }
					    	}
				     }
			    }
	     }
	}
	
}
