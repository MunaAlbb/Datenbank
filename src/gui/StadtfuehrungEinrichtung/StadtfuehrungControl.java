package gui.StadtfuehrungEinrichtung;

import java.io.IOException;

import business.Stadt.Stadtfuehrung;
import business.Stadt.StadtfuehrungModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class StadtfuehrungControl implements Observer {

	private StadtfuehrungModel stadtfuehrungModel;
	private StadtfuehrungView stadtfuehrungView;

	public StadtfuehrungControl(Stage PrimaryStage) {
		this.stadtfuehrungModel = stadtfuehrungModel.getInstanc();
		this.stadtfuehrungView = new StadtfuehrungView(stadtfuehrungModel, this, PrimaryStage);
		stadtfuehrungModel.addObserver(this);
	}

	public void nehmeStadtfuehrungAuf() {
		try {
			this.stadtfuehrungModel.addStadtfuehrung(new Stadtfuehrung(stadtfuehrungView.getTxtTitel().getText(),
					Integer.parseInt(stadtfuehrungView.getTxtIdentnummer().getText()),
					stadtfuehrungView.getTxtKurzbeschreibung().getText(),
					Float.parseFloat(stadtfuehrungView.getTxtStartuhrzeit().getText()),
					stadtfuehrungView.getTxtDaten().getText().split(";")));
			stadtfuehrungView.zeigeInformationsfensterAn("Die Stadtfuehrung wurde aufgenommen!");
		} catch (Exception exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	public void leseAusDatei(String typ) {

		try {
			stadtfuehrungModel.leseAusDatei(typ);
			stadtfuehrungView.zeigeStadtfuehrungenAn();
			stadtfuehrungView.zeigeInformationsfensterAn("Das Stadtfuehrung wurde gelesen!");
//	               if("csv".equals(typ)){
//	         			BufferedReader ein = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
//	         			String[] zeile = ein.readLine().split(";");
//	         			this.stadtfuehrungModel.setStadtfuehrung( new Stadtfuehrung(
//	         				zeile[0], 
//	         				Integer.parseInt(zeile[1]), 
//	         				zeile[2], 
//	         				Float.parseFloat(zeile[3]), 
//	         				zeile[4].split("_")));
//	         				ein.close();
//	         				stadtfuehrungView.zeigeInformationsfensterAn(
//	         	  	   			"Das Stadtfuehrung wurde gelesen!");
//	         		}
//	          		else{
//	          			stadtfuehrungView.zeigeInformationsfensterAn(
//	   	   				"Noch nicht implementiert!");
//	          		}
		} catch (IOException exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	public void schreibeStadtfuehrungenInCsvDatei() {
		try {

			stadtfuehrungModel.schreibeStadtfuehrungenInCsvDatei();
			stadtfuehrungView.zeigeInformationsfensterAn("Die Stadtfuehrungen wurden gespeichert!");
		} catch (IOException exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		stadtfuehrungView.zeigeStadtfuehrungenAn();

	}
}
