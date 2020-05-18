package ala.controllers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ala.models.GameLevelModel;
import ala.models.LuciferModel;
import ala.views.GameLevelView;

public abstract class GameLevelController {
	//Attributes:
	GameLevelModel gameLevelModel;
	GameLevelView gameLevelView;
	
    //Lucifer entity variable:
  	private LuciferController luciferController;

    /*Enemies, static objects and platforms variables:
    To implements by Andrei for the spawn.
   */
  	private ShootingEnemyController shootingEnemyController;

    //Sprites(GameObjects) container except for Boss related objects:
    private List<GameObjectController> staticObjectsInScene = new ArrayList<GameObjectController>(); //to pass at every controller for permit their to generate gameobjects.
    private List<DynamicGameObjectController> dynamicObjectsInScene = new ArrayList<DynamicGameObjectController>(); //to pass at every controller for permit their to generate gameobjects.
    private List<GameObjectAliveController> aliveCharactersInScene = new ArrayList<GameObjectAliveController>();
    
    public GameLevelController(GameLevelModel gameLevelModel, GameLevelView gameLevelView) {
    	this.gameLevelModel = gameLevelModel;
    	this.gameLevelView = gameLevelView;
    	
    	this.luciferController = new LuciferController(gameLevelModel.getLuciferModel(), gameLevelView.getLuciferView(), dynamicObjectsInScene);
    	this.shootingEnemyController = new ShootingEnemyController(gameLevelModel.getShootingEnemyModel(), gameLevelView.getStandardEnemyView(), dynamicObjectsInScene);
    	this.aliveCharactersInScene.add(this.shootingEnemyController);
    }
    
    //Getters&Setters:
	public LuciferController getLuciferController() {
		return luciferController;
	}

	public void setLuciferController(LuciferController luciferController) {
		this.luciferController = luciferController;
	}
	
	public ShootingEnemyController getShootingEnemyController() {
		return shootingEnemyController;
	}

	public void setShootingEnemyController(ShootingEnemyController shootingEnemyController) {
		this.shootingEnemyController = shootingEnemyController;
	}

	public GameLevelModel getGameLevelModel() {
		return gameLevelModel;
	}

	public void setGameLevelModel(GameLevelModel gameLevelModel) {
		this.gameLevelModel = gameLevelModel;
	}

	public GameLevelView getGameLevelView() {
		return gameLevelView;
	}

	public void setGameLevelView(GameLevelView gameLevelView) {
		this.gameLevelView = gameLevelView;
	}

	public List<DynamicGameObjectController> getDynamicObjectsInScene() {
		return dynamicObjectsInScene;
	}

	public void setDynamicObjectsInScene(List<DynamicGameObjectController> dynamicObjectsInScene) {
		this.dynamicObjectsInScene = dynamicObjectsInScene;
	}

	public void setStaticObjectsInScene(List<GameObjectController> staticObjectsInScene) {
		this.staticObjectsInScene = staticObjectsInScene;
	}

	public List<GameObjectController> getStaticObjectsInScene() {
		return staticObjectsInScene;
	}

	public List<GameObjectAliveController> getAliveCharactersInScene() {
		return aliveCharactersInScene;
	}

	public void setAliveCharactersInScene(List<GameObjectAliveController> aliveCharactersInScene) {
		this.aliveCharactersInScene = aliveCharactersInScene;
	}

	//Methods:
	public abstract void createGameLoop();
	
	//The following methods are used in the CreateGameLoop method.
	public void moveObjectsInScene() {
        // move GameObjects internally
		for(DynamicGameObjectController dynamicGameObjectController: this.dynamicObjectsInScene) {
		    dynamicGameObjectController.getDynamicGameObjectModel().move();
		}

		// move GameObjects on screen
		for(DynamicGameObjectController dynamicGameObjectController: this.dynamicObjectsInScene ) {
			if(dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				dynamicGameObjectController.getDynamicGameObjectView().getImageView().relocate( dynamicGameObjectController.getGameObjectModel().getX(), dynamicGameObjectController.getGameObjectModel().getY());
			}
		}
        
		// move GameObjects internally
		for(GameObjectAliveController gameObjectAliveController: this.aliveCharactersInScene) {
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == "Shooting Angel") {
		    	((ShootingEnemyController)gameObjectAliveController).getStandardEnemyModel().moveEnemy();
		    }
		    gameObjectAliveController.getDynamicGameObjectModel().move();
		}

		// move GameObjects on screen
		for(GameObjectAliveController gameObjectAliveController: this.aliveCharactersInScene ) {
			gameObjectAliveController.getDynamicGameObjectView().getImageView().relocate( gameObjectAliveController.getGameObjectModel().getX(), gameObjectAliveController.getGameObjectModel().getY());
		}
	}
	
	public void enemiesAttack() {
		for(GameObjectAliveController gameObjectAliveController: this.aliveCharactersInScene) {
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == "Shooting Angel") {
		    	((ShootingEnemyController)gameObjectAliveController).fire();
		    }
		}
	}
	
	public void removeGameObjectsIfNotVisible() {
		Iterator<DynamicGameObjectController> iterOnDynamicObjects = dynamicObjectsInScene.iterator();
		   while( iterOnDynamicObjects.hasNext()) {

			 DynamicGameObjectController dynamicGameObjectController = iterOnDynamicObjects.next();

			 // check lower screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getY() > this.gameLevelView.getGameLevelScene().getHeight() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getY() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0  && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getX() > this.gameLevelView.getGameLevelScene().getWidth() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }

			 // check left screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getX() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getWidth()) < 0 && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }

		   }
		   Iterator<GameObjectController> iterOnStaticObjects = staticObjectsInScene.iterator();
		   while( iterOnStaticObjects.hasNext()) {

			 GameObjectController gameObjectController = iterOnStaticObjects.next();

			 // check lower screen bounds
			 if( gameObjectController.getGameObjectModel().getY() > this.gameLevelView.getGameLevelScene().getHeight()) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (gameObjectController.getGameObjectModel().getY() + gameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( gameObjectController.getGameObjectModel().getX() > this.gameLevelView.getGameLevelScene().getWidth()) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }

			 // check left screen bounds
			 if( (gameObjectController.getGameObjectModel().getX() + gameObjectController.getGameObjectView().getImageView().getImage().getWidth()) < 0) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }

		   }
	}
	
	//Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects:
		public void checkLuciferCollisions() {
				       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
				       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = aliveCharactersInScene.iterator();
				       while( iterOnAliveHittedObjects.hasNext()) {
					    //Search for collisions with static objects in scene.
				    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
						     if( luciferController.getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
						    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + luciferController.getGameObjectModel().getType());
							     if(aliveCharacterHitted.getGameObjectAliveModel().getType() == "Walking Angel") {
							    	 ((WalkingEnemyController)aliveCharacterHitted).getStandardEnemyView().angelAttack();
							     }
						    	 luciferController.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
						     }
						    	 
					   }
				 
					   //menage the collsionos between 2 attacks.
					   //Search for collisions with dynamic objects in scene.
					   Iterator<DynamicGameObjectController> iterOnDynamicObjects = dynamicObjectsInScene.iterator();
					   while(iterOnDynamicObjects.hasNext()) {
						    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
					    	if( luciferController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && luciferController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
							    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferController.getGameObjectModel().getType());
							    	 //The alive object get damage
							    	 luciferController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
							    	 //The dynamic object is deleted
								     iterOnDynamicObjects.remove();
								     dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	
							}
							    	 
							     
					    }
					    
					    //Search for collisions with static objects in scene.
					    Iterator<GameObjectController> iterOnStaticObjects = staticObjectsInScene.iterator();
					    while(iterOnStaticObjects.hasNext()) {
					    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
						     if( luciferController.getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
						    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferController.getGameObjectModel().getType());
						    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	//block lucifer Y if he is on a new platform.
										if(this.luciferController.getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
							    			 this.luciferController.getLuciferModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
							    		 }
							    	}
						     }
					    }
		}
	
	//Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects and Bosses:
	public void checkLuciferCollisions(CerberoController cerberoController) {
			       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
			       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = aliveCharactersInScene.iterator();
			       while( iterOnAliveHittedObjects.hasNext()) {
				    //Search for collisions with static objects in scene.
			    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
					     if( luciferController.getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
					    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + luciferController.getGameObjectModel().getType());
						    
					    	 luciferController.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
					     }
					    	 
				   }
			 
				   //menage the collsionos between 2 attacks.
				   //Search for collisions with dynamic objects in scene.
				   Iterator<DynamicGameObjectController> iterOnDynamicObjects = dynamicObjectsInScene.iterator();
				   while(iterOnDynamicObjects.hasNext()) {
					    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
				    	if( luciferController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && luciferController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
						    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferController.getGameObjectModel().getType());
						    	 if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	 //The alive object get damage
						    		     luciferController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    		     //The dynamic object is deleted
							    		 iterOnDynamicObjects.remove();
							    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	}
						    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "CerberoFireBall") {//This will be Boss Attack if we don't find a way to guve the power of creation at the bosses.
						    		//The alive object get damage
					    		     luciferController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    	 }
						    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "Arrow") {
						    		//The alive object get damage
					    		     luciferController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	 }
						    	
						 }
						    	 
						     
				    }
				    
				    //Search for collisions with static objects in scene.
				    Iterator<GameObjectController> iterOnStaticObjects = staticObjectsInScene.iterator();
				    while(iterOnStaticObjects.hasNext()) {
				    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
					     if( luciferController.getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
					    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferController.getGameObjectModel().getType());
					    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	//block lucifer Y if he is on a new platform.
									if(this.luciferController.getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
						    			 this.luciferController.getLuciferModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
						    		 }
						    	}
					     }
				    }
				    
				    //check the collisions with Lucifer:
				    //Search for collisions with static objects in scene.
				     if( luciferController.getGameObjectModel().getHitBox().checkCollision(cerberoController.getImportantHeadController().getGameObjectModel().getHitBox()) && cerberoController.getImportantHeadController().getGameObjectAliveModel().isAlive()) { 
				    	 System.out.println(luciferController.getGameObjectModel().getType() + "Is Hit by " + cerberoController.getImportantHeadController().getGameObjectModel().getType());
					    
				    	 luciferController.gettingDamaged(cerberoController.getImportantHeadController().getGameObjectModel().getDamageOnContact());
				     }
	}
		     
	//Collisions between Cerbero and Other In Scene entities:
	public void checkCerberoCollisions(CerberoController cerberoController) {
		       //check the collisions with Lucifer:
			    //Search for collisions with static objects in scene.
			     if( cerberoController.getImportantHeadController().getGameObjectModel().getHitBox().checkCollision(luciferController.getGameObjectModel().getHitBox()) && luciferController.getGameObjectAliveModel().isAlive()) { 
			    	 System.out.println(luciferController.getGameObjectModel().getType() + "Is Hit by " + cerberoController.getImportantHeadController().getGameObjectModel().getType());
				    
			    	 cerberoController.gettingDamaged(luciferController.getGameObjectModel().getDamageOnContact());
			     }
				    	 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = dynamicObjectsInScene.iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( cerberoController.getImportantHeadController().getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && cerberoController.getImportantHeadController().getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
					    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + cerberoController.getImportantHeadController().getGameObjectModel().getType());
					    	    if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	 //The alive object get damage
					    		     cerberoController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	}
					    	
					 }
					    	 
					     
			    }
	     }
	
	//Collisions between Enemies and Other enemies , staticObjects or Dynamic objects:
	public void checkAliveObjectInSceneCollisions() {
		Iterator<GameObjectAliveController> iterOnAliveObjects = aliveCharactersInScene.iterator();
		while(iterOnAliveObjects.hasNext()) {
			
		       GameObjectAliveController aliveCharacterInScene = iterOnAliveObjects.next();
		       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
		       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = aliveCharactersInScene.iterator();
		       while( iterOnAliveHittedObjects.hasNext()) {
			    //Search for collisions with static objects in scene.
		    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
				     if( aliveCharacterInScene.getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted != aliveCharacterInScene && aliveCharacterInScene.getGameObjectView().getLayer() != aliveCharacterHitted.getGameObjectView().getLayer() && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
				    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + aliveCharacterInScene.getGameObjectModel().getType());
					    
				    	 aliveCharacterInScene.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
				     }
				    	 
			   }
		 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = dynamicObjectsInScene.iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( aliveCharacterInScene.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && aliveCharacterInScene.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
					    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + aliveCharacterInScene.getGameObjectModel().getType());
					    	 if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	 //The alive object get damage
					    		     aliveCharacterInScene.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	}
					    	
					 }
					    	 
					     
			    }
			    
			    //Search for collisions with static objects in scene.
			    Iterator<GameObjectController> iterOnStaticObjects = staticObjectsInScene.iterator();
			    while(iterOnStaticObjects.hasNext()) {
			    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
				     if( aliveCharacterInScene.getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
				    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + aliveCharacterInScene.getGameObjectModel().getType());
				    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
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
