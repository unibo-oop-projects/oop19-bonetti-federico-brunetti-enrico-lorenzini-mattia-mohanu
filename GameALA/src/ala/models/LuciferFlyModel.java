package ala.models;

public class LuciferFlyModel extends LuciferBasicModel {

	private static final double LUCIFER_SPEED = 15;
	
	public LuciferFlyModel(double x, double y, double r) {
		super(x, y, r, LUCIFER_SPEED);
	}
}
