package ala.controllers;

import java.util.List;

import ala.models.ParadiseWalkingEnemyModel;
import ala.models.ParadiseWalkingMiniBossModel;
import ala.views.ParadiseWalkingEnemyView;
import ala.views.ParadiseWalkingMiniBossView;

/**
 * ParadiseWalkingEnemyController class
 * 
 */
public class ParadiseWalkingEnemyController extends StandardEnemyController implements ParadiseWalkingEnemiesAbilitiesController {
	
	//Attributes:
	private ParadiseWalkingEnemyModel paradiseWalkingEnemyModel;
	private ParadiseWalkingEnemyView paradiseWalkingEnemyView;
	
	private int counter;
	private double tempDx;
		
	//Constructors:
	/**
	 * Constructor 1
	 * 
	 * @param paradiseWalkingEnemyModel
	 * @param paradiseWalkingEnemyView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public ParadiseWalkingEnemyController(ParadiseWalkingEnemyModel paradiseWalkingEnemyModel, ParadiseWalkingEnemyView paradiseWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseWalkingEnemyModel, paradiseWalkingEnemyView, dynamicObjectsInScene);
		this.paradiseWalkingEnemyModel = paradiseWalkingEnemyModel;
		this.paradiseWalkingEnemyView = paradiseWalkingEnemyView;
		this.paradiseWalkingEnemyView.archangelWalk();
		this.counter = 0;
		this.tempDx = 0;
	}
	
	/**
	 * Constructor 2
	 * 
	 * @param paradiseWalkingMiniBossModel
	 * @param paradiseWalkingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public ParadiseWalkingEnemyController(ParadiseWalkingMiniBossModel paradiseWalkingMiniBossModel, ParadiseWalkingMiniBossView paradiseWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseWalkingMiniBossModel, paradiseWalkingMiniBossView, dynamicObjectsInScene);
	}
	
	/**
	 * Method that makes paradise enemies attack when Lucifer enter in his range 
	 * 
	 */
	@Override
	public void walkingEnemyAttack() {
		if(this.paradiseWalkingEnemyModel.isAlive() && this.paradiseWalkingEnemyModel.isRanged()) {
			if(this.paradiseWalkingEnemyModel.isAttacking()) {
				if(this.counter == 0) {
					this.paradiseWalkingEnemyView.archangelAttack();
					this.tempDx = this.paradiseWalkingEnemyModel.getDx();
					this.paradiseWalkingEnemyModel.setDx(0);
				}
				this.counter++;
				if(this.counter == 60) {
					this.paradiseWalkingEnemyModel.setAttacking(false);
					this.counter = 0;
					this.paradiseWalkingEnemyModel.setDx(tempDx);
					this.paradiseWalkingEnemyView.archangelWalk();
				}
			}
		}
	}

	//Getters and setters:
	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}

	public double getTempDx() {
		return tempDx;
	}

	public void setTempDx(double tempDx) {
		this.tempDx = tempDx;
	}

	public ParadiseWalkingEnemyModel getParadiseWalkingEnemyModel() {
		return paradiseWalkingEnemyModel;
	}

	public ParadiseWalkingEnemyView getParadiseWalkingEnemyView() {
		return paradiseWalkingEnemyView;
	}

	public void setParadiseWalkingEnemyModel(ParadiseWalkingEnemyModel paradiseWalkingEnemyModel) {
		this.paradiseWalkingEnemyModel = paradiseWalkingEnemyModel;
	}

	public void setParadiseWalkingEnemyView(ParadiseWalkingEnemyView paradiseWalkingEnemyView) {
		this.paradiseWalkingEnemyView = paradiseWalkingEnemyView;
	}
	
}