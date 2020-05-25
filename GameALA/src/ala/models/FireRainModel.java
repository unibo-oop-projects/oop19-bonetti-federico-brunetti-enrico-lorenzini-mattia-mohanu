package ala.models;

public class FireRainModel {//FireBall Aggregator.
	//Attributes:
	private FireBallModel fireBallModelA;
	private FireBallModel fireBallModelB;
	private FireBallModel fireBallModelC;
	
	private static final double ROTATION = 270;
	
	private static final int FIRERAIN_TYPE = 8;// this is astatic becausse fire rain ais a specific attack of cerbero.	
	//Constructor:
    public FireRainModel( double x, double y) {
    	this.fireBallModelA = new FireBallModel( x, y, ROTATION, FIRERAIN_TYPE);
    	this.fireBallModelB = new FireBallModel( x+300, y, ROTATION, FIRERAIN_TYPE);
    	this.fireBallModelC = new FireBallModel( x+600, y, ROTATION, FIRERAIN_TYPE);
    }
    
	//Getters&Setters:
    public FireBallModel getFireBallModelA() {
		return fireBallModelA;
	}

	public void setFireBallModelA(FireBallModel fireBallModelA) {
		this.fireBallModelA = fireBallModelA;
	}

	public FireBallModel getFireBallModelB() {
		return fireBallModelB;
	}

	public void setFireBallModelB(FireBallModel fireBallModelB) {
		this.fireBallModelB = fireBallModelB;
	}

	public FireBallModel getFireBallModelC() {
		return fireBallModelC;
	}

	public void setFireBallModelC(FireBallModel fireBallModelC) {
		this.fireBallModelC = fireBallModelC;
	}
	
    //Methods:
    public void setInternalFireRainPosition(double x, double y)
    {
    	this.fireBallModelA.setX(x);
    	this.fireBallModelB.setX(x + 300);
    	this.fireBallModelC.setX(x + 600);
    	this.fireBallModelA.setY(y);
    	this.fireBallModelB.setY(y);
    	this.fireBallModelC.setY(y);
    }

	
  

}

