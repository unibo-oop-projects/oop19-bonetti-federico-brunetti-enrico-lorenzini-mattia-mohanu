package ala.models;

public class CerberoImportantHeadModel extends GameObjectAliveModel {
	private static final int TYPE = 101;//All the cerbero parts have the same type, this shouldn't get problems.
	private static final double START_ROTATION = 0;
	private static final double HEIGHT = 512;
	private static final double WIDTH = 512;
	private static final double D = 0;
	private static final double MAX_HEALTH = 200;
	private static final double DAMAGE = 2;
	
	CerberoImportantHeadModel(double x, double y) {
		super(x, y, START_ROTATION, TYPE, HEIGHT, WIDTH, D, D, D, MAX_HEALTH, DAMAGE);
	}
}

