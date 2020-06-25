package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class StandardEnemyView extends GameObjectAliveView {
    public StandardEnemyView(final Pane layer, final Image image, final StandardEnemyModel standardEnemyModel) {
        super(layer, image, standardEnemyModel);
    }
}

