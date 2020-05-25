package ala.models;

public class MicheleModel extends GameObjectAliveModel{
	private static final int MICHELE_TYPE = 8;//Bosses type
	private static final double MICHELE_HEIGHT = 256;
	private static final double MICHELE_WIDTH = 256;
	private static final double START_D = 0;
	private static final double MICHELE_ROTATION = 0;
	private static final double MICHELE_MAX_HEALTH = 500;
	private static final double DAMAGE_ON_CONTACT = 0.5;

	private FireBallModel fireBallModel;

	public MicheleModel(double x, double y, FireBallModel fireBallModel) {
		super(x, y, MICHELE_ROTATION , MICHELE_TYPE, MICHELE_WIDTH, MICHELE_HEIGHT, START_D, START_D, START_D, MICHELE_MAX_HEALTH, DAMAGE_ON_CONTACT);
		this.fireBallModel = fireBallModel;
	}

	public FireBallModel getFireBallModel() {
		return fireBallModel;
	}
}
