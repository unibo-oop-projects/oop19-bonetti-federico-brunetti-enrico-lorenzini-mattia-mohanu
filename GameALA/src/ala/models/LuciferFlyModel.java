package ala.models;

public class LuciferFlyModel extends LuciferBasicModel {

	private static final double LUCIFER_SPEED = 15;
	
	public LuciferFlyModel() {}
	
	public LuciferFlyModel(double x, double y) {
		super(x, y, LUCIFER_SPEED);
	}
}
