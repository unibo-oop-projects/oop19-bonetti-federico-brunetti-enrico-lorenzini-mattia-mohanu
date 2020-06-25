package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.PurgatoryShootingMiniBossView;

/**
 * PurgatoryShootingMiniBossController class
 * 
 */
public class PurgatoryShootingMiniBossController extends PurgatoryShootingEnemyController implements ShootingEnemiesAbilitiesController {

	//Attributes:
	private PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel;
	private PurgatoryShootingMiniBossView purgatoryShootingMiniBossView;

	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param purgatoryShootingMiniBossyModel
	 * @param purgatoryShootingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public PurgatoryShootingMiniBossController(PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel, PurgatoryShootingMiniBossView purgatoryShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryShootingMiniBossModel, purgatoryShootingMiniBossView, dynamicObjectsInScene);
		this.purgatoryShootingMiniBossModel = purgatoryShootingMiniBossModel;
		this.purgatoryShootingMiniBossView = purgatoryShootingMiniBossView;
		this.purgatoryShootingMiniBossView.purgatoryMiniBossShootingLeft();
	}

	//Getters and setters:
	public PurgatoryShootingMiniBossModel getPurgatoryShootingMiniBossModel() {
		return purgatoryShootingMiniBossModel;
	}

	public PurgatoryShootingMiniBossView getPurgatoryShootingMiniBossView() {
		return purgatoryShootingMiniBossView;
	}

	public void setPurgatoryShootingMiniBossModel(PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel) {
		this.purgatoryShootingMiniBossModel = purgatoryShootingMiniBossModel;
	}

	public void setPurgatoryShootingMiniBossView(PurgatoryShootingMiniBossView purgatoryShootingMiniBossView) {
		this.purgatoryShootingMiniBossView = purgatoryShootingMiniBossView;
	}

	/**
	 * Method that makes purgatory shooting miniboss fire against Lucifer
	 *
	 * @param x
	 * 		  need to know Lucifer x position to fire on it
	 * @param y
	 * 		  need to know Lucifer y position to fire on it
	 * 
	 */
	@Override
	public void fire(double x, double y) {
		if(this.purgatoryShootingMiniBossModel.isAlive() && this.purgatoryShootingMiniBossModel.isRanged() && y <= this.purgatoryShootingMiniBossModel.getY() + 50) {
			if(this.getFireRate() == 0) {
				FireBallModel fireballModel;
				if(x <= this.purgatoryShootingMiniBossModel.getX()) {
					this.purgatoryShootingMiniBossView.purgatoryMiniBossShootingLeft();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, getRLeft(), this.purgatoryShootingMiniBossModel.getType(), -getDx(), getDy(), getFireballDamageOnContact());
					
				} else {
					this.purgatoryShootingMiniBossView.purgatoryMiniBossShootingRight();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, getRRight(), this.purgatoryShootingMiniBossModel.getType(), getDx(), getDy(), getFireballDamageOnContact());
				}
				FireBallView fireballView = new FireBallView(this.getStandardEnemyView().getLayer(), fireballModel);
				getDynamicObjectsInScene().add(new FireBallController(fireballModel, fireballView));
			} else if(this.getFireRate() == 180) {
				this.setFireRate(-1);
			} 
			this.setFireRate(this.getFireRate() + 1);
		}
	}
}
