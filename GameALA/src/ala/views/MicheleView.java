package ala.views;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import ala.models.MicheleModel;
import javafx.animation.PathTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.util.Duration;

/**
 * MicheleView class
 * 
 */
public class MicheleView implements Boss{
	//Attributes:
	private final static Image imgMicheleCalmPose = new Image(MicheleView.class.getResource("/Michele.gif").toExternalForm()); //"calm" pose
	private final static Image imgMicheleFireAttack = new Image(MicheleView.class.getResource("/MicheleAtt.gif").toExternalForm());
	private final static Image imgMicheleSwordAttack = new Image(MicheleView.class.getResource("/MicheleSwordAtt.gif").toExternalForm());

	private MicheleVisualEntity michele;
	private BossHealthView micheleHealthBar;
	private LightBallView lightBallView;

	private Pane micheleLayer;
	private Thread thread;
	private Thread thread2;
	private TranslateTransition transition;
	private PathTransition pTransition;
    private Random random = new Random();
	private MicheleModel micheleModel;
    private Path path1;
    private Path path2;
    private Path pathSword;
    private boolean fireAttacksRunning;
    
    private Thread father;

    //Constructor:
    /**
	  * Constructor
	  * 
	  * @param micheleLayer
	  * @param micheleModel
	  * @param lightBallView
	  * @param micheleHealthBar
	  * @param father
	  * 
	  */
	public MicheleView(Pane micheleLayer, MicheleModel micheleModel, LightBallView lightBallView, BossHealthView micheleHealthBar, Thread father) {
		this.micheleModel = micheleModel;
		this.michele = new MicheleVisualEntity(micheleLayer, imgMicheleCalmPose, micheleModel);
		
		this.lightBallView = lightBallView;
		
		this.micheleLayer = micheleLayer;
		
		transition = new TranslateTransition();
		pTransition = new PathTransition();

		path1 = new Path();
		path2 = new Path();
		pathSword = new Path();

		this.micheleHealthBar = micheleHealthBar;

		this.fireAttacksRunning = false;

		this.father = father;
		run();
	}

	/**
	 * Michele fires LightBall
	 * 
	 */
	public void micheleFire() {
		michele.getImageView().setImage(imgMicheleFireAttack);
		LightBall();
	}
	
	/**
	 * Set Michele to calm position
	 * 
	 */
	public void micheleCalmPose() {
		michele.getImageView().setImage(imgMicheleCalmPose);
	}

	@Override
	/**
	 * Run method for Michele's animation
	 * 
	 */
	public void run() {
       	thread = new Thread() {
    		public void run() {
    			int rand;
    	    	enterStageMichelePath();
        		try {
					Thread.sleep(4000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

    			transition.stop();
    			
    			while(micheleModel.isAlive()) {
    				if(getFather().getState().toString() == "TERMINATED") {
    					micheleModel.setHealth(0);
    				}
	    				rand = random.nextInt(2);
	    				switch(rand) {
	    					case 0:
	    						if(micheleModel.isAlive() || getFather().getState().toString() != "TERMINATED") {
	    							micheleGoLeftFirstTime();
	    						}
	
	    		    			try {
	    							Thread.sleep(1000);
	    						} catch (InterruptedException e) {
	    							// TODO Auto-generated catch block
	    							e.printStackTrace();
	    						}
	    		    	
	    		    			pTransition.stop();
	    						
	    		    			if(micheleModel.isAlive() || getFather().getState().toString() != "TERMINATED") {
	    		    				movingMichele();
	    	        				setFireAttackRunning(true);
	    	        				fireCounter();
	    		    			}
	    	        			
	    	    				try {
	    							Thread.sleep(4020);
	    						} catch (InterruptedException e) {
	    							// TODO Auto-generated catch block
	    							e.printStackTrace();
	    						}
	    	    				
    	    					setFireAttackRunning(false);
	    	    				
	    	    				if(micheleModel.isAlive() || getFather().getState().toString() != "TERMINATED") {
	    	    					micheleFromLeftToCenter();
	    	    				}
	    	    				
	    	    				try {
	    							Thread.sleep(1000);
	    						} catch (InterruptedException e) {
	    							// TODO Auto-generated catch block
	    							e.printStackTrace();
	    						}
	    	    				
	    						break;
	    					case 1:
	    						if(micheleModel.isAlive() ||  getFather().getState().toString() != "TERMINATED") {
	    							micheleSwordAttack();
	    						}
	    						
	    	    				try {
	    							Thread.sleep(6000);
	    						} catch (InterruptedException e) {
	    							// TODO Auto-generated catch block
	    							e.printStackTrace();
	    						}
	    	    				
	    	    				break;
	    				}
	    				pTransition.stop();
	    			}
    			}
		};
		thread.start();
	}
	
	/**
	 * Counter for firing intervalls
	 * 
	 */
	public void fireCounter() {
		thread2 = new Thread() {
			public void run() {
				int rand;
				while(isFireAttacksRunning() && micheleModel.isAlive()) {

					if( getFather().getState().toString() != "TERMINATED") {
						
						rand = random.nextInt(3);
						try {
							TimeUnit.SECONDS.sleep(rand);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace(); 
						}
						if((isFireAttacksRunning() && micheleModel.isAlive())) {
							micheleFire();
						
							try {
								TimeUnit.SECONDS.sleep(1);
							} catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						
							transition.stop();
						}
	
						if(micheleModel.isAlive()) {
							micheleCalmPose();
						}
					}
				}
			}
		};
		thread2.start();
	}

	/**
	 * Stop all transitions when Michele dies
	 * 
	 */
	public void stop() {
		pTransition.stop();
		transition.stop();
	}

	/**
	 * Michele entering transition
	 * 
	 */
	public void enterStageMichelePath(){
		transition.setNode(getMichele());
	   	transition.setDuration(Duration.millis(4000));
	   	transition.setToY(+400);
	   	transition.play();
	}

	/**
	 * Move Michele to left for first time
	 * 
	 */
	public void micheleGoLeftFirstTime() {
	   	pTransition.setNode(getMichele());
	   	pTransition.setDuration(Duration.millis(1000));
	   	pTransition.setAutoReverse(false);
	    
	   	path1.getElements().add(new MoveTo(360, 625));
	   	path1.getElements().add(new LineTo(-100, 625));
	    
	    pTransition.setPath(path1);
	    	
	   	pTransition.play();
	   	path1.getElements().clear();
	}
	    
	/**
	 * Move Michele from left to center
	 * 
	 */
	public void micheleFromLeftToCenter() {
	   	pTransition.setNode(getMichele());
	   	pTransition.setDuration(Duration.millis(1000));
	   	pTransition.setAutoReverse(false);
	   	pTransition.setCycleCount(1);
	    
	   	path1.getElements().add(new MoveTo(-100, 625));
	   	path1.getElements().add(new LineTo(360, 625));
	    
	    pTransition.setPath(path1);
	    	
	   	pTransition.play();
	   	path1.getElements().clear();
	}
	
	/**
	 * Move Michele
	 * 
	 */
	public void movingMichele() {
	   	pTransition.setNode(getMichele());
	   	pTransition.setDuration(Duration.millis(2000));
	   	pTransition.setAutoReverse(true);
	   	pTransition.setCycleCount(2);
	    
	   	path2.getElements().add(new MoveTo(-100, 625));
	   	path2.getElements().add(new LineTo(900, 625));
	    
	    pTransition.setPath(path2);
	    
	   	pTransition.play();
	   	path2.getElements().clear();
	}
	
	/**
	 * Michele LightBall attack
	 * 
	 */
	public void LightBall() {
		transition.setNode(lightBallView.getLayer());
	   	transition.setDuration(Duration.millis(1000));
		
		transition.setFromY(300);
		transition.setFromX(micheleModel.getX()+100);
		transition.setToY(1000);
		transition.setToX(micheleModel.getX()+100);
		transition.play();
	}
	
	/**
	 * Michele sword attack in random directions
	 * 
	 */
	public void micheleSwordAttack() {
		michele.getImageView().setImage(MicheleView.imgMicheleSwordAttack);
		int rand = random.nextInt(6);
		
	   	pTransition.setNode(getMichele());
	   	pTransition.setDuration(Duration.millis(3000));
	   	pTransition.setAutoReverse(true);
	   	
		switch(rand) {
			case 0:
			   	pathSword.getElements().add(new MoveTo(360, 625));
			   	pathSword.getElements().add(new LineTo(-100, 1125));
			   	pathSword.getElements().add(new LineTo(700, 1125));
			   	pathSword.getElements().add(new LineTo(700, 625));
			   	pathSword.getElements().add(new LineTo(1000,1125));
			   	
			   	pTransition.setPath(pathSword);
			   	break;
			case 1:
			   	pathSword.getElements().add(new MoveTo(360, 625));
			   	pathSword.getElements().add(new LineTo(1000, 1125));
			   	pathSword.getElements().add(new LineTo(300, 1125));
			   	pathSword.getElements().add(new LineTo(300, 625));
			   	pathSword.getElements().add(new LineTo(0,1125));
			   	
			   	pTransition.setPath(pathSword);
			   	break;
			case 2:
			   	pathSword.getElements().add(new MoveTo(360, 625));
			   	pathSword.getElements().add(new LineTo(-100, 1525));
			   	pathSword.getElements().add(new LineTo(1000, 625));
			   	pathSword.getElements().add(new LineTo(1000, 1125));
			   	pathSword.getElements().add(new LineTo(-100, 625));
			   	
			   	pTransition.setPath(pathSword);
			   	break;
			case 3:
			   	pathSword.getElements().add(new MoveTo(360, 625));
			   	pathSword.getElements().add(new LineTo(1000, 1125));
			   	pathSword.getElements().add(new LineTo(1000, 625));
			   	pathSword.getElements().add(new LineTo(-100, 1525));
			   	pathSword.getElements().add(new LineTo(-100, 625));
			   	 
			   	pTransition.setPath(pathSword);
			   	break;
			case 4:
			   	pathSword.getElements().add(new MoveTo(360, 625));
			   	pathSword.getElements().add(new LineTo(-100, 1125));
			   	pathSword.getElements().add(new LineTo(500, 500));
			   	pathSword.getElements().add(new LineTo(500, 1125));
			   	pathSword.getElements().add(new LineTo(500, 500));
			   	pathSword.getElements().add(new LineTo(1000, 1125));
			   	
			   	pTransition.setPath(pathSword);
			   	break;
			case 5:
			   	pathSword.getElements().add(new MoveTo(360, 625));
			   	pathSword.getElements().add(new LineTo(1000, 1125));
			   	pathSword.getElements().add(new LineTo(500, 500));
			   	pathSword.getElements().add(new LineTo(500, 1125));
			   	pathSword.getElements().add(new LineTo(500, 500));
			   	pathSword.getElements().add(new LineTo(-100, 1125));
			   	
			   	pTransition.setPath(pathSword);
			   	break;
			}
		
	   	pTransition.setCycleCount(2);
	   	pTransition.play();
	   	pathSword.getElements().clear();
	}
	
	//Getters and setters:
	public static Image getImgMicheleCalmPose() {
		return imgMicheleCalmPose;
	}
	
	public Pane getMichele() {
		return this.micheleLayer;
	}

	public MicheleModel getMicheleModel() {
		return micheleModel;
	}

	public BossHealthView getMicheleHealthBar() {
		return micheleHealthBar;
	}

	public MicheleVisualEntity getMicheleVisualEntity() {
		return michele;
	}

	public void setMichele(MicheleVisualEntity michele) {
		this.michele = michele;
	}
	
	public static Image getImgMicheleFireAttack() {
		return imgMicheleFireAttack;
	}

	public static Image getImgMicheleSwordAttack() {
		return imgMicheleSwordAttack;
	}

	public boolean isFireAttacksRunning() {
		return fireAttacksRunning;
	}
	
	public void setFireAttackRunning(boolean fireAttackRunning) {
		this.fireAttacksRunning = fireAttackRunning;
	}

	public LightBallView getLightBallView() {
		return this.lightBallView;
	}

	public Thread getFather() {
		return father;
	}
}
