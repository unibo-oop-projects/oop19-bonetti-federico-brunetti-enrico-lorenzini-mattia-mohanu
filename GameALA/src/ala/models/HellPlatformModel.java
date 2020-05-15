package ala.models;

public class HellPlatformModel extends GameObjectModel {
	private static final double PLATFORM_HEIGHT = 1080;
	private static final double PLATFORM_WIDTH = 100;
	private static final int PLATFORM_DAMAGE_ON_CONTACT = 0;
	private static final double PLATFORM_R = 0;

	public HellPlatformModel(double x, double y) {
		super(x, y, PLATFORM_R, "platform", PLATFORM_WIDTH, PLATFORM_HEIGHT, PLATFORM_DAMAGE_ON_CONTACT);
	}
	

}
