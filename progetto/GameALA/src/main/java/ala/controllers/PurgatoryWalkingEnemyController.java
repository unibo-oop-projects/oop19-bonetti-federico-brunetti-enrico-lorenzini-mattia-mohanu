package ala.controllers;

import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import ala.models.StandardEnemyModel;
import ala.views.PurgatoryWalkingEnemyView;
import ala.views.PurgatoryWalkingMiniBossView;

public class PurgatoryWalkingEnemyController extends StandardEnemyController {

    //Attributes:
    private PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel;
    private PurgatoryWalkingEnemyView purgatoryWalkingEnemyView;

    //Constructors:
    public PurgatoryWalkingEnemyController(final PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel, final PurgatoryWalkingEnemyView purgatoryWalkingEnemyView) {
        super(purgatoryWalkingEnemyModel, purgatoryWalkingEnemyView);
        this.purgatoryWalkingEnemyModel = purgatoryWalkingEnemyModel;
        this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
        this.purgatoryWalkingEnemyView.purgatoryEnemyWalkingRight();
    }

    public PurgatoryWalkingEnemyController(final PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel, final PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView) {
        super(purgatoryWalkingMiniBossModel, purgatoryWalkingMiniBossView);
    }

    //Getters&setters:
    public final PurgatoryWalkingEnemyView getPurgatoryWalkingEnemyView() {
        return purgatoryWalkingEnemyView;
    }

    public final void setPurgatoryWalkingEnemyView(final PurgatoryWalkingEnemyView purgatoryWalkingEnemyView) {
        this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
    }

    //Methods:
    /**
     * come funziona.
     */
    public void moveEnemy() {
        if (this.purgatoryWalkingEnemyModel.isAlive()) {
            if (this.purgatoryWalkingEnemyModel.getDx() < 0) {
                this.purgatoryWalkingEnemyModel.setCurrentPosition(this.purgatoryWalkingEnemyModel.getCurrentPosition() - 1);
                if (this.purgatoryWalkingEnemyModel.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
                    this.purgatoryWalkingEnemyModel.setDx(-this.purgatoryWalkingEnemyModel.getDx());
                    this.purgatoryWalkingEnemyView.purgatoryEnemyWalkingRight();
                }
            }  else if (this.purgatoryWalkingEnemyModel.getDx() > 0) {
                this.purgatoryWalkingEnemyModel.setCurrentPosition(this.purgatoryWalkingEnemyModel.getCurrentPosition() + 1);
                if (this.purgatoryWalkingEnemyModel.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
                    this.purgatoryWalkingEnemyModel.setDx(-this.purgatoryWalkingEnemyModel.getDx());
                    this.purgatoryWalkingEnemyView.purgatoryEnemyWalkingLeft();
                }
            }
        }
    }
}

