package business.Stadtbucherei;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import ownUtil.Observable;
import ownUtil.Observer;

public class StadtbuechereiModel implements Observable {

	ArrayList<Observer> list = new ArrayList();

	ArrayList<Stadtbuecherei> stadtbuecherei = new ArrayList<Stadtbuecherei>();

	private static StadtbuechereiModel theInstanc;

	private StadtbuechereiModel() {

	}

	public static StadtbuechereiModel getInstanc() {

		if (theInstanc == null) {
			theInstanc = new StadtbuechereiModel();
		}
		return theInstanc;
	}

	public ArrayList<Stadtbuecherei> getStadtbuecherei() {
		return stadtbuecherei;
	}

	public void addStadtbuecherei(Stadtbuecherei stadtbuecherei) {
		this.stadtbuecherei.add(stadtbuecherei);
		notifyObserver();
	}

	public void leseStadtbuechereiAusCsvDatei() throws IOException {

		BufferedReader ein = new BufferedReader(new FileReader("Stadtbuecherei.csv"));

		ArrayList<Stadtbuecherei> ergebnis = new ArrayList<>();

		String zeileStr = ein.readLine();

		while (zeileStr != null) {

			String[] zeile = zeileStr.split(";");

			ergebnis.add(new Stadtbuecherei(zeile[0], zeile[1], zeile[2]));

			zeileStr = ein.readLine();
		}

		ein.close();
		this.stadtbuecherei = ergebnis;
	}

	@Override
	public void addObserver(Observer obs) {
		// TODO Auto-generated method stub
		list.add(obs);

	}

	@Override
	public void removeObserver(Observer obs) {
		// TODO Auto-generated method stub
		list.remove(obs);

	}

	@Override
	public void notifyObserver() {
		// TODO Auto-generated method stub
		for (Observer obs : list) {
			obs.update();
		}

	}
}
