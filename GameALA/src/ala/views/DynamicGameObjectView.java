package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class DynamicGameObjectView extends GameObjectView{
	//Attributes:
	private DynamicGameObjectModel dynamicGameObjectModel;

	//Constructors:
	public DynamicGameObjectView() {}
	
	public DynamicGameObjectView(Pane layer, Image image, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, image, dynamicGameObjectModel);
		this.dynamicGameObjectModel = dynamicGameObjectModel;
	}
	
	//Getters&Setters:
	public DynamicGameObjectModel getDynamicGameObjectModel() {
		return dynamicGameObjectModel;
	}

	public void setDynamicGameObjectModel(DynamicGameObjectModel dynamicGameObjectModel) {
		this.dynamicGameObjectModel = dynamicGameObjectModel;
	}
	
	//Methods:
	public void updateUI() {
        this.getImageView().relocate(this.getGameObjectModel().getX(), this.getGameObjectModel().getY());
        this.getImageView().setRotate(this.getGameObjectModel().getR());
    }
}
