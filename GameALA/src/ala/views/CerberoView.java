package ala.views;

import java.util.Random;

import ala.models.CerberoModel;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

/**
 * CerberoView class
 * 
 */
public class CerberoView implements Boss{
	//Attributes:
	private static Image imgCerberoCalmPose = new Image(CerberoView.class.getResource( "/Cerbero1.gif").toExternalForm()); //"calm" pose
	private static Image imgCerberoBiting = new Image(CerberoView.class.getResource( "/Cerbero2.gif").toExternalForm());
	private static Image imgCerberoFireAttack = new Image(CerberoView.class.getResource( "/Cerbero3.gif").toExternalForm());
	private static Image imgCerberoBody = new Image(CerberoView.class.getResource( "/CerberoBody.gif").toExternalForm());
	private static Image imgExplosion = new Image(CerberoView.class.getResource( "/bigExplosion.gif").toExternalForm());
	
	private CerberoBodyPartView firstHead;
	private CerberoBodyPartView secondHead;
	private CerberoBodyPartView thirdHead;
	private CerberoBodyPartView body;
	
	private BossHealthView cerberoHealthBar;

	private Pane cerberoLayer;
	private Thread thread;
	private TranslateTransition transition;
    private Random random = new Random();
    private CerberoModel cerberoModel;

    private FireBallView fireBallView;
    private FireRainView fireRainView;
    
    private Thread father;

    //Constructor:
    /**
	  * Constructor
	  * 
	  * @param cerberoLayer
	  * @param cerberoModel
	  * @param fireBallView
	  * @param fireRainView
	  * @param cerberoHealthBar
	  * @param father
	  * 
	  */
    public CerberoView(Pane cerberoLayer, CerberoModel cerberoModel, FireBallView fireBallView, FireRainView fireRainView, BossHealthView cerberoHealthBar, Thread father) {
    	this.cerberoLayer = cerberoLayer;
      	body = new CerberoBodyPartView(cerberoLayer, imgCerberoBody, cerberoModel.getCerberoBody());
    	firstHead = new CerberoBodyPartView(cerberoLayer, imgCerberoCalmPose, cerberoModel.getFirstHead());
    	secondHead = new CerberoBodyPartView(cerberoLayer, imgCerberoCalmPose, cerberoModel.getSecondHead());
    	thirdHead = new CerberoBodyPartView(cerberoLayer, imgCerberoCalmPose, cerberoModel.getThirdHead());
    	
    	this.cerberoHealthBar = cerberoHealthBar;
    
    	//alignThreeHeads(2450, 700);
    	//alignThreeHeads(1250, 300);
    
    	this.cerberoModel = cerberoModel;
    
    	this.fireBallView = fireBallView;
    	this.fireRainView = fireRainView;
    
    	transition = new TranslateTransition();
    
    	alignThreeHeads(cerberoModel.getFirstHead().getX(), cerberoModel.getFirstHead().getY());
    
    	this.father = father;
    	run();
    }

    //Getters&Setters:
    public CerberoModel getCerberoModel() {
    	return this.cerberoModel;
    }
    
    public static Image getImgCerberoCalmPose() {
		return imgCerberoCalmPose;
	}

	public static void setImgCerberoCalmPose(Image imgCerberoCalmPose) {
		CerberoView.imgCerberoCalmPose = imgCerberoCalmPose;
	}

	public static Image getImgCerberoBiting() {
		return imgCerberoBiting;
	}

	public static void setImgCerberoBiting(Image imgCerberoBiting) {
		CerberoView.imgCerberoBiting = imgCerberoBiting;
	}

	public static Image getImgCerberoFireAttack() {
		return imgCerberoFireAttack;
	}

	public static void setImgCerberoFireAttack(Image imgCerberoFireAttack) {
		CerberoView.imgCerberoFireAttack = imgCerberoFireAttack;
	}

	public static Image getImgCerberoBody() {
		return imgCerberoBody;
	}

	public static void setImgCerberoBody(Image imgCerberoBody) {
		CerberoView.imgCerberoBody = imgCerberoBody;
	}

	public Pane getCerberoLayer() {
		return cerberoLayer;
	}
	
	public FireBallView getFireBallView() {
		return fireBallView;
	}

	public FireRainView getFireRainView() {
		return fireRainView;
	}

	public BossHealthView getCerberoHealthBar() {
		return cerberoHealthBar;
	}

	public CerberoBodyPartView getFirstHead() {
		return firstHead;
	}

	//Methods:
	/**
	  * Set Cerbero's heads positions
	  * 
	  * @param x
	  * 	   Cerbero x position
	  * @param y
	  * 	   Cerbero y position
	  */
	public void setPos(double x, double y)
    {
    	this.firstHead.getGameObjectModel().setX(x);
    	this.secondHead.getGameObjectModel().setX(x + 100);
    	this.thirdHead.getGameObjectModel().setX(x + 200);
    	this.firstHead.getGameObjectModel().setY(y);
    	this.secondHead.getGameObjectModel().setY(y);
    	this.thirdHead.getGameObjectModel().setY(y);
    }
	
	/**
	  * Align Cerbero's heads
	  * 
	  * @param x
	  * 	   Cerbero x position
	  * @param y
	  * 	   Cerbero y position
	  */
	public void alignThreeHeads(double x, double y) {
    	this.firstHead.setTo(x, y);
    	this.secondHead.setTo(x+100, y);
    	this.thirdHead.setTo(x+200, y);
    	this.body.setTo(x+600, y);
    }
	
    public Pane getCerbero() {
    	return this.cerberoLayer;
    }
    
    /**
	  * Set Cerbero's calm position
	  * 
	  */
    public void calmPose() {
    	firstHead.getImageView().setImage(imgCerberoCalmPose);
    	secondHead.getImageView().setImage(imgCerberoCalmPose);
    	thirdHead.getImageView().setImage(imgCerberoCalmPose);
    }
    
    /**
	  * Set Cerbero's byting animation
	  * 
	  */
    public void bytingAnimation() {
    	firstHead.getImageView().setImage(imgCerberoBiting);
    	secondHead.getImageView().setImage(imgCerberoBiting);
    	thirdHead.getImageView().setImage(imgCerberoBiting);
    }
    
    /**
	  * Set Cerbero fire attack animation
	  * 
	  */
    public void fireAttack() {
    	firstHead.getImageView().setImage(imgCerberoCalmPose);
    	secondHead.getImageView().setImage(imgCerberoFireAttack);
    	thirdHead.getImageView().setImage(imgCerberoCalmPose);
    }
    
    /**
	  * Cerbero fire rain animation
	  * 
	  */
    public void fireRain() {
    	firstHead.getImageView().setImage(imgCerberoCalmPose);
    	secondHead.getImageView().setImage(imgCerberoCalmPose);
    	thirdHead.getImageView().setImage(imgCerberoFireAttack);
    }
    
    /**
	  * Cerbero explode animation
	  * 
	  */
    public void explode() {
    	firstHead.getImageView().setImage(imgExplosion);
    	secondHead.getImageView().setImage(imgExplosion);
    	thirdHead.getImageView().setImage(imgExplosion);
    }
    
    public Thread getFather() {
    	return this.father;
    }

	@Override
	/**
	  * Run method for Cerbero's animation
	  * 
	  */
	public void run() {
		this.thread = new Thread() {
    		public void run() {
    				int rand;
		    			
		    	    	enterStageCerberoPath();
		    	    	
		    	    	try {
							Thread.sleep(4000);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
		    	    	
		    	    	transition.stop();
	    	    	
	    	    	while(cerberoModel.getFirstHead().isAlive() && getFather().getState().toString() != "TERMINATED") {
	    	    		
	    	    		
	    	    		for(int i = 0; i < 3; i++) {
		
								rand = random.nextInt(3);
		    	    			
		    	    			if(!cerberoModel.getFirstHead().isAlive()) {
		    	    				rand = -1;
		    	    			}
		    	    			
		    	    			if(rand == 0) {
		    	    				cerberoByte();
		    	    			
		    	    				try {
										Thread.sleep(1000);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
		    	    		
		    	    				transition.stop();
		    	    		
		    	    				ceberoByteBack();
		    	    				try {
										Thread.sleep(1000);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
		    	    			
		    	    				transition.stop();
		    	    			}
		    	    			
		    	    			if(rand == 1) {
		    	    				cerberoFireBall();
		    	    				try {
										Thread.sleep(1000);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
		    	    				
		    	    				transition.stop();
		    	    				fireBallEnd();
		    	    				try {
										Thread.sleep(100);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
		    	    				transition.stop();
		    	    			}
		    	    			
		    	    			if(rand == 2) {
		    	    				cerberoFireRain();
		    	    				try {
										Thread.sleep(1000);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
		    	    				transition.stop();
		    	    				fireRainEnd();
		    	    				try {
										Thread.sleep(100);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
		    	    				transition.stop();
		    	    			}	
		    	    		}
	
	    	    		//Cerbero Recover Time
	
	    	    		if(cerberoModel.getFirstHead().isAlive() && getFather().getState().toString() != "TERMINATED") {
	    	    		
	    	    			calmPose();
		    				try {
								Thread.sleep(5000);
							} catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
	    	    		}
	    	    	}
	    	    	explode();
	    		}
    	};
        thread.start();
	}
	/**
	  * Cerbero entering transition
	  * 
	  */
	    public void enterStageCerberoPath() {
	    	transition.setNode(getCerbero());
	    	transition.setDuration(Duration.millis(4000));
	    	transition.setFromY(0);
	    	transition.setToX(-600);
	    	transition.setToY(0);
	    	transition.play();
	    }
	    
	    /**
		  * Cerbero byte
		  * 
		  */
	    public void cerberoByte() {
	    	bytingAnimation();
	    	transition.setNode(getCerbero());
	    	transition.setDuration(Duration.millis(1000));
	    	//transition.setToX(-1800);
	    	transition.setFromY(0);
	    	transition.setFromX(-600);
	    	transition.setToX(-1300);
	    	transition.setToY(0);
	    	transition.play();
	    }
	    
	    /**
		  * Cerbero byte back
		  * 
		  */
	    public void ceberoByteBack() {
	    	transition.setNode(getCerbero());
	    	transition.setDuration(Duration.millis(1000));
	    	transition.setFromY(0);
	    	transition.setFromX(-1300);
	    	transition.setToX(-600);
	    	transition.setToY(0);
	    	transition.play();
	    }
	    
	    /**
		  * start fireBall
		  * 
		  */
	    public void cerberoFireBall() {
	    	fireAttack();
	    	transition.setNode(this.fireBallView.getLayer());
	    	transition.setDuration(Duration.millis(1000));
	    	//transition.setToX(-1600);
	    	transition.setFromY(150);
	    	transition.setFromX(1000);
	    	transition.setToX(0);
	    	transition.setToY(150);
	    	//canCreateObjectsInScene.addGameObject(objectsInScene, new FireBallController(new FireBallModel(cerberoModel.getCerbero(), 0, 0, 0), 2, 0, 0));
	    	transition.play();
	    }

	    /**
		  * end fireBall
		  * 
		  */
	    public void fireBallEnd() {
	    	transition.setNode(this.fireBallView.getLayer());
	    	transition.setDuration(Duration.millis(1));
	    	transition.setFromY(0);
	    	transition.setFromX(0);
	    	transition.setToX(0);
	    	transition.play();
	    }

	    /**
		  * start fireRain
		  * 
		  */
	    public void cerberoFireRain() {
	    	fireRain();
	    	transition.setNode(this.fireRainView.getFireRainLayer());
	    	transition.setDuration(Duration.millis(1000));
	    	transition.setFromY(0);
	    	transition.setToY(1200);
	    	transition.setFromX(0);
	    	transition.setToX(0);
	    	transition.play();
	    }

	    /**
		  * End fireRain
		  * 
		  */
	    public void fireRainEnd() {
	    	transition.setNode(this.fireRainView.getFireRainLayer());
	    	transition.setDuration(Duration.millis(1));
	    	transition.setToY(0);
	    	transition.play();
	    }
}
