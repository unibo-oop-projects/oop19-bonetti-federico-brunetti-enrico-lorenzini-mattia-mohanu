package ala.controllers;

import java.util.List;
import ala.models.ArrowModel;
import ala.models.HellShootingMiniBossModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.models.ParadiseShootingMiniBossModel;
import ala.views.ArrowView;
import ala.views.HellShootingMiniBossView;
import ala.views.ParadiseShootingEnemyView;
import ala.views.ParadiseShootingMiniBossView;

public class ParadiseShootingEnemyController extends StandardEnemyController {
	
	private ParadiseShootingEnemyModel shootingEnemyModel;
	private ParadiseShootingEnemyView paradiseShootingEnemyView;
	
	private int fireRate;
	private double tempDx;

	public ParadiseShootingEnemyController(ParadiseShootingEnemyModel shootingEnemyModel, ParadiseShootingEnemyView paradiseShootingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(shootingEnemyModel, paradiseShootingEnemyView, dynamicObjectsInScene);
		this.shootingEnemyModel = shootingEnemyModel;
		this.paradiseShootingEnemyView = paradiseShootingEnemyView;
		this.fireRate = 0;
		this.tempDx = 0;
		this.paradiseShootingEnemyView.angelWalk();
	}
	
	public ParadiseShootingEnemyController(ParadiseShootingMiniBossModel paradiseShootingMiniBossModel, ParadiseShootingMiniBossView paradiseShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseShootingMiniBossModel, paradiseShootingMiniBossView, dynamicObjectsInScene);
		this.fireRate = 0;
	}
	
	public ParadiseShootingEnemyModel getShootingEnemyModel() {
		return shootingEnemyModel;
	}

	public ParadiseShootingEnemyView getParadiseShootingEnemyView() {
		return paradiseShootingEnemyView;
	}

	public int getFireRate() {
		return fireRate;
	}

	public double getTempDx() {
		return tempDx;
	}

	public void setShootingEnemyModel(ParadiseShootingEnemyModel shootingEnemyModel) {
		this.shootingEnemyModel = shootingEnemyModel;
	}

	public void setParadiseShootingEnemyView(ParadiseShootingEnemyView paradiseShootingEnemyView) {
		this.paradiseShootingEnemyView = paradiseShootingEnemyView;
	}

	public void setFireRate(int fireRate) {
		this.fireRate = fireRate;
	}

	public void setTempDx(double tempDx) {
		this.tempDx = tempDx;
	}

	public void fire() {
		if(this.shootingEnemyModel.isAlive()) {
			if(this.shootingEnemyModel.isFiring()) {
				this.fireRate++;
				if(this.fireRate == 60) {
					this.shootingEnemyModel.setFiring(false);
					this.paradiseShootingEnemyView.angelWalk();
					this.shootingEnemyModel.setDx(this.tempDx);
				}
			} else if(this.shootingEnemyModel.getCurrentPosition() % 50 == 0) {
					this.shootingEnemyModel.setFiring(true);
					this.paradiseShootingEnemyView.angelAttack();
					this.fireRate = 0;
					this.tempDx = this.shootingEnemyModel.getDx();
					this.shootingEnemyModel.setDx(0);
					ArrowModel newArrowModel = new ArrowModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2);
					ArrowView newArrowView = new ArrowView(this.getStandardEnemyView().getLayer(), newArrowModel);
					getDynamicObjectsInScene().add(new ArrowController(newArrowModel, newArrowView));
			} 		
		}else {
			if(this.shootingEnemyModel.getDeathAnimationCounter() >= 60) {
				this.paradiseShootingEnemyView.getLayer().getChildren().remove(this.paradiseShootingEnemyView.getImageView());
			}
			else {
				this.shootingEnemyModel.setDeathAnimationCounter(this.shootingEnemyModel.getDeathAnimationCounter() + 1);
				shootingEnemyModel.setDx(0);
				shootingEnemyModel.setDy(0);
			}
			
		}
	}
		
}

