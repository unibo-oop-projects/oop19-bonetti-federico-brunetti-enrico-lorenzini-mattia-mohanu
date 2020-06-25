package ala.controllers;

import java.util.List;

import ala.models.ParadiseWalkingMiniBossModel;
import ala.views.ParadiseWalkingMiniBossView;

/**
 * ParadiseWalkingMiniBossController class
 * 
 */
public class ParadiseWalkingMiniBossController extends ParadiseWalkingEnemyController implements ParadiseWalkingEnemiesAbilitiesController {

	//Attributes:
	private ParadiseWalkingMiniBossModel paradiseWalkingMiniBossModel;
	private ParadiseWalkingMiniBossView paradiseWalkingMiniBossView;
	
	//Constructors:
	/**
	 * Constructor
	 * 
	 * @param paradiseWalkingMiniBossModel
	 * @param paradiseWalkingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public ParadiseWalkingMiniBossController(ParadiseWalkingMiniBossModel paradiseWalkingMiniBossModel, ParadiseWalkingMiniBossView paradiseWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseWalkingMiniBossModel, paradiseWalkingMiniBossView, dynamicObjectsInScene);
		this.paradiseWalkingMiniBossModel = paradiseWalkingMiniBossModel;
		this.paradiseWalkingMiniBossView = paradiseWalkingMiniBossView;
		this.paradiseWalkingMiniBossView.paradiseMiniBossWalking();
	}

	//Getters and setters:
	public ParadiseWalkingMiniBossView getParadiseWalkingMiniBossView() {
		return paradiseWalkingMiniBossView;
	}

	public void setParadiseWalkingMiniBossView(ParadiseWalkingMiniBossView paradiseWalkingMiniBossView) {
		this.paradiseWalkingMiniBossView = paradiseWalkingMiniBossView;
	}
	
	public ParadiseWalkingMiniBossModel getParadiseWalkingMiniBossModel() {
		return paradiseWalkingMiniBossModel;
	}

	public void setParadiseWalkingMiniBossModel(ParadiseWalkingMiniBossModel paradiseWalkingMiniBossModel) {
		this.paradiseWalkingMiniBossModel = paradiseWalkingMiniBossModel;
	}

	/**
	 * Method that makes paradise miniboss attack when Lucifer enter in his range 
	 * 
	 */
	public void walkingEnemyAttack() {
		if(this.paradiseWalkingMiniBossModel.isAlive() && this.paradiseWalkingMiniBossModel.isRanged()) {
			if(this.paradiseWalkingMiniBossModel.isAttacking()) {
				if(this.getCounter() == 0) {
					this.paradiseWalkingMiniBossView.paradiseMiniBossAttack();
					this.setTempDx(this.paradiseWalkingMiniBossModel.getDx());
					this.paradiseWalkingMiniBossModel.setDx(0);
				}
				this.setCounter(this.getCounter() + 1);
				if(this.getCounter() == 60) {
					this.paradiseWalkingMiniBossModel.setAttacking(false);
					this.setCounter(0);
					this.paradiseWalkingMiniBossModel.setDx(this.getTempDx());
					this.paradiseWalkingMiniBossView.paradiseMiniBossWalking();
				}
			}
		}
	}
	
}

