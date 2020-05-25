package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.HellShootingEnemyModel;
import ala.views.FireBallView;
import ala.views.HellShootingEnemyView;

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
