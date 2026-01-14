package gui.Stadt;

import java.io.IOException;

import business.Stadt.StadtfuehrungModel;
import business.Stadtbucherei.StadtbuechereiModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class StadttourismusControl implements Observer {

	private StadttourismusView stadttourismusView;
	private StadtfuehrungModel stadtfuehrungModel;
	// add
	private StadtbuechereiModel stadtbuechereiModel;

	public StadttourismusControl(Stage primaryStage) {
		this.stadtfuehrungModel = stadtfuehrungModel.getInstanc();
		// add
		this.stadtbuechereiModel = stadtbuechereiModel.getInstanc();
		this.stadttourismusView = new StadttourismusView(this, primaryStage, stadtfuehrungModel, stadtbuechereiModel);
		stadtfuehrungModel.addObserver(this);
	}

	public void leseStadtfuehrungAusCsvDatei() {

		try {
			this.stadtbuechereiModel.leseStadtbuechereiAusCsvDatei();

		} catch (IOException exc) {

			this.stadttourismusView.zeigeInformationsfensterAn("IOException beim Lesen von Stadtfuehrung!");
		} catch (Exception exc) {

			this.stadttourismusView.zeigeInformationsfensterAn("Unbekannter Fehler beim Lesen von " + " Stadtfuehrung");
		}
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		stadttourismusView.zeigeStadtfuehrungenAn();
	}
}
