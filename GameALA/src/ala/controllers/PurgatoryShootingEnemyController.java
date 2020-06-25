package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.PurgatoryShootingEnemyModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.PurgatoryShootingEnemyView;
import ala.views.PurgatoryShootingMiniBossView;

/**
 * PurgatoryShootingEnemyController class 
 * 
 */
public class PurgatoryShootingEnemyController extends StandardEnemyController implements ShootingEnemiesAbilitiesController {

	//Attributes:
	private static final double R_LEFT = 0;
	private static final double R_RIGHT = 180;
	private static final double DX = 7;
	private static final double DY = 0;
	private static final double FIREBALL_DAMAGE_ON_CONTACT = 10;

	private PurgatoryShootingEnemyModel purgatoryShootingEnemyModel;
	private PurgatoryShootingEnemyView purgatoryShootingEnemyView;
	
	private int fireRate;

	//Constructors:
	/**
	 * Constructor 1
	 * 
	 * @param purgatoryShootingEnemyModel
	 * @param purgatoryShootingEnemyView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public PurgatoryShootingEnemyController(PurgatoryShootingEnemyModel purgatoryShootingEnemyModel, PurgatoryShootingEnemyView purgatoryShootingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryShootingEnemyModel, purgatoryShootingEnemyView, dynamicObjectsInScene);
		this.purgatoryShootingEnemyModel = purgatoryShootingEnemyModel;
		this.purgatoryShootingEnemyView = purgatoryShootingEnemyView;
		this.fireRate = 0;
		this.purgatoryShootingEnemyView.purgatoryEnemyShootingLeft();
	}
	
	/**
	 * Constructor 2
	 * 
	 * @param purgatoryShootingMiniBossyModel
	 * @param purgatoryShootingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public PurgatoryShootingEnemyController(PurgatoryShootingMiniBossModel purgatoryShootingMiniBossModel, PurgatoryShootingMiniBossView purgatoryShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryShootingMiniBossModel, purgatoryShootingMiniBossView, dynamicObjectsInScene);
		this.fireRate = 0;
	}
	
	//Getters and setters:
	public static double getRLeft() {
		return R_LEFT;
	}

	public static double getRRight() {
		return R_RIGHT;
	}
	
	public static double getDx() {
		return DX;
	}

	public static double getDy() {
		return DY;
	}

	public static double getFireballDamageOnContact() {
		return FIREBALL_DAMAGE_ON_CONTACT;
	}

	public PurgatoryShootingEnemyModel getPurgatoryShootingEnemyModel() {
		return purgatoryShootingEnemyModel;
	}

	public PurgatoryShootingEnemyView getPurgatoryShootingEnemyView() {
		return purgatoryShootingEnemyView;
	}

	public int getFireRate() {
		return fireRate;
	}

	public void setPurgatoryShootingEnemyModel(PurgatoryShootingEnemyModel purgatoryShootingEnemyModel) {
		this.purgatoryShootingEnemyModel = purgatoryShootingEnemyModel;
	}

	public void setPurgatoryShootingEnemyView(PurgatoryShootingEnemyView purgatoryShootingEnemyView) {
		this.purgatoryShootingEnemyView = purgatoryShootingEnemyView;
	}

	public void setFireRate(int fireRate) {
		this.fireRate = fireRate;
	}

	/**
	 * Method that makes purgatory shooting enemies fire against Lucifer
	 * 
	 * @param x
	 * 		  need to know Lucifer x position to fire on it
	 * @param y
	 * 		  need to know Lucifer y position to fire on it
	 */
	@Override
	public void fire(double x, double y) {
		if(this.purgatoryShootingEnemyModel.isAlive() && this.purgatoryShootingEnemyModel.isRanged() && y <= this.purgatoryShootingEnemyModel.getY() + 50) {
			if(this.fireRate == 0) {
				FireBallModel fireballModel ;
				if(x <= this.purgatoryShootingEnemyModel.getX()) {
					this.purgatoryShootingEnemyView.purgatoryEnemyShootingLeft();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R_LEFT, this.purgatoryShootingEnemyModel.getType(), -DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
					
				} else {
					this.purgatoryShootingEnemyView.purgatoryEnemyShootingRight();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R_RIGHT, this.purgatoryShootingEnemyModel.getType(), DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
				}
				FireBallView fireballView = new FireBallView(this.getStandardEnemyView().getLayer(), fireballModel);
				getDynamicObjectsInScene().add(new FireBallController(fireballModel, fireballView));
			} else if(this.fireRate == 120) {
				this.fireRate = -1;
			} 
			this.fireRate++;
		}
	}
}

