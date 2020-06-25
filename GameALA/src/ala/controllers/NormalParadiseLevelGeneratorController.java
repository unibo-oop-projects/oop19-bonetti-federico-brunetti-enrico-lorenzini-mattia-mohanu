package ala.controllers;

import java.util.Iterator;

import ala.models.CurrentLevelModel;
import ala.models.NormalParadiseLevelGeneratorModel;
import ala.models.SoundModel;
import ala.views.DisplayManagerView;
import ala.views.NormalParadiseLevelGeneratorView;
import javafx.animation.AnimationTimer;

/**
 * NormalParadiseLevelGeneratorController class
 * 
 */
public class NormalParadiseLevelGeneratorController extends LevelGeneratorPatternController implements NormalLevelGeneratorController {

	//Attributes:
	NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel;
	NormalParadiseLevelGeneratorView normalParadiseLevelGeneratorView;
	
  	private ParadiseShootingEnemyController shootingEnemyController;

  	/**
  	 * Constructor
  	 * 
  	 * @param normalParadiseLevelGeneratorModel
  	 * @param normalParadiseLevelGeneratorView
  	 * 
  	 */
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
	/**
	 * Create game loop
	 * 
	 */
	@Override
	public  void createGameLoop() {
		this.normalParadiseLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
     	     
   	        @Override
   	        public void handle(long l) {
		    // move GameObjects internally and on Screen
		    moveObjectsInScene();
		    
		    //Updates lucifer and Cerbero internal and on screen position and variables:
		    // get keyboard input for: horizontal and jump movements
		    
		    ((LuciferFlyController)getLuciferBasicController()).moveLucifer( normalParadiseLevelGeneratorView.getInputManager().isMovingLeft(), normalParadiseLevelGeneratorView.getInputManager().isMovingRight());
		    ((LuciferFlyController)getLuciferBasicController()).luciferAttack(getDynamicObjectsInScene(), normalParadiseLevelGeneratorView.getInputManager().isUsingMeleeAttack(), normalParadiseLevelGeneratorView.getInputManager().isUsingRangedAttack(), normalParadiseLevelGeneratorView.getInputManager().isUsingFinalAttack());
		    ((LuciferFlyController)getLuciferBasicController()).exitLevel(normalParadiseLevelGeneratorView.getInputManager().isExitingLevel());
		    ((LuciferFlyController)getLuciferBasicController()).updateLuciferData();
		    ((LuciferFlyController)getLuciferBasicController()).getDynamicGameObjectModel().move();
		    ((LuciferFlyController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
	        
			//Move Camera:
		    if(getLuciferBasicController().getLuciferBasicModel().getY() >= 720 - getLuciferBasicController().getLuciferBasicModel().getHeight()) {
		    	normalParadiseLevelGeneratorView.moveCamera(getLuciferBasicController().getLuciferBasicModel());
		    	normalParadiseLevelGeneratorView.getLuciferBasicView().getLuciferHealthView().getStatusBar().setLayoutY(getLuciferBasicController().getLuciferBasicModel().getY() + getLuciferBasicController().getLuciferBasicModel().getHeight());
	        	normalParadiseLevelGeneratorView.getLuciferBasicView().getLuciferStaminaView().getStatusBar().setLayoutY(getLuciferBasicController().getLuciferBasicModel().getY() + getLuciferBasicController().getLuciferBasicModel().getHeight() + 20);
	        	normalParadiseLevelGeneratorView.getLuciferBasicView().getLuciferFinalAttackBarView().getStatusBar().setLayoutY(getLuciferBasicController().getLuciferBasicModel().getY() + getLuciferBasicController().getLuciferBasicModel().getHeight() + 40);
		    }
        	
		    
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
				 DisplayManagerView.setMessage(true);
				 normalParadiseLevelGeneratorView.backToMenuScene();
				 SoundModel.menuMusic();
				 CurrentLevelModel.setCurrentLevel(5);
				 DisplayManagerView.unlock();
			 }
			 
			 if(!getLuciferBasicController().getLuciferBasicModel().isAlive()) {
				 normalParadiseLevelGeneratorModel.setDeathAnimationCounter(normalParadiseLevelGeneratorModel.getDeathAnimationCounter() + 1);
				 if( normalParadiseLevelGeneratorModel.getDeathAnimationCounter() == 120) {
					 normalParadiseLevelGeneratorModel.getGameLoop().stop();
					 DisplayManagerView.setMessage(false);
					 SoundModel.menuMusic();
					 normalParadiseLevelGeneratorView.backToMenuScene();
				 }
			 }
         }
   	        
   	});
	        
		normalParadiseLevelGeneratorModel.getGameLoop().start();
	}
	
	//The following methods are used in the CreateGameLoop method.
	/**
	 * Method used in the CreateGameLoop method that make paradise objects move
	 * 
	 */
	@Override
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
		for(StandardEnemyController standardEnemyController: getEnemyCharactersInScene()) {
			standardEnemyController.death();
			standardEnemyController.getStandardEnemyModel().checkRanged(this.getLuciferBasicController().getLuciferBasicModel().getY());
			if(standardEnemyController.getStandardEnemyModel().getType() == 4) {
		    	((ParadiseShootingEnemyController)standardEnemyController).getParadiseShootingEnemyModel().moveEnemy();
		    }
		    if(standardEnemyController.getStandardEnemyModel().getType() == 3) {
		    	((ParadiseWalkingEnemyController)standardEnemyController).getParadiseWalkingEnemyModel().moveEnemy();
		    }
		    if(standardEnemyController.getStandardEnemyModel().getType() == 6) {
		    	((ParadiseShootingMiniBossController)standardEnemyController).getParadiseShootingMiniBossModel().moveEnemy();
		    }
		    if(standardEnemyController.getStandardEnemyModel().getType() == 5) {
		    	((ParadiseWalkingMiniBossController)standardEnemyController).getParadiseWalkingMiniBossModel().moveEnemy();
		    }
		    standardEnemyController.getDynamicGameObjectModel().move();
		    
		    //Move Objects on screen:
		    standardEnemyController.getDynamicGameObjectView().getImageView().relocate( standardEnemyController.getGameObjectModel().getX(), standardEnemyController.getGameObjectModel().getY());
		}
	}
	
	/**
	 * Method used in the CreateGameLoop method that make paradise enemies attack
	 * 
	 */
	@Override
	public void enemiesAttack() {
		for(StandardEnemyController standardEnemyController: this.getEnemyCharactersInScene()) {
		    if(standardEnemyController.getDynamicGameObjectModel().getType() == 4) {
		    	((ParadiseShootingEnemyController)standardEnemyController).fire();
		    }
		    if(standardEnemyController.getDynamicGameObjectModel().getType() == 3) {
		    	((ParadiseWalkingEnemyController)standardEnemyController).walkingEnemyAttack();
		    }
		    if(standardEnemyController.getDynamicGameObjectModel().getType() == 5) {
		    	((ParadiseWalkingMiniBossController)standardEnemyController).walkingEnemyAttack();
		    }
		    if(standardEnemyController.getDynamicGameObjectModel().getType() == 6) {
		    	((ParadiseShootingMiniBossController)standardEnemyController).fire();
		    }
		}
	}
	
	/**
	 * check collisions between Lucifer and other enemies
	 * 
	 */
		public void checkLuciferCollisions() {
				       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
				       Iterator<StandardEnemyController> iterOnAliveHittedObjects = this.getEnemyCharactersInScene().iterator();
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
							     if( ((LuciferFlyController)getLuciferBasicController()).getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
								     ((LuciferFlyController)getLuciferBasicController()).gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
							     }
						    	 
					          }
				       }
					   //menage the collsionos between 2 attacks.
					   //Search for collisions with dynamic objects in scene.
					   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
					   while(iterOnDynamicObjects.hasNext()) {
						    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
					    	if( ((LuciferFlyController)getLuciferBasicController()).getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && ((LuciferFlyController)getLuciferBasicController()).getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
							    	 //The alive object get damage
							    	 ((LuciferFlyController)getLuciferBasicController()).gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
							    	 //The dynamic object is deleted
								     iterOnDynamicObjects.remove();
								     dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	
							}
							    	 
							     
					    }
					    
					  
		
		}
}
