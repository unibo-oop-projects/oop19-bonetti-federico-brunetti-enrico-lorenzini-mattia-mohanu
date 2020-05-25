package ala.models;

public class PlatformModel extends GameObjectModel {
	private static final double PLATFORM_HEIGHT = 1080;
	private static final double PLATFORM_WIDTH = 100;
	private static final int PLATFORM_DAMAGE_ON_CONTACT = 0;
	private static final double PLATFORM_R = 0;

	private static final int PLATFORM_TYPE = 1;//Platform type
	public PlatformModel(double x, double y) {
		super(x, y, PLATFORM_R, PLATFORM_TYPE, PLATFORM_WIDTH, PLATFORM_HEIGHT, PLATFORM_DAMAGE_ON_CONTACT);
	}
	

}
