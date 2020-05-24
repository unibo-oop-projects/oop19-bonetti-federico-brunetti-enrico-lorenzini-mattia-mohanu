package ala.views;

import ala.models.CainoModel;
import javafx.animation.PathTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.shape.CubicCurveTo;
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
	private Path path1;
	
	private CainoVisualEntity caino;
	private MoonView moonView;
	
	private CainoModel cainoModel;
	
	public CainoView(Pane cainoLayer, CainoModel cainoModel, MoonView moonView, BossHealthView cerberoHealthBar) {
		this.caino = new CainoVisualEntity(cainoLayer, imgCainoCalmPoseLeft, cainoModel);
		this.cainoLayer = cainoLayer;
		this.cainoModel = cainoModel;

		this.pathTransition = new PathTransition();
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
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				cainoGoToBattlefield();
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
	   	pathTransition.setDuration(Duration.millis(2000));
	   	pathTransition.setAutoReverse(false);
	   	pathTransition.setCycleCount(1);
	    
	   	path1.getElements().add(new MoveTo(370, 200));
	   	path1.getElements().add(new CubicCurveTo(370, 200, 400, 600, 400, 900));
	   	
	    pathTransition.setPath(path1);
	    	
	   	pathTransition.play();
	   	path1.getElements().clear();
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
	
}
