package ala.models;

/**
 * CerberoModel class
 * 
 */
public class CerberoModel {
	//Attributes:
	private final static int CERBERO_TYPE = 8;
	
	private CerberoImportantHeadModel firstHead;
	private CerberoOtherHeadModel secondHead;
	private CerberoOtherHeadModel thirdHead;
	private CerberoBodyModel cerberoBody;
	
	private FireBallModel fireBallModel;
	private FireRainModel fireRainModel;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * @param fireBallModel
	 * @param fireRainModel
	 * 
	 */
	public CerberoModel(double x, double y, FireBallModel fireBallModel, FireRainModel fireRainModel) {
		firstHead = new CerberoImportantHeadModel(x, y);
		secondHead = new CerberoOtherHeadModel(x+100, y);
		thirdHead = new CerberoOtherHeadModel(x+200, y);
		cerberoBody = new CerberoBodyModel(x+600, y);
		
		this.fireBallModel = fireBallModel;
		this.fireRainModel = fireRainModel;
	}

	//Getters&Setters:
	public CerberoImportantHeadModel getFirstHead() {
		return firstHead;
	}

	public CerberoOtherHeadModel getSecondHead() {
		return secondHead;
	}

	public CerberoOtherHeadModel getThirdHead() {
		return thirdHead;
	}

	public CerberoBodyModel getCerberoBody() {
		return cerberoBody;
	}

	public FireBallModel getFireBallModel() {
		return fireBallModel;
	}

	public void setFireBallModel(FireBallModel fireBallModel) {
		this.fireBallModel = fireBallModel;
	}

	public FireRainModel getFireRainModel() {
		return fireRainModel;
	}

	public void setFireRainModel(FireRainModel fireRainModel) {
		this.fireRainModel = fireRainModel;
	}

	public static int getCerberoType() {
		return CERBERO_TYPE;
	}
	
	
	
}