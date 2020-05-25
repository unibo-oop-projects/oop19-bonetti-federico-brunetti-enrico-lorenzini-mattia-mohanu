package ala.models;

public class CerberoOtherHeadModel extends DynamicGameObjectModel{
	private static final int TYPE = 8;//Everything which refers to a boss has this type.
	private static final double START_ROTATION = 0;
	private static final double HEIGHT = 512;
	private static final double WIDTH = 512;
	private static final double D = 0;
	private static final double DAMAGE = 2;
	
	CerberoOtherHeadModel(double x, double y) {
		super(x, y, START_ROTATION, TYPE, HEIGHT, WIDTH, D, D, D, DAMAGE);
	}
}
