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

public class CainoView implements Boss {
	private final static Image imgCainoCalmPoseLeft = new Image(MicheleView.class.getResource("/cainoCalmPoseLeft.gif").toExternalForm()); 
	private final static Image imgCainoAttackLeft = new Image(MicheleView.class.getResource("/cainoAttackLeft.gif").toExternalForm());
	private final static Image imgCainoKnockBackLeft = new Image(MicheleView.class.getResource("/cainoKnockBackLeft.gif").toExternalForm());
	private final static Image imgCainoCalmPoseRight = new Image(MicheleView.class.getResource("/cainoCalmPoseRight.gif").toExternalForm());
	private final static Image imgCainoAttackRight = new Image(MicheleView.class.getResource("/cainoAttackRight.gif").toExternalForm());
	private final static Image imgCainoKnockBackRight = new Image(MicheleView.class.getResource("/cainoKnockBackRight.gif").toExternalForm());
	
	private Thread thread;
	private TranslateTransition transition;
	private TranslateTransition moonTransition;
	private Pane cainoLayer;
	private PathTransition pathTransition;
	private PathTransition pathTransitionAttack;
	private Path path1;
	private CubicCurve cubicCurve;
	
	private CainoVisualEntity caino;
	private MoonView moonView;
	
	private CainoModel cainoModel;
	private LuciferModel luciferModel;
	
	public CainoView(Pane cainoLayer, CainoModel cainoModel, LuciferModel luciferModel, MoonView moonView, BossHealthView cerberoHealthBar) {
		this.caino = new CainoVisualEntity(cainoLayer, imgCainoCalmPoseLeft, cainoModel);
		this.cainoLayer = cainoLayer;
		this.cainoModel = cainoModel;
		this.luciferModel = luciferModel;
		this.cubicCurve = new CubicCurve();

		this.pathTransition = new PathTransition();
		this.pathTransitionAttack = new PathTransition();
		this.path1 = new Path();
		this.transition = new TranslateTransition();
		this.moonTransition = new TranslateTransition();

		this.moonView = moonView;

		run();
	}

	@Override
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
				
				while(true) {
				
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
				
			}
		};
		thread.start();
	}
	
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
	    this.cubicCurve.setEndY(825);

	   	pathTransition.setPath(cubicCurve);	    	
	   	pathTransition.play();
	}
	
	public void cainoAttack() {
		pathTransitionAttack.setNode(getCainoLayer());
	   	pathTransitionAttack.setDuration(Duration.millis(1000));
	   	pathTransitionAttack.setAutoReverse(false);
	   	pathTransitionAttack.setCycleCount(1);
	   	
   		path1.getElements().add(new MoveTo(cainoModel.getX() - 300, 825));
	   	path1.getElements().add(new LineTo(luciferModel.getX() - 300, 825));
	   	
	   	pathTransitionAttack.setPath(path1);	    	
	   	pathTransitionAttack.play();
	   	path1.getElements().clear();
	}
	
	public void cainoAttackAnimation(){
		if(luciferModel.getX() > cainoModel.getX()) {
			caino.getImageView().setImage(imgCainoAttackLeft);
		} else {
			caino.getImageView().setImage(imgCainoAttackRight);
		}
	}
	
	public void cainoCalmPose(){
		if(luciferModel.getX() > cainoModel.getX()) {
			caino.getImageView().setImage(imgCainoCalmPoseLeft);
		} else {
			caino.getImageView().setImage(imgCainoCalmPoseRight);
		}
	}
	
	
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
	
}
