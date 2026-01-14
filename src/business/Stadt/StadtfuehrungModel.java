package business.Stadt;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;

import fileCreatorsALzao.ConcreteCSVCreator;
import fileCreatorsALzao.ConcreteTXTCreator;
import fileCreatorsALzao.ReaderCreatorAlzao;
import fileCreatorsALzao.ReaderProductAlzao;
import ownUtil.Observable;
import ownUtil.Observer;

public class StadtfuehrungModel implements Observable {

	ArrayList<Observer> list = new ArrayList();

	ArrayList<Stadtfuehrung> stadtfuehrung = new ArrayList<Stadtfuehrung>();

	private static StadtfuehrungModel theInstanc;

	private StadtfuehrungModel() {

	}

	public static StadtfuehrungModel getInstanc() {

		if (theInstanc == null) {
			theInstanc = new StadtfuehrungModel();
		}
		return theInstanc;
	}

//	public Stadtfuehrung getStadtfuehrung() {
//		return stadtfuehrung;
//	}
//
//	private Stadtfuehrung stadtfuehrung;
//
//	public void setStadtfuehrung(Stadtfuehrung stadtfuehrung) {
//		this.stadtfuehrung = stadtfuehrung;
//		notifyObserver();
//	}

	public void leseAusDatei(String typ) throws Exception {

		ReaderCreatorAlzao creattor = new ConcreteCSVCreator();

		if (typ.equals("csv")) {
			creattor = new ConcreteCSVCreator();

		} else {
			creattor = new ConcreteTXTCreator();

		}

		ReaderProductAlzao reader = creattor.factoryMethod();

		// if("csv".equals(typ)){
		// BufferedReader ein = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
		String[] zeile = reader.leseAusDatei();
		this.stadtfuehrung.add(new Stadtfuehrung(zeile[0], Integer.parseInt(zeile[1]), zeile[2],
				Float.parseFloat(zeile[3]), zeile[4].split("_")));
		reader.schliesseDatei();
		notifyObserver();

	}

	public ArrayList<Stadtfuehrung> getStadtfuehrung() {
		return stadtfuehrung;
	}

	public void addStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		this.stadtfuehrung.add(stadtfuehrung);
		notifyObserver();
	}

	public void schreibeStadtfuehrungenInCsvDatei() throws Exception {

		BufferedWriter aus = new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
		for (Stadtfuehrung stadtfuehrung : this.stadtfuehrung) {
			aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
		}
		aus.close();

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