package ala.views;

import ala.models.CainoModel;
import ala.models.LuciferModel;
import javafx.animation.PathTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.shape.CubicCurve;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.util.Duration;

/**
 * CainoView class
 * 
 */
public class CainoView implements Boss {
	
	//Attributes
	private final static Image imgCainoCalmPoseLeft = new Image(CainoView.class.getResource("/CainoLeft.gif").toExternalForm()); 
	private final static Image imgCainoAttackLeft = new Image(CainoView.class.getResource("/cainoAttackLeft.gif").toExternalForm());
	private final static Image imgCainoKnockBackLeft = new Image(CainoView.class.getResource("/knockbackCainoLeft.gif").toExternalForm());
	private final static Image imgCainoCalmPoseRight = new Image(CainoView.class.getResource("/CainoRight.gif").toExternalForm());
	private final static Image imgCainoAttackRight = new Image(CainoView.class.getResource("/cainoAttackRight.gif").toExternalForm());
	private final static Image imgCainoKnockBackRight = new Image(CainoView.class.getResource("/knockbackCainoRight.gif").toExternalForm());
	
	private Thread thread;
	private Thread asteroidsThread;
	private Thread deathThread;
	
	private TranslateTransition transition;
	private TranslateTransition moonTransition;
	private Pane cainoLayer;
	private PathTransition pathTransition;
	private PathTransition pathTransitionAttack;
	private PathTransition pathTransitionToMoon;
	private PathTransition pathTransitionDeath;
	private Path path1;
	private Path path2;
	private CubicCurve cubicCurve;
	private CubicCurve cubicCurveDeath;
	
	private CainoVisualEntity caino;
	private MoonView moonView;
	
	private CainoModel cainoModel;
	private LuciferModel luciferModel;
	private BossHealthView cainoHealthView;
	private AsteroidView asteroidView;
	
	private Thread father;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param cainoLayer
	  * @param cainoModel
	  * @param luciferModel
	  * @param moonView
	  * @param asteroidView
	  * @param cainoHealthBar
	  * @param father
	  * 
	  */
	public CainoView(Pane cainoLayer, CainoModel cainoModel, LuciferModel luciferModel, MoonView moonView, AsteroidView asteroidView, BossHealthView cainoHealthBar, Thread father) {
		this.caino = new CainoVisualEntity(cainoLayer, imgCainoCalmPoseLeft, cainoModel);
		this.cainoLayer = cainoLayer;
		this.cainoModel = cainoModel;
		this.cainoHealthView = cainoHealthBar;
		this.luciferModel = luciferModel;
		this.asteroidView = asteroidView;
		this.cubicCurve = new CubicCurve();
		this.cubicCurveDeath = new CubicCurve();

		this.pathTransition = new PathTransition();
		this.pathTransitionAttack = new PathTransition();
		this.pathTransitionToMoon = new PathTransition();
		this.pathTransitionDeath = new PathTransition();
		this.path1 = new Path();
		this.path2 = new Path();
		this.transition = new TranslateTransition();
		this.moonTransition = new TranslateTransition();

		this.moonView = moonView;

		this.father = father;
		run();
	}

	@Override
	/**
	  * run method for Caino's animation
	  * 
	  */
	public void run() {
		thread = new Thread() {
			public void run() {
				cainoEnterWithMoon();
				try {
					Thread.sleep(4000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				transition.stop();
				cainoGoToBattlefield();
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				pathTransition.stop();
				
				while(cainoModel.getHealth() >= cainoModel.getMaxHealth()/2 && getFather().getState().toString() != "TERMINATED") {
					cainoAttack();
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					pathTransitionAttack.stop();
					
					cainoAttackAnimation();
					try {
						Thread.sleep(3000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					cainoCalmPose();
				}
				
				backToTheMoon();
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				pathTransitionToMoon.stop();
				
				asteroidsAttack();
				
				try {
					Thread.sleep(7000);
				} catch (InterruptedException e1) {
					e1.printStackTrace();
				}
				
				cainoGoToBattlefield();
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				pathTransition.stop();
				
				while(cainoModel.isAlive() && getFather().getState().toString() != "TERMINATED") {
					cainoAttack();
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					pathTransitionAttack.stop();
					
					if(cainoModel.isAlive()) {
						cainoAttackAnimation();
						try {
							Thread.sleep(3000);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
						cainoCalmPose();
					}
				}
				transition.stop();
			}
		};
		thread.start();
	}
	
	/**
	  * make asteroids attack starts
	  * 
	  */
	public void asteroidsAttack() {
		asteroidsThread = new Thread() {
			public void run(){
				while(cainoModel.isAlive() && getFather().getState().toString() != "TERMINATED") {
					moonAttack();
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		};
		asteroidsThread.start();
	}
	
	/**
	  * make Caino enter to main scene
	  * 
	  */
	public void cainoEnterWithMoon() {
		transition.setNode(getCainoLayer());
	   	transition.setDuration(Duration.millis(4000));
	   	transition.setToY(+100);
	   	transition.play();
	   	
	   	moonTransition.setNode(moonView.getLayer());
	   	moonTransition.setDuration(Duration.millis(4000));
	   	moonTransition.setToY(+100);
	   	moonTransition.play();
	}

	/**
	  * make Caino going down up to Lucifer height
	  * 
	  */
	public void cainoGoToBattlefield() {
		pathTransition.setNode(getCainoLayer());
	   	pathTransition.setDuration(Duration.millis(1000));
	   	pathTransition.setAutoReverse(false);
	   	pathTransition.setCycleCount(1);
	    
	    this.cubicCurve.setStartX(370);
	    this.cubicCurve.setStartY(200);
	    this.cubicCurve.setControlX1(700);
	    this.cubicCurve.setControlY1(500);
	    this.cubicCurve.setControlX2(800);
	    this.cubicCurve.setControlY2(600);
	    this.cubicCurve.setEndX(600);
	    this.cubicCurve.setEndY(770);

	   	pathTransition.setPath(cubicCurve);	    	
	   	pathTransition.play();
	}
	
	/**
	  * Make caino going against Lucifer to attack him
	  * 
	  */
	public void cainoAttack() {
		pathTransitionAttack.setNode(getCainoLayer());
	   	pathTransitionAttack.setDuration(Duration.millis(1000));
	   	pathTransitionAttack.setAutoReverse(false);
	   	pathTransitionAttack.setCycleCount(1);
	   	
   		path1.getElements().add(new MoveTo(cainoModel.getX() - 300, 770));
	   	path1.getElements().add(new LineTo(luciferModel.getX() - 200, 770));
	   	
	   	pathTransitionAttack.setPath(path1);	    	
	   	pathTransitionAttack.play();
	   	path1.getElements().clear();
	}
	
	/**
	  * make Caino come up to moon when he lose half of his life
	  * 
	  */
	public void backToTheMoon() {
		pathTransitionToMoon.setNode(getCainoLayer());
	   	pathTransitionToMoon.setDuration(Duration.millis(3000));
	   	pathTransitionToMoon.setAutoReverse(false);
	   	pathTransitionToMoon.setCycleCount(1);
	   	
   		path2.getElements().add(new MoveTo(cainoModel.getX() - 300, 770));
	   	path2.getElements().add(new LineTo(370, 770));
	   	path2.getElements().add(new LineTo(370, 200));
	   	
	   	pathTransitionAttack.setPath(path2);	    	
	   	pathTransitionAttack.play();
	   	path2.getElements().clear();
	}
	
	/**
	  * Change Caino sprites for differents attack animations
	  * 
	  */
	public void cainoAttackAnimation(){
		if(luciferModel.getX() < cainoModel.getX()) {
			caino.getImageView().setImage(imgCainoAttackLeft);
		} else {
			caino.getImageView().setImage(imgCainoAttackRight);
		}
	}
	
	/**
	  * Change Caino sprites for differents calm pose animations
	  * 
	  */
	public void cainoCalmPose(){
		if(luciferModel.getX() < cainoModel.getX()) {
			caino.getImageView().setImage(imgCainoCalmPoseLeft);
		} else {
			caino.getImageView().setImage(imgCainoCalmPoseRight);
		}
	}
	
	/**
	  * Make rocks falling from the moon vertically basing on Lucifer position
	  * 
	  */
	public void moonAttack() {
		transition.setNode(asteroidView.getLayer());
	   	transition.setDuration(Duration.millis(1000));
		transition.setFromY(200);
		transition.setFromX(luciferModel.getX());
		transition.setToY(770);
		transition.setToX(luciferModel.getX());
		transition.play();
	}
	
	/**
	  * Caino death animation (falling out of the screen)
	  * 
	  */
	public void cainoDeath() {
		pathTransitionDeath.setNode(getCainoLayer());
	   	pathTransitionDeath.setDuration(Duration.millis(1000));
	   	pathTransitionDeath.setAutoReverse(false);
	   	pathTransitionDeath.setCycleCount(1);
	    
	    this.cubicCurveDeath.setStartX(this.cainoModel.getX() - 300);
	    this.cubicCurveDeath.setStartY(770);
	    this.cubicCurveDeath.setControlX1(750);
	    this.cubicCurveDeath.setControlY1(650);
	    this.cubicCurveDeath.setControlX2(650);
	    this.cubicCurveDeath.setControlY2(400);
	    this.cubicCurveDeath.setEndX(1000);
	    this.cubicCurveDeath.setEndY(1000);

	   	pathTransitionDeath.setPath(cubicCurveDeath);	    	
	   	pathTransitionDeath.play();

	}
	
	/**
	  * Make Caino explode
	  * 
	  */
	public void explode() {
		deathThread = new Thread() {
			public void run() {
				cainoDeath();
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				stopCaino();
			}
		};
		deathThread.start();
	}
	
	/**
	  * Stop all Caino's animations when he die
	  * 
	  */
	public void stopCaino() {
		pathTransition.stop();
		pathTransitionAttack.stop();
		pathTransitionToMoon.stop();
		transition.stop();
		pathTransitionDeath.stop();
		asteroidView.getImageView().setVisible(false);		
	}
	
	//Getters and setters:
	public CainoVisualEntity getCainoVisualEntity() {
		return caino;
	}

	public MoonView getMoonView() {
		return moonView;
	}

	public Pane getCainoLayer() {
		return cainoLayer;
	}

	public void setCainoLayer(Pane cainoLayer) {
		this.cainoLayer = cainoLayer;
	}
	
	public void setImgCainoCalmPoseLeft() {
    	this.caino.getImageView().setImage(imgCainoCalmPoseLeft);  
    }
    
    public void setImgCainoAttackLeft() {
    	this.caino.getImageView().setImage(imgCainoAttackLeft);  
    }
    
    public void setImgCainoKnockBackLeft() {
    	this.caino.getImageView().setImage(imgCainoKnockBackLeft);  
    }
    
    public void setImgCainoCalmPoseRight() {
    	this.caino.getImageView().setImage(imgCainoCalmPoseRight);  
    }
    
    public void setImgCainoAttackRight() {
    	this.caino.getImageView().setImage(imgCainoAttackRight);  
    }
    
    public void setImgCainoKnockBackRight() {
    	this.caino.getImageView().setImage(imgCainoKnockBackRight);  
    }

	public static Image getImgcainocalmposeleft() {
		return imgCainoCalmPoseLeft;
	}

	public static Image getImgcainoattackleft() {
		return imgCainoAttackLeft;
	}

	public static Image getImgcainoknockbackleft() {
		return imgCainoKnockBackLeft;
	}

	public static Image getImgcainocalmposeright() {
		return imgCainoCalmPoseRight;
	}

	public static Image getImgcainoattackright() {
		return imgCainoAttackRight;
	}

	public static Image getImgcainoknockbackright() {
		return imgCainoKnockBackRight;
	}

	public CainoModel getCainoModel() {
		return cainoModel;
	}

	public void setCainoModel(CainoModel cainoModel) {
		this.cainoModel = cainoModel;
	}

	public LuciferModel getLuciferModel() {
		return luciferModel;
	}

	public void setLuciferModel(LuciferModel luciferModel) {
		this.luciferModel = luciferModel;
	}

	public BossHealthView getCainoHealthView() {
		return cainoHealthView;
	}

	public void setCainoHealthView(BossHealthView cainoHealthView) {
		this.cainoHealthView = cainoHealthView;
	}

	public AsteroidView getAsteroidView() {
		return asteroidView;
	}

	public void setAsteroidView(AsteroidView asteroidView) {
		this.asteroidView = asteroidView;
	}

	public Thread getFather() {
		return father;
	}
	
}
