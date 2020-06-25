package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class DynamicGameObjectView extends GameObjectView {
    //Attributes:
    private DynamicGameObjectModel dynamicGameObjectModel;

    //Constructor:
    public DynamicGameObjectView(final Pane layer, final Image image, final DynamicGameObjectModel dynamicGameObjectModel) {
        super(layer, image, dynamicGameObjectModel);
        this.dynamicGameObjectModel = dynamicGameObjectModel;
    }

    //Getters&Setters:
    public final DynamicGameObjectModel getDynamicGameObjectModel() {
        return dynamicGameObjectModel;
    }

    public final void setDynamicGameObjectModel(final DynamicGameObjectModel dynamicGameObjectModel) {
        this.dynamicGameObjectModel = dynamicGameObjectModel;
    }

    //Methods:
    public final void updateUI() {
        this.getImageView().relocate(this.getGameObjectModel().getX(), this.getGameObjectModel().getY());
        this.getImageView().setRotate(this.getGameObjectModel().getR());
    }
}
