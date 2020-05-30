package ala.controllers;

import java.util.List;

import ala.models.ArrowModel;
import ala.models.ParadiseShootingMiniBossModel;
import ala.views.ArrowView;
import ala.views.ParadiseShootingMiniBossView;

public class ParadiseShootingMiniBossController extends ParadiseShootingEnemyController {

	private ParadiseShootingMiniBossModel paradiseShootingMiniBossModel;
	private ParadiseShootingMiniBossView paradiseShootingMiniBossView;

	public ParadiseShootingMiniBossController(ParadiseShootingMiniBossModel paradiseShootingMiniBossModel, ParadiseShootingMiniBossView paradiseShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseShootingMiniBossModel, paradiseShootingMiniBossView, dynamicObjectsInScene);
		this.paradiseShootingMiniBossModel = paradiseShootingMiniBossModel;
		this.paradiseShootingMiniBossView = paradiseShootingMiniBossView;
		this.paradiseShootingMiniBossView.paradiseMiniBossShooting();
	}

	public ParadiseShootingMiniBossModel getParadiseShootingMiniBossModel() {
		return paradiseShootingMiniBossModel;
	}

	public ParadiseShootingMiniBossView getParadiseShootingMiniBossView() {
		return paradiseShootingMiniBossView;
	}

	public void setParadiseShootingMiniBossModel(ParadiseShootingMiniBossModel paradiseShootingMiniBossModel) {
		this.paradiseShootingMiniBossModel = paradiseShootingMiniBossModel;
	}

	public void setParadiseShootingMiniBossView(ParadiseShootingMiniBossView paradiseShootingMiniBossView) {
		this.paradiseShootingMiniBossView = paradiseShootingMiniBossView;
	}

	public void fire() {
		if(this.paradiseShootingMiniBossModel.isAlive()) {
			if(this.paradiseShootingMiniBossModel.isFiring()) {
				this.setFireRate(this.getFireRate() + 1);
				if(this.getFireRate() == 60) {
					this.paradiseShootingMiniBossModel.setFiring(false);
					this.paradiseShootingMiniBossView.paradiseMiniBossShootingAttack();
					this.paradiseShootingMiniBossModel.setDx(this.getTempDx());
				}
			} else if(this.paradiseShootingMiniBossModel.getCurrentPosition() % 50 == 0) {
					this.paradiseShootingMiniBossModel.setFiring(true);
					this.paradiseShootingMiniBossView.paradiseMiniBossShootingAttack();
					this.setFireRate(0);
					this.setTempDx(this.paradiseShootingMiniBossModel.getDx());
					this.paradiseShootingMiniBossModel.setDx(0);
					ArrowModel newArrowModel = new ArrowModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, this.paradiseShootingMiniBossModel.getType());
					ArrowView newArrowView = new ArrowView(this.getStandardEnemyView().getLayer(), newArrowModel);
					getDynamicObjectsInScene().add(new ArrowController(newArrowModel, newArrowView));
			} 		
		}else {
			if(this.paradiseShootingMiniBossModel.getDeathAnimationCounter() >= 60) {
				this.paradiseShootingMiniBossView.getLayer().getChildren().remove(this.paradiseShootingMiniBossView.getImageView());
			}
			else {
				this.paradiseShootingMiniBossModel.setDeathAnimationCounter(this.paradiseShootingMiniBossModel.getDeathAnimationCounter() + 1);
				paradiseShootingMiniBossModel.setDx(0);
				paradiseShootingMiniBossModel.setDy(0);
			}
			
		}
	}
}

