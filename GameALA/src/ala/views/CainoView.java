package ala.views;

import ala.models.CainoModel;
import javafx.animation.PathTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.shape.CubicCurve;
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
	private CubicCurve cubicCurve;
	
	private CainoVisualEntity caino;
	private MoonView moonView;
	
	private CainoModel cainoModel;
	
	public CainoView(Pane cainoLayer, CainoModel cainoModel, MoonView moonView, BossHealthView cerberoHealthBar) {
		this.caino = new CainoVisualEntity(cainoLayer, imgCainoCalmPoseLeft, cainoModel);
		this.cainoLayer = cainoLayer;
		this.cainoModel = cainoModel;
		this.cubicCurve = new CubicCurve();

		this.pathTransition = new PathTransition();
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
	
}
