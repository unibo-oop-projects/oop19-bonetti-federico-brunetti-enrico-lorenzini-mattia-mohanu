package ala.models;

public class ArrowModel extends DynamicGameObjectModel {
	
	private static final double X = 0;
	private static final double Y = 0;
	private static final double R = 0;
	private static final double WIDTH = 64;
	private static final double HEIGHT = 64;
	private static final String TYPE = "Arrow";
	private static final double DX = 0;
	private static final double DY = 2;
	private static final double DR = 0;
	private static final double DAMAGE_ON_CONTACT = 1;

	public ArrowModel() {
		super(X, Y, R, TYPE, WIDTH, HEIGHT, DX, DY, DR, DAMAGE_ON_CONTACT);	
	}
}
