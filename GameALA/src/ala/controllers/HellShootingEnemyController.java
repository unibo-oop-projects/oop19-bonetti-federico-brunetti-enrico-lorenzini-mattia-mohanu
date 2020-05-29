package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.HellShootingEnemyModel;
import ala.models.HellShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.HellShootingEnemyView;
import ala.views.HellShootingMiniBossView;

public class HellShootingEnemyController extends StandardEnemyController {
	
	private static final double R = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double FIREBALL_DAMAGE_ON_CONTACT = 5;

	private HellShootingEnemyModel hellShootingEnemyModel;
	private HellShootingEnemyView hellShootingEnemyView;
	
	private int fireRate;

	public HellShootingEnemyController(HellShootingEnemyModel hellShootingEnemyModel, HellShootingEnemyView hellShootingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellShootingEnemyModel, hellShootingEnemyView, dynamicObjectsInScene);
		this.hellShootingEnemyModel = hellShootingEnemyModel;
		this.hellShootingEnemyView = hellShootingEnemyView;
		this.fireRate = 0;
		this.hellShootingEnemyView.hellEnemyShooting();
	}
	
	public HellShootingEnemyController(HellShootingMiniBossModel hellShootingMiniBossModel, HellShootingMiniBossView hellShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellShootingMiniBossModel, hellShootingMiniBossView, dynamicObjectsInScene);
		this.fireRate = 0;
	}

	public void setFireRate(int fireRate) {
		this.fireRate = fireRate;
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
	
	public int getFireRate() {
		return fireRate;
	}

	public static double getFireballDamageOnContact() {
		return FIREBALL_DAMAGE_ON_CONTACT;
	}

	public HellShootingEnemyModel getHellShootingEnemyModel() {
		return hellShootingEnemyModel;
	}

	public HellShootingEnemyView getHellShootingEnemyView() {
		return hellShootingEnemyView;
	}

	public void setHellShootingEnemyModel(HellShootingEnemyModel hellShootingEnemyModel) {
		this.hellShootingEnemyModel = hellShootingEnemyModel;
	}

	public void setHellShootingEnemyView(HellShootingEnemyView hellShootingEnemyView) {
		this.hellShootingEnemyView = hellShootingEnemyView;
	}

	public void fire(double x, double y) {
		if(this.hellShootingEnemyModel.isAlive() && y <= this.hellShootingEnemyModel.getY()) {
			if(this.fireRate == 0) {
				FireBallModel fireballModel;
				if(x <= this.hellShootingEnemyModel.getX()) {
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R, this.hellShootingEnemyModel.getType(), -DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
					
				} else {
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R, this.hellShootingEnemyModel.getType(), DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
				}
				FireBallView fireballView = new FireBallView(this.getStandardEnemyView().getLayer(), fireballModel);
				getDynamicObjectsInScene().add(new FireBallController(fireballModel, fireballView));
			} else if(this.fireRate == 180) {
				this.fireRate = -1;
			} 
			this.fireRate++;
		}
	}
}

