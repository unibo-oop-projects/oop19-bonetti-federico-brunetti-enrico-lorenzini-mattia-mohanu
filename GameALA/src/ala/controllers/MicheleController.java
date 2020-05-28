package ala.controllers;

import java.util.List;

import ala.models.MicheleModel;
import ala.views.MicheleView;

public class MicheleController extends GameObjectAliveController implements BossPositionController{
	private MicheleModel micheleModel;
	private MicheleView micheleView;
	
	private LightBallController lightBallController;
	
	public MicheleController(MicheleModel micheleModel, MicheleView micheleView, List<DynamicGameObjectController> dynamicObjectsInScene){
		super(micheleModel, micheleView.getMicheleVisualEntity(), dynamicObjectsInScene);
		this.micheleModel = micheleModel;
		this.micheleView = micheleView;
		
		this.lightBallController = new LightBallController(this.micheleModel.getLightBallModel(), this.micheleView.getLightBallView());
	}
	
	@Override
    public void checkPosition() {
    	this.checkMichelePosition();
    	this.checkLightBall();
    }

    private void checkMichelePosition() {
    	this.micheleModel.setX(400 + this.micheleView.getMichele().translateXProperty().getValue());
        this.micheleModel.setY(-450 + this.micheleView.getMichele().translateYProperty().getValue());
        this.micheleModel.manualHitBoxMovement(400 + micheleView.getMichele().translateXProperty().getValue(), 400 + micheleView.getMichele().translateXProperty().getValue() + micheleModel.getWidth(), -450 + micheleView.getMichele().translateYProperty().getValue(), -450 + micheleView.getMichele().translateYProperty().getValue() + this.micheleModel.getHeight());
	}

    private void checkLightBall() {
    	this.micheleModel.getLightBallModel().setX(this.micheleView.getLightBallView().getLayer().translateXProperty().getValue());
       	this.micheleModel.getLightBallModel().setY(-200 + this.micheleView.getLightBallView().getLayer().translateYProperty().getValue());
        this.micheleModel.getLightBallModel().manualHitBoxMovement(this.getMicheleModel().getLightBallModel().getX(), this.getMicheleModel().getLightBallModel().getX() + 64, -200 + this.getMicheleModel().getLightBallModel().getY(), -200 + this.getMicheleModel().getLightBallModel().getY() + 64);
    }

	public MicheleModel getMicheleModel() {
		return micheleModel;
	}

	public MicheleView getMicheleView() {
		return micheleView;
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		micheleView.getMicheleHealthBar().getStatusBar().setWidth(micheleView.getMicheleHealthBar().getStatusBar().getWidth() - (damage*1000)/micheleModel.getMaxHealth());
		if(!this.micheleModel.isAlive()) {
			this.micheleView.getMicheleVisualEntity().explode();
			this.micheleView.stop();
		}
	}

	public LightBallController getLightBallController() {
		return lightBallController;
	}
}
