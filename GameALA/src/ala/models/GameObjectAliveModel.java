package ala.models;


public abstract class GameObjectAliveModel extends DynamicGameObjectModel {
    //Attributes:
    private double maxHealth;
    private double health;
    

    //Constructors:
    public GameObjectAliveModel() {}
    
	public GameObjectAliveModel( double x, double y, double r, String type, double width, double height, double dx, double dy, double dr, double maxHealth, double damageOnContact) {
		super( x, y, r, type, height, width, dx, dy, dr, damageOnContact);
		
		this.maxHealth = maxHealth;
		this.health = maxHealth;
	}
	
	//Getters&Setters:
	public double getHealth() {
		return health;
	}
	public void setHealth(double health) {
		this.health = health;
	}
	public double getMaxHealth() {
		return maxHealth;
	}
	
	public void setMaxHealth(double maxHealth) {
		this.maxHealth = maxHealth;
	}
	
	//Methods:
	public boolean isAlive() {
    	if(this.getHealth() <= 0) {
    		return false;
    	}
    	return true;
    }
}
