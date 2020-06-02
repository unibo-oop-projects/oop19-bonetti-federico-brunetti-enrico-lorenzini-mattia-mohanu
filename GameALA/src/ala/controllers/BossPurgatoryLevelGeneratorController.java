package ala.controllers;

import java.util.Iterator;

import ala.models.BossPurgatoryLevelGeneratorModel;
import ala.models.CurrentLevelModel;
import ala.models.LuciferModel;
import ala.models.SoundModel;
import ala.views.BossPurgatoryLevelGeneratorView;
import ala.views.GameObjectView;
import javafx.animation.AnimationTimer;

public class BossPurgatoryLevelGeneratorController extends NormalPurgatoryLevelGeneratorController {
	private BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel;
	private BossPurgatoryLevelGeneratorView bossPurgatoryLevelGeneratorView;

	private CainoController cainoController;
	
	public BossPurgatoryLevelGeneratorController(BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel, BossPurgatoryLevelGeneratorView bossPurgatoryLevelGeneratorView) {
		super(bossPurgatoryLevelGeneratorModel, bossPurgatoryLevelGeneratorView);

		this.bossPurgatoryLevelGeneratorModel = bossPurgatoryLevelGeneratorModel;
		this.bossPurgatoryLevelGeneratorView = bossPurgatoryLevelGeneratorView;

		this.cainoController = new CainoController(bossPurgatoryLevelGeneratorModel.getCainoModel(), bossPurgatoryLevelGeneratorView.getCainoView(), new AsteroidController(bossPurgatoryLevelGeneratorModel.getCainoModel().getAsteroidModel(), bossPurgatoryLevelGeneratorView.getCainoView().getAsteroidView()), getDynamicObjectsInScene());
		//getDynamicObjectsInScene().add(cainoController.getMoonController());
		getDynamicObjectsInScene().add(cainoController.getAsteroidController());
	}

	public BossPurgatoryLevelGeneratorView getBossPurgatoryLevelGeneratorView() {
		return bossPurgatoryLevelGeneratorView;
	}

	public BossPurgatoryLevelGeneratorModel getBossPurgatoryLevelGeneratorModel() {
		return bossPurgatoryLevelGeneratorModel;
	}
	
	public void createGameLoop() {
		this.bossPurgatoryLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
      	     
   	        @Override
   	        public void handle(long l) {
   			    // move GameObjects internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates lucifer and Cerbero internal and on screen position and variables:
   			    // get keyboard input for: horizontal and jump movements
   			    
   			    ((LuciferController)getLuciferBasicController()).moveLucifer(bossPurgatoryLevelGeneratorView.getInputManager().isMovingLeft(), bossPurgatoryLevelGeneratorView.getInputManager().isMovingRight(), bossPurgatoryLevelGeneratorView.getInputManager().isJumping());
   			    ((LuciferController)getLuciferBasicController()).getLuciferModel().jumpManager();
   			    ((LuciferController)getLuciferBasicController()).luciferAttack(getDynamicObjectsInScene(), bossPurgatoryLevelGeneratorView.getInputManager().isUsingMeleeAttack(), bossPurgatoryLevelGeneratorView.getInputManager().isUsingRangedAttack(), bossPurgatoryLevelGeneratorView.getInputManager().isUsingFinalAttack());
   			    ((LuciferController)getLuciferBasicController()).exitLevel(bossPurgatoryLevelGeneratorView.getInputManager().isExitingLevel());
   			    ((LuciferController)getLuciferBasicController()).updateLuciferData();
   			    ((LuciferController)getLuciferBasicController()).getDynamicGameObjectModel().move();
   			    ((LuciferController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
		        
		        //Enemy fire test
		        enemiesAttack();
		        
   			    //Update the positions of all Michi components also of itself.
		        getCainoController().checkPosition();
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkCainoCollisions();
   				checkLuciferCollisions();
   				
   			     //Update and show debug info:
   				 bossPurgatoryLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossPurgatoryLevelGeneratorView.getDebugLabel().setText("FPS: " + bossPurgatoryLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getCainoController().getCainoModel().isAlive() || !getLuciferBasicController().getLuciferBasicModel().isAlive()) {
					 bossPurgatoryLevelGeneratorModel.setDeathAnimationCounter(bossPurgatoryLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 bossPurgatoryLevelGeneratorModel.getCainoModel().setHealth(0);
					 if( bossPurgatoryLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossPurgatoryLevelGeneratorModel.getGameLoop().stop();

						 if (getLuciferBasicController().getLuciferBasicModel().isAlive()) {
							 CurrentLevelModel.setCurrentLevel(4);
							 CurrentLevelModel.unlock();
						 }
						 SoundModel.menuMusic();
						 bossPurgatoryLevelGeneratorView.backToMenuScene();
					 }
				 }
   	         }
   	}); 
	        
		bossPurgatoryLevelGeneratorModel.getGameLoop().start();
	        
	}
	
	public void checkLuciferCollisions() {
	       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
	       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
	       while( iterOnAliveHittedObjects.hasNext()) {
		    //Search for collisions with static objects in scene.
	    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
			     if( getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
			    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferBasicController().getGameObjectModel().getType());
				    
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
				    	 if(dynamicObjectHitted.getGameObjectModel().getType() != 8)//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
					    	{
				    		 	 //The alive object get damage
				    		     getLuciferBasicController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
				    		     //The dynamic object is deleted
					    		 iterOnDynamicObjects.remove();
					    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
					    	}
				    	 else {//This will be Boss Attack if we don't find a way to guve the power of creation at the bosses.
				    		//The alive object get damage
				    		 getLuciferBasicController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
				    	 }
				 }
		    }
		    
		    //Search for collisions with static objects in scene.
		   Iterator<GameObjectView> iterOnStaticObjects = this.bossPurgatoryLevelGeneratorView.getStaticObjectsInSceneViews().iterator();
		   while(iterOnStaticObjects.hasNext()) {
		    	 GameObjectView staticObjectHitted = iterOnStaticObjects.next();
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
		    
		    //check the collisions with Lucifer:
		    //Search for collisions with static objects in scene.
		     if( getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(cainoController.getGameObjectModel().getHitBox()) && cainoController.getGameObjectAliveModel().isAlive()) { 
		    	 System.out.println(getLuciferBasicController().getGameObjectModel().getType() + "Is Hit by " + cainoController.getGameObjectModel().getType());
			    
		    	 getLuciferBasicController().gettingDamaged(cainoController.getGameObjectModel().getDamageOnContact());
		     }
	}
  
	//Collisions between Cerbero and Other In Scene entities:
	public void checkCainoCollisions() {
	    //check the collisions with Lucifer:
		    //Search for collisions with static objects in scene.
		     if( cainoController.getGameObjectModel().getHitBox().checkCollision(getLuciferBasicController().getGameObjectModel().getHitBox()) && getLuciferBasicController().getGameObjectAliveModel().isAlive()) { 
		    	 cainoController.gettingDamaged(getLuciferBasicController().getGameObjectModel().getDamageOnContact());
		     }
			    	 
		   //menage the collsionos between 2 attacks.
		   //Search for collisions with dynamic objects in scene.
		   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
		   while(iterOnDynamicObjects.hasNext()) {
			    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
		    	if( cainoController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && cainoController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer() && dynamicObjectHitted.getGameObjectModel().getType() != 8) {
				    	 //The alive object get damage
				    	 cainoController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
				    	 //The dynamic object is deleted
					     iterOnDynamicObjects.remove();
					     dynamicObjectHitted.getGameObjectView().removeFromLayer();
      			}
		   }
	}

	//Getters:
	public CainoController getCainoController() {
		return cainoController;
	}
}
