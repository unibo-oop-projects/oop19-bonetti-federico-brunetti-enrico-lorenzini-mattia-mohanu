package ala.controllers;

import java.util.Iterator;

import ala.models.BossParadiseLevelGeneratorModel;
import ala.models.LuciferModel;
import ala.models.SoundModel;
import ala.views.BossParadiseLevelGeneratorView;
import ala.views.GameObjectView;
import javafx.animation.AnimationTimer;

public class BossParadiseLevelGeneratorController extends NormalParadiseLevelGeneratorController {
	//Attributes:
	private BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel;
	private BossParadiseLevelGeneratorView bossParadiseLevelGeneratorView;

	private MicheleController micheleController;
	
	//Constructor:
	public BossParadiseLevelGeneratorController(BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel, BossParadiseLevelGeneratorView bossParadiseLevelGeneratorView) {
		super(bossParadiseLevelGeneratorModel, bossParadiseLevelGeneratorView);

		this.bossParadiseLevelGeneratorModel = bossParadiseLevelGeneratorModel;
		this.bossParadiseLevelGeneratorView = bossParadiseLevelGeneratorView;
		
		this.micheleController = new MicheleController(bossParadiseLevelGeneratorModel.getMicheleModel(), bossParadiseLevelGeneratorView.getMicheleView(), this.getDynamicObjectsInScene());

		this.getDynamicObjectsInScene().add(micheleController.getLightBallController());
		this.getLuciferBasicController().getLuciferBasicModel().setDy(0);
	}
	
    //Getters & Setters:
	public MicheleController getMicheleController() {
		return micheleController;
	}
	

	//Methods:
	public void createGameLoop() {
		this.bossParadiseLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
      	     
   	        @Override
   	        public void handle(long l) {
   			    // move GameObjects internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates lucifer and Cerbero internal and on screen position and variables:
   			    // get keyboard input for: horizontal and jump movements
   	        	((LuciferFlyController)getLuciferBasicController()).luciferMoveFly(bossParadiseLevelGeneratorView.getInputManager().isMovingLeft(), bossParadiseLevelGeneratorView.getInputManager().isMovingRight());
   	        	((LuciferFlyController)getLuciferBasicController()).luciferAttackFly(getDynamicObjectsInScene(), bossParadiseLevelGeneratorView.getInputManager().isUsingMeleeAttack(), bossParadiseLevelGeneratorView.getInputManager().isUsingRangedAttack(), bossParadiseLevelGeneratorView.getInputManager().isUsingFinalAttack());
//   	        	((LuciferController)getLuciferBasicController()).exitLevel(bossParadiseLevelGeneratorView.getInputManager().isExitingLevel());
   	        	((LuciferFlyController)getLuciferBasicController()).updateLuciferData();
   	        	((LuciferFlyController)getLuciferBasicController()).getDynamicGameObjectModel().move();
   	        	((LuciferFlyController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
		        
		        //Enemy fire test
		        enemiesAttack();
		        
   			    //Update the positions of all Michi components also of itself.
		        getMicheleController().checkPosition();
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkMicheleCollisions();
   				checkLuciferCollisions();
   				
   			     //Update and show debug info:
   				 bossParadiseLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossParadiseLevelGeneratorView.getDebugLabel().setText("FPS: " + bossParadiseLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getMicheleController().getMicheleModel().isAlive() || !getLuciferBasicController().getLuciferBasicModel().isAlive()) {
					 bossParadiseLevelGeneratorModel.setDeathAnimationCounter(bossParadiseLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 if( bossParadiseLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossParadiseLevelGeneratorModel.getMicheleModel().setHealth(0);
						 bossParadiseLevelGeneratorModel.getGameLoop().stop();
						 SoundModel.menuMusic();
						 bossParadiseLevelGeneratorView.backToMenuScene();
						 
						 
					 }
				 }
   	         }
   	        
   	});
	        
		bossParadiseLevelGeneratorModel.getGameLoop().start();
	        
	}
	
	//Collisions between Cerbero and Other In Scene entities:
	public void checkMicheleCollisions() {
		       //check the collisions with Lucifer:
			    //Search for collisions with static objects in scene.
			     if( micheleController.getGameObjectModel().getHitBox().checkCollision(getLuciferBasicController().getGameObjectModel().getHitBox()) && getLuciferBasicController().getGameObjectAliveModel().isAlive()) { 
			    	 System.out.println(getLuciferBasicController().getGameObjectModel().getType() + "Is Hit by " + micheleController.getGameObjectModel().getType());
				    
			    	 micheleController.gettingDamaged(getLuciferBasicController().getGameObjectModel().getDamageOnContact());
			     }
				    	 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( micheleController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && micheleController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer() && dynamicObjectHitted.getGameObjectModel().getType() != 8){
					    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + micheleController.getGameObjectModel().getType());
					    	 //alive object get damage
					    	 micheleController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    	 //The dynamic object is deleted
						     iterOnDynamicObjects.remove();
						     dynamicObjectHitted.getGameObjectView().removeFromLayer();
					 }
					    	 
					     
			    }
	     }
	
	    //Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects and Bosses:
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
					   Iterator<GameObjectView> iterOnStaticObjects = this.bossParadiseLevelGeneratorView.getStaticObjectsInSceneViews().iterator();
					   while(iterOnStaticObjects.hasNext()) {
					    	 GameObjectView staticObjectHitted = iterOnStaticObjects.next();
						     if( getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
						    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferBasicController().getGameObjectModel().getType());
						    	 if(staticObjectHitted.getGameObjectModel().getType() == 1)//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	//block lucifer Y if he is on a new platform.
										if(getLuciferBasicController().getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
											getLuciferBasicController().getLuciferBasicModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
							    		 }
							    	}
						     }
					    }
					    
					    //check the collisions with Lucifer:
					    //Search for collisions with static objects in scene.
					     if( getLuciferBasicController().getGameObjectModel().getHitBox().checkCollision(micheleController.getGameObjectModel().getHitBox()) && micheleController.getGameObjectAliveModel().isAlive()) { 
					    	 System.out.println(getLuciferBasicController().getGameObjectModel().getType() + "Is Hit by " + micheleController.getGameObjectModel().getType());
						    
					    	 getLuciferBasicController().gettingDamaged(micheleController.getGameObjectModel().getDamageOnContact());
					     }
		}

	
}
