package ala.models;

import javafx.animation.AnimationTimer;

public class GameLevelModel {
	//Attributes:
	private String zona;
	//Lucifer spawn Variables: 
	private static final double LUCIFER_MODEL_X = 81;
	private static final double LUCIFER_MODEL_Y = 500;
	private static final double LUCIFER_MODEL_R = 0;
	private LuciferModel luciferModel;
	private ShootingEnemyModel shootingEnemyModel;
	
	//Debug variable:
    private DebugInformations debugInformations;
    
    //Game loop variables that is called 60 times per second.
    private static final int STANDARD_DEATH_ANIMATION_COUNTER_VALUE = 0;
    private static final boolean STANDARD_ANIMATION_TIMER_STOPPED_VALUE = false;
    private AnimationTimer gameLoop;
    private int deathAnimationCounter;
    private boolean animationTimerStopped;
    
    //Le seguenti non vanno quì:
    private HellPlatformModel hellPlatformModel;
    private static final double PLATFORM_X = 0;
    private static final double PLATFORM_Y = 630;
    
    //Constructor:
    public GameLevelModel() {
    	this.debugInformations = new DebugInformations();
    	this.deathAnimationCounter = STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
    	this.animationTimerStopped = STANDARD_ANIMATION_TIMER_STOPPED_VALUE;
    	this.luciferModel = new LuciferModel(LUCIFER_MODEL_X, LUCIFER_MODEL_Y, LUCIFER_MODEL_R);
<<<<<<< HEAD
    	this.shootingEnemyModel = new ShootingEnemyModel(300, 20, 0);
    	this.hellPlatformModel = new HellPlatformModel(PLATFORM_X, PLATFORM_Y);
=======
		this.hellPlatformModel = new HellPlatformModel(PLATFORM_X, PLATFORM_Y);
>>>>>>> fc345e013c63f620a703244c84515e6635924d36
    }
    
    //Getters&Setterss:
    public DebugInformations getDebugInformations() {
		return debugInformations;
	}

	public void setDebugInformations(DebugInformations debugInformations) {
		this.debugInformations = debugInformations;
	}
	
	public AnimationTimer getGameLoop() {
		return gameLoop;
	}

	public void setGameLoop(AnimationTimer gameLoop) {
		this.gameLoop = gameLoop;
	}
	
	public int getDeathAnimationCounter() {
		return deathAnimationCounter;
	}

	public void setDeathAnimationCounter(int deathAnimationCounter) {
		this.deathAnimationCounter = deathAnimationCounter;
	}

	public boolean isAnimationTimerStopped() {
		return animationTimerStopped;
	}

	public void setAnimationTimerStopped(boolean animationTimerStopped) {
		this.animationTimerStopped = animationTimerStopped;
	}

	public LuciferModel getLuciferModel() {
		return luciferModel;
	}

	public void setLuciferModel(LuciferModel luciferModel) {
		this.luciferModel = luciferModel;
	}

	public HellPlatformModel getHellPlatformModel() {
		return hellPlatformModel;
	}

	public void setHellPlatformModel(HellPlatformModel hellPlatformModel) {
		this.hellPlatformModel = hellPlatformModel;
	}

	public ShootingEnemyModel getShootingEnemyModel() {
		return shootingEnemyModel;
	}

	public void setShootingEnemyModel(ShootingEnemyModel shootingEnemyModel) {
		this.shootingEnemyModel = shootingEnemyModel;
	}
	
	
	
	public String getZona() {
		return zona;
	}

	public void setZona(String zona) {
		this.zona = zona;
	}
}
