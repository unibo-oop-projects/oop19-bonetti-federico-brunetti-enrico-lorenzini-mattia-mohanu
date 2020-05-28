package ala.models;

public class PurgatoryWalkingMiniBossModel extends PurgatoryWalkingEnemyModel {

	private static final int TYPE = 5;
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;

	public PurgatoryWalkingMiniBossModel(double x, double y) { //Risolvere tutti i conflitti e pushare
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
