package ala.models;

/**
 * NormalHellLevelGeneratorModel class
 * 
 */
public class NormalHellLevelGeneratorModel extends LevelGeneratorPatternModel{

	//Attributes:
	//Debug variable:
    private DebugInformations debugInformations;
    
    //Game loop variables that is called 60 times per second.
    //These must be in lucifer and in all the characters than can explode.
    private static final int STANDARD_DEATH_ANIMATION_COUNTER_VALUE = 0;
    private static final boolean STANDARD_ANIMATION_TIMER_STOPPED_VALUE = false;
    
    private int deathAnimationCounter;
    private boolean animationTimerStopped;
    
  	private static final int INFERNO_LVL_TYPE = 1;
  	
    //Constructor:
  	/**
	  * Constructor
	  * 
	  * @param lvlNumber
	  * 
	  */
    public NormalHellLevelGeneratorModel(int lvlNumber) {//Load game Level resources:
    	super(lvlNumber, INFERNO_LVL_TYPE);
    	
    	this.debugInformations = new DebugInformations();
    	
    	this.deathAnimationCounter = STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
    	this.animationTimerStopped = STANDARD_ANIMATION_TIMER_STOPPED_VALUE;
    	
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
}
