package ala.controllers;

import java.util.List;

import ala.models.HellWalkingMiniBossModel;
import ala.models.StandardEnemyModel;
import ala.views.HellWalkingMiniBossView;

/**
 * HellWalkingMiniBossController class
 * 
 */
public class HellWalkingMiniBossController extends HellWalkingEnemyController implements WalkingEnemiesAbilitiesController {

	//Attributes:
	private HellWalkingMiniBossModel hellWalkingMiniBossModel;
	private HellWalkingMiniBossView hellWalkingMiniBossView;
	
	//Constructors:
	/**
	 * Constructor 
	 * 
	 * @param hellWalkingMiniBossModel
	 * @param hellWalkingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public HellWalkingMiniBossController(HellWalkingMiniBossModel hellWalkingMiniBossModel, HellWalkingMiniBossView hellWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellWalkingMiniBossModel, hellWalkingMiniBossView, dynamicObjectsInScene);
		this.hellWalkingMiniBossModel = hellWalkingMiniBossModel;
		this.hellWalkingMiniBossView = hellWalkingMiniBossView;
		this.hellWalkingMiniBossView.hellMiniBossWalkingRight();
	}

	public HellWalkingMiniBossView getHellWalkingMiniBossView() {
		return hellWalkingMiniBossView;
	}

	public void setHellWalkingMiniBossView(HellWalkingMiniBossView hellWalkingMiniBossView) {
		this.hellWalkingMiniBossView = hellWalkingMiniBossView;
	}
	
	/**
	 * make the enemy move left and right to walk on a platform
	 * 
	 */
	@Override
	public void moveEnemy() {
		if(this.hellWalkingMiniBossModel.isAlive()) {
			if(this.hellWalkingMiniBossModel.getDx() < 0) {
				this.hellWalkingMiniBossModel.setCurrentPosition(this.hellWalkingMiniBossModel.getCurrentPosition() - 1);
				if(this.hellWalkingMiniBossModel.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
					this.hellWalkingMiniBossModel.setDx(-this.hellWalkingMiniBossModel.getDx());
					this.hellWalkingMiniBossView.hellMiniBossWalkingRight();
				}
			} 
			else if(this.hellWalkingMiniBossModel.getDx() > 0) {
				this.hellWalkingMiniBossModel.setCurrentPosition(this.hellWalkingMiniBossModel.getCurrentPosition() + 1);
				if(this.hellWalkingMiniBossModel.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
					this.hellWalkingMiniBossModel.setDx(-this.hellWalkingMiniBossModel.getDx());
					this.hellWalkingMiniBossView.hellMiniBossWalkingLeft();
				}
			}
		}
	}

}
