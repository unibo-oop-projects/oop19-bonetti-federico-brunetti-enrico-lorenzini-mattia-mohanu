package ala.controllers;

import java.util.Iterator;

import ala.models.LuciferModel;
import ala.models.NormalParadiseLevelGeneratorModel;
import ala.models.ShootingEnemyModel;
import ala.views.NormalParadiseLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class NormalParadiseLevelGeneratorController extends LevelGeneratorPatternController {

	//Attributes:
	NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel;
	NormalParadiseLevelGeneratorView normalParadiseLevelGeneratorView;
	
    //Lucifer entity variable:
  	private LuciferFlyController luciferFlyController;

    /*Enemies, static objects and platforms variables:
    To implements by Andrei for the spawn.
   */
  	private ShootingEnemyController shootingEnemyController;

    public NormalParadiseLevelGeneratorController(NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel, NormalParadiseLevelGeneratorView normalParadiseLevelGeneratorView) {
    	super();
    	this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
    	this.normalParadiseLevelGeneratorView = normalParadiseLevelGeneratorView;
    	
    	//Set Up lucifer controller variables:
    	this.luciferFlyController = new LuciferFlyController(normalParadiseLevelGeneratorModel.getLuciferBasicModel(), normalParadiseLevelGeneratorView.getLuciferBasicView(), getDynamicObjectsInScene());
    	
    	//Set Up enemy controller variables: this is just for testing the final way should be automatized.
    	getAliveCharactersInScene().add(new ShootingEnemyController((ShootingEnemyModel)(normalParadiseLevelGeneratorModel.getStandardEnemyModels().get(0)), normalParadiseLevelGeneratorView.getStandardEnemyViews().get(0), getDynamicObjectsInScene()));
    }
    
    //Getters&Setters:
	public ShootingEnemyController getShootingEnemyController() {
		return shootingEnemyController;
	}

	public NormalParadiseLevelGeneratorModel getNormalParadiseLevelGeneratorModel() {
		return normalParadiseLevelGeneratorModel;
	}

	public void setNormalParadiseLevelGeneratorModel(NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel) {
		this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
	}

	public NormalParadiseLevelGeneratorView getNormalParadiseLevelGeneratorView() {
		return normalParadiseLevelGeneratorView;
	}

	public void setNormalParadiseLevelGeneratorView(NormalParadiseLevelGeneratorView normalParadiseLevelGeneratorView) {
		this.normalParadiseLevelGeneratorView = normalParadiseLevelGeneratorView;
	}

	public LuciferFlyController getLuciferFlyController() {
		return luciferFlyController;
	}

	public void setLuciferFlyController(LuciferFlyController luciferFlyController) {
		this.luciferFlyController = luciferFlyController;
	}

	public void setShootingEnemyController(ShootingEnemyController shootingEnemyController) {
		this.shootingEnemyController = shootingEnemyController;
	}

	

	//Methods:
	public  void createGameLoop() {
		this.normalParadiseLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
     	     
   	        @Override
   	        public void handle(long l) {
		    // move GameObjects internally and on Screen
		    moveObjectsInScene();
		    
		    //Updates lucifer and Cerbero internal and on screen position and variables:
		    // get keyboard input for: horizontal and jump movements
		    
        	getLuciferFlyController().luciferMoveFly( normalParadiseLevelGeneratorView.getInputManager().isMovingLeft(), normalParadiseLevelGeneratorView.getInputManager().isMovingRight());
        	getLuciferFlyController().luciferAttackFly(getDynamicObjectsInScene(), normalParadiseLevelGeneratorView.getInputManager().isUsingMeleeAttack(), normalParadiseLevelGeneratorView.getInputManager().isUsingRangedAttack(), normalParadiseLevelGeneratorView.getInputManager().isUsingFinalAttack());
        	getLuciferFlyController().updateLuciferData();
        	getLuciferFlyController().getDynamicGameObjectModel().move();
	        getLuciferFlyController().getDynamicGameObjectView().updateUI();
	        
	        //Enemy fire test
	        enemiesAttack();
	        
			// check GameObjects visibility
			// remove every GameObjects that's not visible anymore
			removeGameObjectsIfNotVisible();
			   
			//Check collisions between all the objects into objectInScene list.
			checkAliveObjectInSceneCollisions();
			checkLuciferCollisions();
			
		     //Update and show debug info:
			normalParadiseLevelGeneratorModel.getDebugInformations().calculateFPS();
			 normalParadiseLevelGeneratorView.getDebugLabel().setText("FPS: " + normalParadiseLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
               
			 if(!getLuciferFlyController().getLuciferBasicModel().isAlive()) {
				 normalParadiseLevelGeneratorModel.setDeathAnimationCounter(normalParadiseLevelGeneratorModel.getDeathAnimationCounter() + 1);
				 if( normalParadiseLevelGeneratorModel.getDeathAnimationCounter() == 120) {
					 normalParadiseLevelGeneratorModel.getGameLoop().stop();
					 normalParadiseLevelGeneratorView.backToMenuScene();
				 }
			 }
         }
   	        
   	});
	        
		normalParadiseLevelGeneratorModel.getGameLoop().start();
	}
	
	//The following methods are used in the CreateGameLoop method.
	public void moveObjectsInScene() {
        // move GameObjects internally
		for(DynamicGameObjectController dynamicGameObjectController: getDynamicObjectsInScene()) {
		    dynamicGameObjectController.getDynamicGameObjectModel().move();
		}

		// move GameObjects on screen
		for(DynamicGameObjectController dynamicGameObjectController: getDynamicObjectsInScene() ) {
			if(dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				dynamicGameObjectController.getDynamicGameObjectView().getImageView().relocate( dynamicGameObjectController.getGameObjectModel().getX(), dynamicGameObjectController.getGameObjectModel().getY());
			}
		}
        
		// move GameObjects internally
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene()) {
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == "Shooting Angel") {
		    	((ShootingEnemyController)gameObjectAliveController).getStandardEnemyModel().moveEnemy();
		    }
		    gameObjectAliveController.getDynamicGameObjectModel().move();
		}

		// move GameObjects on screen
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene() ) {
			gameObjectAliveController.getDynamicGameObjectView().getImageView().relocate( gameObjectAliveController.getGameObjectModel().getX(), gameObjectAliveController.getGameObjectModel().getY());
		}
	}
	
	public void enemiesAttack() {
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene()) {
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == "Shooting Angel") {
		    	((ShootingEnemyController)gameObjectAliveController).fire();
		    }
		}
	}
	
	public void removeGameObjectsIfNotVisible() {
		Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
		   while( iterOnDynamicObjects.hasNext()) {

			 DynamicGameObjectController dynamicGameObjectController = iterOnDynamicObjects.next();

			 // check lower screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getY() > this.normalParadiseLevelGeneratorView.getGameLevelScene().getHeight() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getY() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0  && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getX() > this.normalParadiseLevelGeneratorView.getGameLevelScene().getWidth() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }

			 // check left screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getX() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getWidth()) < 0 && dynamicGameObjectController.getDynamicGameObjectModel().getType() != "CerberoFireBall") {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }

		   }
		   Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
		   while( iterOnStaticObjects.hasNext()) {

			 GameObjectController gameObjectController = iterOnStaticObjects.next();

			 // check lower screen bounds
			 if( gameObjectController.getGameObjectModel().getY() > this.normalParadiseLevelGeneratorView.getGameLevelScene().getHeight()) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (gameObjectController.getGameObjectModel().getY() + gameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( gameObjectController.getGameObjectModel().getX() > this.normalParadiseLevelGeneratorView.getGameLevelScene().getWidth()) {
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
				       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
				       while( iterOnAliveHittedObjects.hasNext()) {
					    //Search for collisions with static objects in scene.
				    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
						     if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
						    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + luciferFlyController.getGameObjectModel().getType());
							    
						    	 luciferFlyController.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
						     }
						    	 
					   }
				 
					   //menage the collsionos between 2 attacks.
					   //Search for collisions with dynamic objects in scene.
					   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
					   while(iterOnDynamicObjects.hasNext()) {
						    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
					    	if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && luciferFlyController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
							    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferFlyController.getGameObjectModel().getType());
							    	 //The alive object get damage
							    	 luciferFlyController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
							    	 //The dynamic object is deleted
								     iterOnDynamicObjects.remove();
								     dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	
							}
							    	 
							     
					    }
					    
					    //Search for collisions with static objects in scene.
					    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
					    while(iterOnStaticObjects.hasNext()) {
					    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
						     if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
						    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferFlyController.getGameObjectModel().getType());
						    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	//block lucifer Y if he is on a new platform.
										if(this.luciferFlyController.getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
							    			 this.luciferFlyController.getLuciferBasicModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
							    		 }
							    	}
						     }
					    }
		}
	
	//Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects and Bosses:
	public void checkLuciferCollisions(MicheleController micheleController) {
			       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
			       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
			       while( iterOnAliveHittedObjects.hasNext()) {
				    //Search for collisions with static objects in scene.
			    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
					     if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
					    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + luciferFlyController.getGameObjectModel().getType());
						    
					    	 luciferFlyController.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
					     }
					    	 
				   }
			 
				   //menage the collsionos between 2 attacks.
				   //Search for collisions with dynamic objects in scene.
				   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
				   while(iterOnDynamicObjects.hasNext()) {
					    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
				    	if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && luciferFlyController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
						    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferFlyController.getGameObjectModel().getType());
						    	 if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	 //The alive object get damage
						    		     luciferFlyController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    		     //The dynamic object is deleted
							    		 iterOnDynamicObjects.remove();
							    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	}
						    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "CerberoFireBall") {//This will be Boss Attack if we don't find a way to guve the power of creation at the bosses.
						    		//The alive object get damage
						    		 luciferFlyController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    	 }
						    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "Arrow") {
						    		//The alive object get damage
						    		 luciferFlyController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	 }
						    	
						 }
						    	 
						     
				    }
				    
				    //Search for collisions with static objects in scene.
				    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
				    while(iterOnStaticObjects.hasNext()) {
				    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
					     if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
					    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + luciferFlyController.getGameObjectModel().getType());
					    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	//block lucifer Y if he is on a new platform.
									if(this.luciferFlyController.getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
						    			 this.luciferFlyController.getLuciferBasicModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
						    		 }
						    	}
					     }
				    }
				    
				    //check the collisions with Lucifer:
				    //Search for collisions with static objects in scene.
				     if( luciferFlyController.getGameObjectModel().getHitBox().checkCollision(micheleController.getImportantHeadController().getGameObjectModel().getHitBox()) && micheleController.getImportantHeadController().getGameObjectAliveModel().isAlive()) { 
				    	 System.out.println(luciferFlyController.getGameObjectModel().getType() + "Is Hit by " + micheleController.getImportantHeadController().getGameObjectModel().getType());
					    
				    	 luciferFlyController.gettingDamaged(micheleController.getImportantHeadController().getGameObjectModel().getDamageOnContact());
				     }
	}
		     
	//Collisions between Cerbero and Other In Scene entities:
	public void checkCerberoCollisions(MicheleController micheleController) {
		       //check the collisions with Lucifer:
			    //Search for collisions with static objects in scene.
			     if( micheleController.getImportantHeadController().getGameObjectModel().getHitBox().checkCollision(luciferFlyController.getGameObjectModel().getHitBox()) && luciferFlyController.getGameObjectAliveModel().isAlive()) { 
			    	 System.out.println(luciferFlyController.getGameObjectModel().getType() + "Is Hit by " + micheleController.getImportantHeadController().getGameObjectModel().getType());
				    
			    	 micheleController.gettingDamaged(luciferFlyController.getGameObjectModel().getDamageOnContact());
			     }
				    	 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( micheleController.getImportantHeadController().getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && micheleController.getImportantHeadController().getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
					    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + micheleController.getImportantHeadController().getGameObjectModel().getType());
					    	    if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	 //The alive object get damage
					    	    	micheleController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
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
				    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + aliveCharacterInScene.getGameObjectModel().getType());
					    
				    	 aliveCharacterInScene.gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
				     }
				    	 
			   }
		 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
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
			    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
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
