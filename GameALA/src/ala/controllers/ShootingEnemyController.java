package ala.controllers;

import java.util.List;

import ala.models.ArrowModel;
import ala.models.ShootingEnemyModel;
import ala.views.ArrowView;
import ala.views.StandardEnemyView;

public class ShootingEnemyController extends StandardEnemyController {
	
	private ShootingEnemyModel shootingEnemyModel;
	private StandardEnemyView standardEnemyView;
	
	private int fireRate;
	private double tempDx;

	public ShootingEnemyController(ShootingEnemyModel shootingEnemyModel, StandardEnemyView standardEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(shootingEnemyModel, standardEnemyView, dynamicObjectsInScene);
		this.shootingEnemyModel = shootingEnemyModel;
		this.standardEnemyView = standardEnemyView;
		this.fireRate = 0;
		this.tempDx = 0;
		this.standardEnemyView.angelWalk();
	}
	
	public void fire() {
		if(this.shootingEnemyModel.isAlive()) {
			if(this.shootingEnemyModel.isFiring()) {
				this.fireRate++;
				if(this.fireRate == 60) {
					this.shootingEnemyModel.setFiring(false);
					this.standardEnemyView.angelWalk();
					this.shootingEnemyModel.setDx(this.tempDx);
				}
			} else if(this.shootingEnemyModel.getCurrentPosition() % 50 == 0) {
					this.shootingEnemyModel.setFiring(true);
					this.standardEnemyView.angelAttack();
					this.fireRate = 0;
					this.tempDx = this.shootingEnemyModel.getDx();
					this.shootingEnemyModel.setDx(0);
					ArrowModel newArrowModel = new ArrowModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2);
					ArrowView newArrowView = new ArrowView(this.getStandardEnemyView().getLayer(), newArrowModel);
					getDynamicObjectsInScene().add(new ArrowController(newArrowModel, newArrowView));
			} 		
		}else {
			if(this.shootingEnemyModel.getDeathAnimationCounter() >= 60) {
				this.standardEnemyView.getLayer().getChildren().remove(this.standardEnemyView.getImageView());
			}
			else {
				this.shootingEnemyModel.setDeathAnimationCounter(this.shootingEnemyModel.getDeathAnimationCounter() + 1);
				shootingEnemyModel.setDx(0);
				shootingEnemyModel.setDy(0);
			}
			
		}
	}
		
}

