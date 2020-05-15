package ala.views;

import ala.models.FireRainModel;
import javafx.scene.layout.Pane;

public class FireRainView {

	//Attributes:
	private Pane fireRainLayer;
	private FireRainModel fireRainModel;
	private FireBallView fireBallViewA;
	private FireBallView fireBallViewB;
	private FireBallView fireBallViewC;

	//Constructor:
	public FireRainView(Pane fireRainLayer, FireRainModel fireRainModel){
		this.fireRainModel = fireRainModel;
		this.fireRainLayer = fireRainLayer;
		
		this.fireBallViewA = new FireBallView(fireRainLayer, this.fireRainModel.getFireBallModelA());
		this.fireBallViewB = new FireBallView(fireRainLayer, this.fireRainModel.getFireBallModelB());
		this.fireBallViewC = new FireBallView(fireRainLayer, this.fireRainModel.getFireBallModelC());
		
		this.alignFireBalls();
	}
	
	//Methods:
	public void alignFireBalls() {
    	this.fireBallViewA.setTo(fireRainModel.getFireBallModelA().getX(), fireRainModel.getFireBallModelA().getY());
    	this.fireBallViewB.setTo(fireRainModel.getFireBallModelB().getX(), fireRainModel.getFireBallModelB().getY());
    	this.fireBallViewC.setTo(fireRainModel.getFireBallModelC().getX(), fireRainModel.getFireBallModelC().getY());
    }

	//Getters&Setters:
	public Pane getFireRainLayer() {
		return fireRainLayer;
	}

	public void setFireRainLayer(Pane fireRainLayer) {
		this.fireRainLayer = fireRainLayer;
	}

	public FireRainModel getFireRainModel() {
		return fireRainModel;
	}

	public void setFireRainModel(FireRainModel fireRainModel) {
		this.fireRainModel = fireRainModel;
	}

	public FireBallView getFireBallViewA() {
		return fireBallViewA;
	}

	public void setFireBallViewA(FireBallView fireBallViewA) {
		this.fireBallViewA = fireBallViewA;
	}

	public FireBallView getFireBallViewB() {
		return fireBallViewB;
	}

	public void setFireBallViewB(FireBallView fireBallViewB) {
		this.fireBallViewB = fireBallViewB;
	}

	public FireBallView getFireBallViewC() {
		return fireBallViewC;
	}

	public void setFireBallViewC(FireBallView fireBallViewC) {
		this.fireBallViewC = fireBallViewC;
	}
}
