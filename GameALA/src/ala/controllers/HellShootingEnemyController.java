package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.HellShootingEnemyModel;
import ala.models.HellShootingMiniBossModel;
import ala.views.FireBallView;
import ala.views.HellShootingEnemyView;
import ala.views.HellShootingMiniBossView;

/**
 * HellShootingEnemyController class
 * 
 */
public class HellShootingEnemyController extends StandardEnemyController implements ShootingEnemiesAbilitiesController {
	
	//Attributes:
	private static final double R_LEFT = 0;
	private static final double R_RIGHT = 180;
	private static final double DX = 5;
	private static final double DY = 0;
	private static final double FIREBALL_DAMAGE_ON_CONTACT = 5;

	private HellShootingEnemyModel hellShootingEnemyModel;
	private HellShootingEnemyView hellShootingEnemyView;
	
	private int fireRate;

	//Constructors:
	/**
	 * Constructor 1
	 * 
	 * @param hellShootingEnemyModel
	 * @param hellShootingEnemyView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public HellShootingEnemyController(HellShootingEnemyModel hellShootingEnemyModel, HellShootingEnemyView hellShootingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellShootingEnemyModel, hellShootingEnemyView, dynamicObjectsInScene);
		this.hellShootingEnemyModel = hellShootingEnemyModel;
		this.hellShootingEnemyView = hellShootingEnemyView;
		this.fireRate = 0;
		this.hellShootingEnemyView.hellEnemyShootingLeft();
	}
	
	/**
	 * Constructor 2
	 * 
	 * @param hellShootingMiniBossModel
	 * @param hellShootingMiniBossView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public HellShootingEnemyController(HellShootingMiniBossModel hellShootingMiniBossModel, HellShootingMiniBossView hellShootingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellShootingMiniBossModel, hellShootingMiniBossView, dynamicObjectsInScene);
		this.fireRate = 0;
	}

	//Getters and setters:
	public void setFireRate(int fireRate) {
		this.fireRate = fireRate;
	}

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
	
	public int getFireRate() {
		return fireRate;
	}

	public static double getFireballDamageOnContact() {
		return FIREBALL_DAMAGE_ON_CONTACT;
	}

	public HellShootingEnemyModel getHellShootingEnemyModel() {
		return hellShootingEnemyModel;
	}

	public HellShootingEnemyView getHellShootingEnemyView() {
		return hellShootingEnemyView;
	}

	public void setHellShootingEnemyModel(HellShootingEnemyModel hellShootingEnemyModel) {
		this.hellShootingEnemyModel = hellShootingEnemyModel;
	}

	public void setHellShootingEnemyView(HellShootingEnemyView hellShootingEnemyView) {
		this.hellShootingEnemyView = hellShootingEnemyView;
	}

	//Methods
	/**
	 * generate a Fireball that goes left or right depending on Lucifer positiom every 3 seconds
	 * 
	 * @param x
	 * 		  need to know Lucifer x position to know the tirection to fire on
	 * @param y
	 * 		  need to know Lucifer y position to know when to start firing
	 * 
	 */
	@Override
	public void fire(double x, double y) {
		if(this.hellShootingEnemyModel.isAlive() && this.hellShootingEnemyModel.isRanged() && y <= this.hellShootingEnemyModel.getY() + 50) {
			if(this.fireRate == 0) {
				FireBallModel fireballModel;
				if(x <= this.hellShootingEnemyModel.getX()) {
					this.hellShootingEnemyView.hellEnemyShootingLeft();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, R_LEFT, this.hellShootingEnemyModel.getType(), -DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
					
				} else {
					this.hellShootingEnemyView.hellEnemyShootingRight();
					fireballModel = new FireBallModel(this.getStandardEnemyModel().getX(), this.getStandardEnemyModel().getY() + this.getStandardEnemyModel().getHeight() / 2, -R_RIGHT, this.hellShootingEnemyModel.getType(), DX, DY, FIREBALL_DAMAGE_ON_CONTACT);
				}
				FireBallView fireballView = new FireBallView(this.getStandardEnemyView().getLayer(), fireballModel);
				getDynamicObjectsInScene().add(new FireBallController(fireballModel, fireballView));
			} else if(this.fireRate == 180) {
				this.fireRate = -1;
			} 
			this.fireRate++;
		}
	}
}

