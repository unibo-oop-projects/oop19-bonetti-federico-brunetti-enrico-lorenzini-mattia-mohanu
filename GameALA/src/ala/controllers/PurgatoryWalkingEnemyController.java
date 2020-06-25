package ala.controllers;

import java.util.List;

import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import ala.models.StandardEnemyModel;
import ala.views.PurgatoryWalkingEnemyView;
import ala.views.PurgatoryWalkingMiniBossView;

/**
 * PurgatoryWalkingEnemyController class
 * 
 */
public class PurgatoryWalkingEnemyController extends StandardEnemyController implements WalkingEnemiesAbilitiesController {

	//Attributes:
	private PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel;
	private PurgatoryWalkingEnemyView purgatoryWalkingEnemyView;
	
	//Constructors:
	/**
	 * Constructor
	 * 
	 * @param purgatoryWalkingEnemyModel
	 * @param purgatoryWalkingEnemyView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public PurgatoryWalkingEnemyController(PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel, PurgatoryWalkingEnemyView purgatoryWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingEnemyModel, purgatoryWalkingEnemyView, dynamicObjectsInScene);
		this.purgatoryWalkingEnemyModel = purgatoryWalkingEnemyModel;
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
		this.purgatoryWalkingEnemyView.purgatoryEnemyWalkingRight();
	}
	
	/**
	 * Constructor 2
	 * 
	 * @param purgatoryWalkingMiniBossModel
	 * @param purgatoryWalkingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public PurgatoryWalkingEnemyController(PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel, PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingMiniBossModel, purgatoryWalkingMiniBossView, dynamicObjectsInScene);
	}
	
	/**
	 * make the purgatory enemy move left and right to walk on a platform
	 * 
	 */
	@Override
	public void moveEnemy() {
		if(this.purgatoryWalkingEnemyModel.isAlive()) {
			if(this.purgatoryWalkingEnemyModel.getDx() < 0) {
				this.purgatoryWalkingEnemyModel.setCurrentPosition(this.purgatoryWalkingEnemyModel.getCurrentPosition() - 1);
				if(this.purgatoryWalkingEnemyModel.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
					this.purgatoryWalkingEnemyModel.setDx(-this.purgatoryWalkingEnemyModel.getDx());
					this.purgatoryWalkingEnemyView.purgatoryEnemyWalkingRight();
				}
			} 
			else if(this.purgatoryWalkingEnemyModel.getDx() > 0) {
				this.purgatoryWalkingEnemyModel.setCurrentPosition(this.purgatoryWalkingEnemyModel.getCurrentPosition() + 1);
				if(this.purgatoryWalkingEnemyModel.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
					this.purgatoryWalkingEnemyModel.setDx(-this.purgatoryWalkingEnemyModel.getDx());
					this.purgatoryWalkingEnemyView.purgatoryEnemyWalkingLeft();
				}
			}
		}
	}

	//Getters and setters:
	public PurgatoryWalkingEnemyView getPurgatoryWalkingEnemyView() {
		return purgatoryWalkingEnemyView;
	}

	public void setPurgatoryWalkingEnemyView(PurgatoryWalkingEnemyView purgatoryWalkingEnemyView) {
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
	}
	
}

