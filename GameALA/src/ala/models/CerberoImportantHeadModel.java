package ala.models;

public class CerberoImportantHeadModel extends GameObjectAliveModel {
	private static final String TYPE = "CerberoHead";
	private static final double START_ROTATION = 0;
	private static final double HEIGHT = 512;
	private static final double WIDTH = 512;
	private static final double D = 0;
	private static final double MAX_HEALTH = 100;
	private static final double DAMAGE = 2;
	
	CerberoImportantHeadModel(double x, double y) {
		super(x, y, START_ROTATION, TYPE, HEIGHT, WIDTH, D, D, D, MAX_HEALTH, DAMAGE);
	}
}

