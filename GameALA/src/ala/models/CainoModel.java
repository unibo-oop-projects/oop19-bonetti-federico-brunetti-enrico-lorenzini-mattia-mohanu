package ala.models;

public class CainoModel extends GameObjectAliveModel {
	private static final String CAINO_TYPE = "Caino";
	private static final double CAINO_HEIGHT = 142;
	private static final double CAINO_WIDTH = 100;
	private static final double CAINO_D = 0;
	private static final double CAINO_ROTATION = 0;
	private static final double CAINO_MAX_HEALTH = 300;
	private static final double CAINO_ON_CONTACT = 0;
	
	private MoonModel moonModel;
	private FireBallModel fireBallModel;
	
	public CainoModel(double x, double y, MoonModel moonModel, FireBallModel fireBallModel) {
		super(x, y, CAINO_ROTATION , CAINO_TYPE, CAINO_WIDTH, CAINO_HEIGHT, CAINO_D, CAINO_D, CAINO_D, CAINO_MAX_HEALTH, CAINO_ON_CONTACT);
		this.moonModel = moonModel;
		this.fireBallModel = fireBallModel;
	}
	
	public MoonModel getMoonModel() {
		return moonModel;
	}
	
	public FireBallModel getFireBallModel() {
		return fireBallModel;
	}
}
