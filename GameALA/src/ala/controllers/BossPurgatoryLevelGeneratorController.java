package ala.controllers;

import ala.models.BossPurgatoryLevelGeneratorModel;
import ala.views.BossPurgatoryLevelGeneratorView;

public class BossPurgatoryLevelGeneratorController extends NormalPurgatoryLevelGeneratorController {
	private BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel;
	private BossPurgatoryLevelGeneratorView bossPurgatoryLevelGeneratorView;

	private CainoController cainoController;
	
	public BossPurgatoryLevelGeneratorController(BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel, BossPurgatoryLevelGeneratorView bossPurgatoryLevelGeneratorView) {
		super(bossPurgatoryLevelGeneratorModel, bossPurgatoryLevelGeneratorView);

		this.bossPurgatoryLevelGeneratorModel = bossPurgatoryLevelGeneratorModel;
		this.bossPurgatoryLevelGeneratorView = bossPurgatoryLevelGeneratorView;

		this.cainoController = new CainoController(bossPurgatoryLevelGeneratorModel.getCainoModel(), bossPurgatoryLevelGeneratorView.getCainoView(), getDynamicObjectsInScene());
		getDynamicObjectsInScene().add(cainoController.getMoonController());
	}

	public BossPurgatoryLevelGeneratorView getBossPurgatoryLevelGeneratorView() {
		return bossPurgatoryLevelGeneratorView;
	}

	public BossPurgatoryLevelGeneratorModel getBossPurgatoryLevelGeneratorModel() {
		return bossPurgatoryLevelGeneratorModel;
	}
}
