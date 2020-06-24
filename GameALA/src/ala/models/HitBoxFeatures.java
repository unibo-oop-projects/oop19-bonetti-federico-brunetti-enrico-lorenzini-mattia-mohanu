package ala.models;

public interface HitBoxFeatures {
	
	/**
	  * check collisions between hitBox
	  * 
	  */
	public boolean checkCollision(HitBox otherHitBox);

	/**
	  * move hitBox setting specific values
	  * 
	  */
   public void manualHitBoxMovement(double leftX, double rightX, double highY, double lowY);
}
