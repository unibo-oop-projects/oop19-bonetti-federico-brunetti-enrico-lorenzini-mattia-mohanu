package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.HellShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.HellShootingMiniBossView;

/**
 * HellShootingMiniBossController class
 * 
 */
public class HellShootingMiniBossController extends HellShootingEnemyController implements ShootingEnemiesAbilitiesController {
	
	//Attributes:
	private HellShootingMiniBossModel hellShootingMiniBossModel;
	private HellShootingMiniBossView hellShootingMiniBossView;

	//Constructors:
	/**
	 * Constructor
	 * 
	 * @param hellShootingMiniBossModel
	 * @param hellShootingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public HellShootingMiniBossController(HellShootingMiniBossModel hellShootingMiniBossModel, HellShootingMiniBossView hellShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellShootingMiniBossModel, hellShootingMiniBossView, dynamicObjectsInScene);
		this.hellShootingMiniBossModel = hellShootingMiniBossModel;
		this.hellShootingMiniBossView = hellShootingMiniBossView;
		this.hellShootingMiniBossView.hellMiniBossShootingLeft();
	}

	//Getters and setters:
	public HellShootingMiniBossView getHellShootingMiniBossView() {
		return hellShootingMiniBossView;
	}

	public void setHellShootingMiniBossView(HellShootingMiniBossView hellShootingMiniBossView) {
		this.hellShootingMiniBossView = hellShootingMiniBossView;
	}
	
	public HellShootingMiniBossModel getHellShootingMiniBossModel() {
		return hellShootingMiniBossModel;
	}

	public void setHellShootingMiniBossModel(HellShootingMiniBossModel hellShootingMiniBossModel) {
		this.hellShootingMiniBossModel = hellShootingMiniBossModel;
	}

	/**
	 * generate a Fireball that goes left or right depending on Lucifer positiom every 3 seconds
	 * 
	 * @param x
	 * 		  need to know Lucifer x position to know the tirection to fire on
	 * @param y
	 * 		  need to know Lucifer y position to know when to start firing
	 * 
	 */
	@Override
	public void fire(double x, double y) {
		if(this.hellShootingMiniBossModel.isAlive() && this.hellShootingMiniBossModel.isRanged() && y <= this.hellShootingMiniBossModel.getY() + 50) {
			if(this.getFireRate() == 0) {
				FireBallModel fireballModel;
				if(x <= this.hellShootingMiniBossModel.getX()) {
					this.hellShootingMiniBossView.hellMiniBossShootingLeft();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, getRLeft(), this.hellShootingMiniBossModel.getType(), -getDx(), getDy(), getFireballDamageOnContact());
					
				} else {
					this.hellShootingMiniBossView.hellMiniBossShootingRight();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, getRRight(), this.hellShootingMiniBossModel.getType(), getDx(), getDy(), getFireballDamageOnContact());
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
