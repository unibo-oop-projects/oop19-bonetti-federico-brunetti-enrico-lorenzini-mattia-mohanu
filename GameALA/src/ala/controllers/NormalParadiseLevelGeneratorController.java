package ala.controllers;

import java.util.Iterator;

import ala.models.CurrentLevelModel;
import ala.models.LuciferModel;
import ala.models.NormalParadiseLevelGeneratorModel;
import ala.models.SoundModel;
import ala.views.NormalParadiseLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class NormalParadiseLevelGeneratorController extends LevelGeneratorPatternController {

	//Attributes:
	NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel;
	NormalParadiseLevelGeneratorView normalParadiseLevelGeneratorView;
	
  	private ParadiseShootingEnemyController shootingEnemyController;

    public NormalParadiseLevelGeneratorController(NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel, NormalParadiseLevelGeneratorView normalParadiseLevelGeneratorView) {
    	super(normalParadiseLevelGeneratorModel, normalParadiseLevelGeneratorView);
    	this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
    	this.normalParadiseLevelGeneratorView = normalParadiseLevelGeneratorView;
    }
    
    //Getters&Setters:
	public ParadiseShootingEnemyController getShootingEnemyController() {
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

	public void setShootingEnemyController(ParadiseShootingEnemyController shootingEnemyController) {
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
		    
		    ((LuciferFlyController)getLuciferBasicController()).luciferMoveFly( normalParadiseLevelGeneratorView.getInputManager().isMovingLeft(), normalParadiseLevelGeneratorView.getInputManager().isMovingRight());
		    ((LuciferFlyController)getLuciferBasicController()).luciferAttackFly(getDynamicObjectsInScene(), normalParadiseLevelGeneratorView.getInputManager().isUsingMeleeAttack(), normalParadiseLevelGeneratorView.getInputManager().isUsingRangedAttack(), normalParadiseLevelGeneratorView.getInputManager().isUsingFinalAttack());
		    ((LuciferFlyController)getLuciferBasicController()).updateLuciferData();
		    ((LuciferFlyController)getLuciferBasicController()).getDynamicGameObjectModel().move();
		    ((LuciferFlyController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
	        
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
             
			//unlock next level if Lucifer arrive at the top
			 if(getLuciferBasicController().getLuciferBasicModel().getY() == normalParadiseLevelGeneratorView.getLUCIFER_LAYER().getLayoutY()+200) {
				 normalParadiseLevelGeneratorModel.getGameLoop().stop();
				 normalParadiseLevelGeneratorView.backToMenuScene();
				 SoundModel.menuMusic();
				 CurrentLevelModel.setCurrentLevel(5);
				 CurrentLevelModel.unlock();
			 }
			 
			 if(!getLuciferBasicController().getLuciferBasicModel().isAlive()) {
				 normalParadiseLevelGeneratorModel.setDeathAnimationCounter(normalParadiseLevelGeneratorModel.getDeathAnimationCounter() + 1);
				 if( normalParadiseLevelGeneratorModel.getDeathAnimationCounter() == 120) {
					 normalParadiseLevelGeneratorModel.getGameLoop().stop();
					 SoundModel.menuMusic();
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
			if(dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				dynamicGameObjectController.getDynamicGameObjectView().getImageView().relocate( dynamicGameObjectController.getGameObjectModel().getX(), dynamicGameObjectController.getGameObjectModel().getY());
			}
		}
        
		// move GameObjects internally
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene()) {
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 4) {
		    	((ParadiseShootingEnemyController)gameObjectAliveController).getParadiseShootingEnemyModel().moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 3) {
		    	((ParadiseWalkingEnemyController)gameObjectAliveController).getParadiseWalkingEnemyModel().moveEnemy();
		    }
		   if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 6) {
		    	((ParadiseShootingMiniBossController)gameObjectAliveController).getParadiseShootingMiniBossModel().moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 5) {
		    	((ParadiseWalkingMiniBossController)gameObjectAliveController).getParadiseWalkingMiniBossModel().moveEnemy();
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
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 4) {
		    	((ParadiseShootingEnemyController)gameObjectAliveController).fire();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 3) {
		    	((ParadiseWalkingEnemyController)gameObjectAliveController).walkingEnemyAttack();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 5) {
		    	((ParadiseWalkingMiniBossController)gameObjectAliveController).walkingEnemyAttack();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 6) {
		    	((ParadiseShootingMiniBossController)gameObjectAliveController).fire();
		    }
		}
	}
	
	public void removeGameObjectsIfNotVisible() {
		Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
		   while( iterOnDynamicObjects.hasNext()) {

			 DynamicGameObjectController dynamicGameObjectController = iterOnDynamicObjects.next();

			 // check lower screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getY() > this.normalParadiseLevelGeneratorView.getGameLevelScene().getHeight() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getY() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0  && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getX() > this.normalParadiseLevelGeneratorView.getGameLevelScene().getWidth() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }

			 // check left screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getX() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getWidth()) < 0 && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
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
						     if(getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
						    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferBasicController().getGameObjectModel().getType());
						    	 if(aliveCharacterHitted.getDynamicGameObjectModel().getType() == 3) {
								    	((ParadiseWalkingEnemyController)aliveCharacterHitted).getParadiseWalkingEnemyModel().setAttacking(true);
								 }
						    	 if(aliveCharacterHitted.getDynamicGameObjectModel().getType() == 5) {
								    	((ParadiseWalkingMiniBossController)aliveCharacterHitted).getParadiseWalkingMiniBossModel().setAttacking(true);
								 }
						    	 getLuciferBasicController().gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
						     }
						    	 
					   }
				 
					   //menage the collsionos between 2 attacks.
					   //Search for collisions with dynamic objects in scene.
					   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
					   while(iterOnDynamicObjects.hasNext()) {
						    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
					    	if( getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && getLuciferBasicController().getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
							    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferBasicController().getGameObjectModel().getType());
							    	 //The alive object get damage
							    	 getLuciferBasicController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
							    	 //The dynamic object is deleted
								     iterOnDynamicObjects.remove();
								     dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	
							}
							    	 
							     
					    }
					    
					    //Search for collisions with static objects in scene.
					    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
					    while(iterOnStaticObjects.hasNext()) {
					    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
						     if( getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
						    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferBasicController().getGameObjectModel().getType());
						    	 if(staticObjectHitted.getGameObjectModel().getType() == 1)//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	//block lucifer Y if he is on a new platform.
										if(this.getLuciferBasicController().getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
							    			 this.getLuciferBasicController().getLuciferBasicModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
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
		       if(aliveCharacterInScene.getGameObjectAliveModel().isAlive()) {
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
						    	 //The alive object get damage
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
					    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + aliveCharacterInScene.getGameObjectModel().getType());
					    	 if(staticObjectHitted.getGameObjectModel().getType() == 1)//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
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
}
