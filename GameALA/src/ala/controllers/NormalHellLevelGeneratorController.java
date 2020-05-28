package ala.controllers;

import java.util.Iterator;

import ala.models.CurrentLevelModel;
import ala.models.LuciferModel;
import ala.models.NormalHellLevelGeneratorModel;
import ala.views.NormalHellLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class NormalHellLevelGeneratorController extends LevelGeneratorPatternController{
	//Attributes:
	NormalHellLevelGeneratorModel normalHellLevelGeneratorModel;
	NormalHellLevelGeneratorView normalHellLevelGeneratorView;
	
    public NormalHellLevelGeneratorController(NormalHellLevelGeneratorModel normalHellLevelGeneratorModel, NormalHellLevelGeneratorView normalHellLevelGeneratorView) {
    	super(normalHellLevelGeneratorModel, normalHellLevelGeneratorView);
    	
    	this.normalHellLevelGeneratorModel = normalHellLevelGeneratorModel;
    	this.normalHellLevelGeneratorView = normalHellLevelGeneratorView;
    }
    
    //Getters&Setters:
	public NormalHellLevelGeneratorModel getNormalHellLevelGeneratorModel() {
		return normalHellLevelGeneratorModel;
	}

	public NormalHellLevelGeneratorView getNormalHellLevelGeneratorView() {
		return normalHellLevelGeneratorView;
	}

    
	//Methods:
	public void createGameLoop(CurrentLevelModel level) {
		this.normalHellLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
     	     
   	        @Override
   	        public void handle(long l) {
		    // move GameObjects internally and on Screen
		    moveObjectsInScene();
		    
		    //Updates lucifer and Cerbero internal and on screen position and variables:
		    // get keyboard input for: horizontal and jump movements
		    
        	((LuciferController)getLuciferBasicController()).moveLucifer( normalHellLevelGeneratorView.getInputManager().isMovingLeft(), normalHellLevelGeneratorView.getInputManager().isMovingRight(), normalHellLevelGeneratorView.getInputManager().isJumping());
        	((LuciferController)getLuciferBasicController()).getLuciferModel().jumpManager();
        	((LuciferController)getLuciferBasicController()).luciferAttack(getDynamicObjectsInScene(), normalHellLevelGeneratorView.getInputManager().isUsingMeleeAttack(), normalHellLevelGeneratorView.getInputManager().isUsingRangedAttack(), normalHellLevelGeneratorView.getInputManager().isUsingFinalAttack());
        	((LuciferController)getLuciferBasicController()).updateLuciferData();
        	((LuciferController)getLuciferBasicController()).getDynamicGameObjectModel().move();
        	((LuciferController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
	        
	        //Enemy fire test
	        enemiesAttack();
	        
			// check GameObjects visibility
			// remove every GameObjects that's not visible anymore
			removeGameObjectsIfNotVisible();
			   
			//Check collisions between all the objects into objectInScene list.
			checkAliveObjectInSceneCollisions();
			checkLuciferCollisions();
			
		     //Update and show debug info:
			 normalHellLevelGeneratorModel.getDebugInformations().calculateFPS();
			 normalHellLevelGeneratorView.getDebugLabel().setText("FPS: " + normalHellLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
               
			 //unlock next level if Lucifer arrive at the top
			 if(((LuciferController)getLuciferBasicController()).getLuciferModel().getX() == normalHellLevelGeneratorView.getLUCIFER_LAYER().getLayoutY()-200) {
				 level.setCurrentLevel(level.getCurrentLevel()+1);

				 if(getLuciferBasicController().getLuciferBasicModel().getY() == normalHellLevelGeneratorView.getLUCIFER_LAYER().getLayoutY()+200) {
				     normalHellLevelGeneratorModel.getGameLoop().stop();
				     normalHellLevelGeneratorView.backToMenuScene();
				     level.setCurrentLevel(1);
				     level.unlock();
				 }
			 }
			 
			 if(!((LuciferController)getLuciferBasicController()).getLuciferModel().isAlive()) {
				 normalHellLevelGeneratorModel.setDeathAnimationCounter(normalHellLevelGeneratorModel.getDeathAnimationCounter() + 1);
				 if( normalHellLevelGeneratorModel.getDeathAnimationCounter() == 120) {
					 normalHellLevelGeneratorModel.getGameLoop().stop();
					 normalHellLevelGeneratorView.backToMenuScene();
				 }
			 }
         }
   	        
   	});
	        
		normalHellLevelGeneratorModel.getGameLoop().start();
	}
	
	//The following methods are used in the CreateGameLoop method.
	public void moveObjectsInScene() {
        // move attacks GameObjects internally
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
		    	((HellShootingEnemyController)gameObjectAliveController).getStandardEnemyModel().moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 3) {
		    	((HellWalkingEnemyController)gameObjectAliveController).getStandardEnemyModel().moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 6) {
		    	((HellShootingMiniBossController)gameObjectAliveController).getStandardEnemyModel().moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 5) {
		    	((HellWalkingMiniBossController)gameObjectAliveController).getStandardEnemyModel().moveEnemy();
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
		    	((HellShootingEnemyController)gameObjectAliveController).fire(getLuciferBasicController().getLuciferBasicModel().getX(), getLuciferBasicController().getLuciferBasicModel().getY() );
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 3) {
		    	((HellWalkingEnemyController)gameObjectAliveController).walkingEnemyAttack();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 6) {
		    	((HellShootingMiniBossController)gameObjectAliveController).fire(getLuciferBasicController().getLuciferBasicModel().getX(), getLuciferBasicController().getLuciferBasicModel().getY() );
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 5) {
		    	((HellWalkingMiniBossController)gameObjectAliveController).walkingEnemyAttack();
		    }
		}
	}
	
	public void removeGameObjectsIfNotVisible() {
		Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
		   while( iterOnDynamicObjects.hasNext()) {

			 DynamicGameObjectController dynamicGameObjectController = iterOnDynamicObjects.next();

			 // check lower screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getY() > this.normalHellLevelGeneratorView.getGameLevelScene().getHeight() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (dynamicGameObjectController.getGameObjectModel().getY() + dynamicGameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0  && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				 dynamicGameObjectController.getGameObjectView().removeFromLayer();
				 iterOnDynamicObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( dynamicGameObjectController.getGameObjectModel().getX() > this.normalHellLevelGeneratorView.getGameLevelScene().getWidth() && dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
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
			 if( gameObjectController.getGameObjectModel().getY() > this.normalHellLevelGeneratorView.getGameLevelScene().getHeight()) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }
			 
			 // check upper screen bounds
			 if( (gameObjectController.getGameObjectModel().getY() + gameObjectController.getGameObjectView().getImageView().getImage().getHeight()) < 0) {
			  gameObjectController.getGameObjectView().removeFromLayer();
			  iterOnStaticObjects.remove();
			 }
			 
			 // check right screen bounds
			 if( gameObjectController.getGameObjectModel().getX() > this.normalHellLevelGeneratorView.getGameLevelScene().getWidth()) {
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
						     if( ((LuciferController)getLuciferBasicController()).getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
							     if(aliveCharacterHitted.getGameObjectAliveModel().getType() == 3) {
							    	 ((ParadiseWalkingEnemyController)aliveCharacterHitted).setAttack(true);
							     }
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
