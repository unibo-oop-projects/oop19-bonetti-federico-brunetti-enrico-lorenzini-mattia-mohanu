package ala.views;

import ala.models.LuciferBasicModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class LuciferBasicView extends GameObjectAliveView{
	//Attributes:
	private static final double X_BARS_POSITION = 10;
    private static final double Y_HEALTH_BAR_POSITION = 650;
    private static final double Y_STAMINA_BAR_POSITION = 670;    
    
    private LuciferBasicModel luciferBasicModel;
    LuciferHealthView luciferHealthView;
    LuciferStaminaView luciferStaminaView;
    
    public LuciferBasicView(Pane layer, Image image, LuciferBasicModel luciferBasicModel) {
    	super(layer, image, luciferBasicModel);
    	this.luciferBasicModel = luciferBasicModel;

    	this.luciferHealthView = new LuciferHealthView(layer, X_BARS_POSITION, Y_HEALTH_BAR_POSITION); //change the zero
    	this.luciferStaminaView = new LuciferStaminaView(layer, X_BARS_POSITION, Y_STAMINA_BAR_POSITION);
    }
    
    //Getters&Setters: 
	public LuciferBasicModel getLuciferFlyModel() {
		return luciferBasicModel;
	}

	public void setLuciferFlyModel(LuciferBasicModel luciferFlyModel) {
		this.luciferBasicModel = luciferFlyModel;
	}

	public LuciferHealthView getLuciferHealthView() {
		return luciferHealthView;
	}

	public LuciferStaminaView getLuciferStaminaView() {
		return luciferStaminaView;
	}
}
