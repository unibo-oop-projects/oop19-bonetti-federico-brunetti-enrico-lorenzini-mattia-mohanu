package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.PurgatoryShootingMiniBossView;

public class PurgatoryShootingMiniBossController extends PurgatoryShootingEnemyController {

	private PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel;
	private PurgatoryShootingMiniBossView purgatoryShootingMiniBossView;

	public PurgatoryShootingMiniBossController(PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel, PurgatoryShootingMiniBossView purgatoryShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryShootingMiniBossModel, purgatoryShootingMiniBossView, dynamicObjectsInScene);
		this.purgatoryShootingMiniBossModel = purgatoryShootingMiniBossModel;
		this.purgatoryShootingMiniBossView = purgatoryShootingMiniBossView;
		this.purgatoryShootingMiniBossView.purgatoryMiniBossShooting();
	}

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

	public void fire(double x, double y) {
		if(this.purgatoryShootingMiniBossModel.isAlive() && y <= this.purgatoryShootingMiniBossModel.getY()) {
			if(this.getFireRate() == 0) {
				FireBallModel fireballModel;
				if(x <= this.purgatoryShootingMiniBossModel.getX()) {
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, getR(), this.getPurgatoryShootingMiniBossModel().getType(), -getDx(), getDy(), getFireballDamageOnContact());
					
				} else {
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, getR(), this.getPurgatoryShootingMiniBossModel().getType(), getDx(), getDy(), getFireballDamageOnContact());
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
