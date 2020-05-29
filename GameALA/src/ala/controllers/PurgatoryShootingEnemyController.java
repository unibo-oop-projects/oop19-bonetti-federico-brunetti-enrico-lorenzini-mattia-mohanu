package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.PurgatoryShootingEnemyModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.PurgatoryShootingEnemyView;
import ala.views.PurgatoryShootingMiniBossView;

public class PurgatoryShootingEnemyController extends StandardEnemyController {

	private static final double R = 0;
	private static final double DX = 2.5;
	private static final double DY = 0;
	private static final double FIREBALL_DAMAGE_ON_CONTACT = 10;

	private PurgatoryShootingEnemyModel purgatoryShootingEnemyModel;
	private PurgatoryShootingEnemyView purgatoryShootingEnemyView;
	
	private int fireRate;

	public PurgatoryShootingEnemyController(PurgatoryShootingEnemyModel purgatoryShootingEnemyModel, PurgatoryShootingEnemyView purgatoryShootingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryShootingEnemyModel, purgatoryShootingEnemyView, dynamicObjectsInScene);
		this.purgatoryShootingEnemyModel = purgatoryShootingEnemyModel;
		this.purgatoryShootingEnemyView = purgatoryShootingEnemyView;
		this.fireRate = 0;
		this.purgatoryShootingEnemyView.purgatoryEnemyShooting();
	}
	
	public PurgatoryShootingEnemyController(PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel, PurgatoryShootingMiniBossView purgatoryShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryShootingMiniBossModel, purgatoryShootingMiniBossView, dynamicObjectsInScene);
		this.fireRate = 0;
	}
	
	public static double getR() {
		return R;
	}

	public static double getDx() {
		return DX;
	}

	public static double getDy() {
		return DY;
	}

	public static double getFireballDamageOnContact() {
		return FIREBALL_DAMAGE_ON_CONTACT;
	}

	public PurgatoryShootingEnemyModel getPurgatoryShootingEnemyModel() {
		return purgatoryShootingEnemyModel;
	}

	public PurgatoryShootingEnemyView getPurgatoryShootingEnemyView() {
		return purgatoryShootingEnemyView;
	}

	public int getFireRate() {
		return fireRate;
	}

	public void setPurgatoryShootingEnemyModel(PurgatoryShootingEnemyModel purgatoryShootingEnemyModel) {
		this.purgatoryShootingEnemyModel = purgatoryShootingEnemyModel;
	}

	public void setPurgatoryShootingEnemyView(PurgatoryShootingEnemyView purgatoryShootingEnemyView) {
		this.purgatoryShootingEnemyView = purgatoryShootingEnemyView;
	}

	public void setFireRate(int fireRate) {
		this.fireRate = fireRate;
	}

	public void fire(double x, double y) {
		if(this.purgatoryShootingEnemyModel.isAlive()) {
			if(this.fireRate == 0) {
				FireBallModel fireballModel ;
				if(x <= this.purgatoryShootingEnemyModel.getX()) {
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R, this.purgatoryShootingEnemyModel.getType(), -DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
					
				} else {
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R, this.purgatoryShootingEnemyModel.getType(), DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
				}
				FireBallView fireballView = new FireBallView(this.getStandardEnemyView().getLayer(), fireballModel);
				getDynamicObjectsInScene().add(new FireBallController(fireballModel, fireballView));
			} else if(this.fireRate == 120) {
				this.fireRate = -1;
			} 
			this.fireRate++;
		}
	}
}

