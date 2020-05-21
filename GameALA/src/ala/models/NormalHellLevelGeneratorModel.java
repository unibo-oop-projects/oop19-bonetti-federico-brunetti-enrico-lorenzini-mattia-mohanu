package ala.models;

public class NormalHellLevelGeneratorModel extends LevelGeneratorPatternModel{

	//Attributes:
	private LuciferModel luciferModel;
	
	//Debug variable:
    private DebugInformations debugInformations;
    
    //Game loop variables that is called 60 times per second.
    //These must be in lucifer and in all the characters than can explode.
    private static final int STANDARD_DEATH_ANIMATION_COUNTER_VALUE = 0;
    private static final boolean STANDARD_ANIMATION_TIMER_STOPPED_VALUE = false;
    
    private int deathAnimationCounter;
    private boolean animationTimerStopped;
    
    //Le seguenti non vanno quì ma vanno prese dalla mappa di andrei:
    private PlatformModel hellPlatformModel;
    private static final double PLATFORM_X = 0;
    private static final double PLATFORM_Y = 630;
    //Lucifer spawn Variables: 
  	private static final double LUCIFER_MODEL_X = 81;
  	private static final double LUCIFER_MODEL_Y = 500;
  	private static final double LUCIFER_MODEL_R = 0;
    
    //Constructor:
    public NormalHellLevelGeneratorModel() {//Load game Level resources:
    	this.debugInformations = new DebugInformations();
    	
    	this.deathAnimationCounter = STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
    	this.animationTimerStopped = STANDARD_ANIMATION_TIMER_STOPPED_VALUE;
    	
    	//Inizialize Lucifer Model:
    	this.luciferModel = new LuciferModel(LUCIFER_MODEL_X, LUCIFER_MODEL_Y, LUCIFER_MODEL_R);
    	
    	//Inizialize all the enemies models:
    	//Dipende come sono fatte le mappe del livello di andrei, comunque bisogna aggiungere le coordinate di spawn al
    	//nemico e aggiungere il suo modello alla lista dei modelli.
    	
    	//getStandardEnemyModels().add(new ShootingEnemyModel(300, 20, 0));//per ora ne abbiamo uno solo quindi lo aggiungo a mano.
    	getStandardEnemyModels().add(new ParadiseWalkingEnemyModel(300, 500, 0));
    	
    	//Inizialize all the static items of the level, also this dipends from how the level map is implemented. 
    	//At the start inizialize only the platforms in which lucifer has to start:
    	getStaticObjectsInSceneModels().add(new PlatformModel(PLATFORM_X, PLATFORM_Y));//per ora ne abbiamo uno solo quindi lo aggiungo a mano.
    }
    
    //Getters&Setterss:
    public DebugInformations getDebugInformations() {
		return debugInformations;
	}

	public void setDebugInformations(DebugInformations debugInformations) {
		this.debugInformations = debugInformations;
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

	public PlatformModel getHellPlatformModel() {
		return hellPlatformModel;
	}

	public void setHellPlatformModel(PlatformModel hellPlatformModel) {
		this.hellPlatformModel = hellPlatformModel;
	}
}
