package ala.views;

import java.util.List;
import ala.models.DrawNormalLevelModel;
import ala.models.HellShootingEnemyModel;
import ala.models.HellShootingMiniBossModel;
import ala.models.HellWalkingEnemyModel;
import ala.models.HellWalkingMiniBossModel;
import ala.models.LuciferFlyModel;
import ala.models.LuciferModel;
import ala.models.PlatformModel;
import ala.models.PurgatoryShootingEnemyModel;
import ala.models.PurgatoryShootingMiniBossModel;
import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.models.ParadiseShootingMiniBossModel;
import ala.models.ParadiseWalkingEnemyModel;
import ala.models.ParadiseWalkingMiniBossModel;
import ala.views.ParadiseShootingEnemyView;
import javafx.scene.layout.Pane;

public class DrawNormalLevelView {
	
	private DrawNormalLevelModel drawNormalLevelModel;
	private List<GameObjectView> staticObjectsInSceneViews;

	private List<StandardEnemyView> aliveCharactersInSceneViews;
	private Pane enemiesLayer;
	private Pane platformLayer;
	private Pane luciferLayer;
	
	private LuciferBasicView luciferBasicView;
	
	//private Pane appRoot = new Pane();
    //private Pane gameRoot = new Pane();
	
	public DrawNormalLevelView(Pane enemiesLayer, Pane platformLayer, Pane luciferLayer, DrawNormalLevelModel drawNormalLevelModel,List<GameObjectView> staticObjectsInSceneView,List<StandardEnemyView> aliveCharactersInSceneView, LuciferBasicView luciferBasicView) {
		this.enemiesLayer = enemiesLayer;
		this.platformLayer = platformLayer;
		this.luciferLayer = luciferLayer;
		
		this.drawNormalLevelModel = drawNormalLevelModel;
		
		this.staticObjectsInSceneViews = staticObjectsInSceneView;
		this.aliveCharactersInSceneViews = aliveCharactersInSceneView;
		
		this.luciferBasicView = luciferBasicView;
		
		this.initContentView();
	}

    private void initContentView() {
    	//Enemies
        for(int i=0; i<this.drawNormalLevelModel.getAliveCharactersInSceneModels().size();i++) {
    		switch(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i).getType()) {
    		    case 3: switch(this.drawNormalLevelModel.getLvlType()){ //spawn walking enemy chunk
                              case 1: aliveCharactersInSceneViews.add(new HellWalkingEnemyView(this.enemiesLayer,(HellWalkingEnemyModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 2: aliveCharactersInSceneViews.add(new PurgatoryWalkingEnemyView(this.enemiesLayer,(PurgatoryWalkingEnemyModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 3: aliveCharactersInSceneViews.add(new ParadiseWalkingEnemyView(this.enemiesLayer,(ParadiseWalkingEnemyModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                         }
	                     break;
                case 4: switch(this.drawNormalLevelModel.getLvlType()){ //spawn shooting enemy chunk
                              case 1: aliveCharactersInSceneViews.add(new HellShootingEnemyView(this.enemiesLayer,(HellShootingEnemyModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 2: aliveCharactersInSceneViews.add(new PurgatoryShootingEnemyView(this.enemiesLayer,(PurgatoryShootingEnemyModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 3: aliveCharactersInSceneViews.add(new ParadiseShootingEnemyView(this.enemiesLayer,(ParadiseShootingEnemyModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                        }
                        break;
                case 5: switch(this.drawNormalLevelModel.getLvlType()){ //spawn shooting enemy chunk
                              case 1: aliveCharactersInSceneViews.add(new HellWalkingMiniBossView(this.enemiesLayer,(HellWalkingMiniBossModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 2: aliveCharactersInSceneViews.add(new PurgatoryWalkingMiniBossView(this.enemiesLayer,(PurgatoryWalkingMiniBossModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 3: aliveCharactersInSceneViews.add(new ParadiseWalkingMiniBossView(this.enemiesLayer,(ParadiseWalkingMiniBossModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                        }
                        break;
                case 6: switch(this.drawNormalLevelModel.getLvlType()){ //spawn shooting enemy chunk
                              case 1: aliveCharactersInSceneViews.add(new HellShootingMiniBossView(this.enemiesLayer,(HellShootingMiniBossModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 2: aliveCharactersInSceneViews.add(new PurgatoryShootingMiniBossView(this.enemiesLayer,(PurgatoryShootingMiniBossModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                              case 3: aliveCharactersInSceneViews.add(new ParadiseShootingMiniBossView(this.enemiesLayer,(ParadiseShootingMiniBossModel)(this.drawNormalLevelModel.getAliveCharactersInSceneModels().get(i))));
                              break;
                        }
                        break;
    		}
		 }
    
    	//Platforms
        for(int i=0; i<this.drawNormalLevelModel.getStaticObjectsInSceneModels().size();i++) {
		    switch(this.drawNormalLevelModel.getStaticObjectsInSceneModels().get(i).getType()) {
		        case 1: this.staticObjectsInSceneViews.add(new HellPlatformView(this.platformLayer,(PlatformModel)(this.drawNormalLevelModel.getStaticObjectsInSceneModels().get(i))));
			            break;
		        case 2: //Bonus objectNot implemented yet.
		                break;
		    }
	    }
        
        //Lucifer:
        switch(this.drawNormalLevelModel.getLvlType()) {
            case 1: this.luciferBasicView = new LuciferView( luciferLayer, (LuciferModel)this.drawNormalLevelModel.getLuciferBasicModel());
        	break;
            case 2: this.luciferBasicView = new LuciferView( luciferLayer, (LuciferModel)this.drawNormalLevelModel.getLuciferBasicModel());
        	break;
            case 3: this.luciferBasicView = new LuciferFlyView( luciferLayer, (LuciferFlyModel)this.drawNormalLevelModel.getLuciferBasicModel());
        	break;
        	
        }
    /*
        player.translateXProperty().addListener((obs, old, newValue) -> {
            int offset = newValue.intValue();

            if (offset > 640 && offset < levelWidth - 640) {
                gameRoot.setLayoutX(-(offset - 640));
            }
        });

        appRoot.getChildren().addAll(bg, gameRoot);*/
    }

    //Getter & Setter
    public List<GameObjectView> getStaticObjectsInSceneViews() {
		return staticObjectsInSceneViews;
	}

	public List<StandardEnemyView> getAliveCharactersInSceneViews() {
		return aliveCharactersInSceneViews;
	}

	public LuciferBasicView getLuciferBasicView() {
		return luciferBasicView;
	}

	public DrawNormalLevelModel getDrawNormalLevelModel() {
		return drawNormalLevelModel;
	}
	
    
}
