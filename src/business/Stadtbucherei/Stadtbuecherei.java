package business.Stadtbucherei;

public class Stadtbuecherei {

	private String strasse;
	private int geoeffnetVon;
	private int geoeffnetBis;

	public Stadtbuecherei(String strasse, String geoeffnetVon, String geoeffnetBis) {
		super();
		this.strasse = strasse;
		this.geoeffnetVon = Integer.parseInt(geoeffnetVon);
		this.geoeffnetBis = Integer.parseInt(geoeffnetBis);
	}

	public String getStrasse() {
		return strasse;
	}

	public void setStrasse(String strasse) {
		this.strasse = strasse;
	}

	public int getGeoeffnetVon() {
		return geoeffnetVon;
	}

	public void setGeoeffnetVon(int geoeffnetVon) {
		this.geoeffnetVon = geoeffnetVon;
	}

	public int getGeoeffnetBis() {
		return geoeffnetBis;
	}

	public void setGeoeffnetBis(int geoeffnetBis) {
		this.geoeffnetBis = geoeffnetBis;
	}

	public String gibStadtbuechereiZurueck(char trenner) {
		return this.getStrasse() + trenner + this.getGeoeffnetVon() + trenner + this.getGeoeffnetBis();
	}

}
