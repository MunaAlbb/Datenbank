package gui.Stadt;

import business.Stadt.Stadtfuehrung;
import business.Stadt.StadtfuehrungModel;
import business.Stadtbucherei.Stadtbuecherei;
import business.Stadtbucherei.StadtbuechereiModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;

public class StadttourismusView {

	private StadttourismusControl stadttourismusControl;
	private StadtfuehrungModel stadtfuehrungModel;
	// add
	private StadtbuechereiModel stadtbuechereiModel;

	private Pane pane = new Pane();
	private Label lblAnzeigeStadtfuehrungen = new Label("Anzeige Stadtfuehrungen");
	private TextArea txtAnzeigeStadtfuehrungen = new TextArea();
	private Button btnAnzeigeStadtfuehrungen = new Button("Anzeige");

	// add
	private Label lblAnzeigeStadtbuecherei = new Label("Anzeige Stadtbuecherei");
	private TextArea txtAnzeigeStadtbuecherei = new TextArea();
	private Button btnAnzeigeStadtbuecherei = new Button("CSV-Import und Anzeige");

	public StadttourismusView(StadttourismusControl stadttourismusControl, Stage primaryStage,
			StadtfuehrungModel stadtfuehrungenModel, StadtbuechereiModel stadtbuechereiModel) { // add
		Scene scene = new Scene(this.pane, 560, 340);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Anzeige von Stadtbuecherei");
		primaryStage.show();

		this.stadttourismusControl = stadttourismusControl;
		this.stadtfuehrungModel = stadtfuehrungenModel;
		// add
		this.stadtbuechereiModel = stadtbuechereiModel;
		this.initKomponenten();
		this.initListener();
		// add
		this.initKomponentenstadtbuecherei();
		this.initListenerstadtbuecherei();
	}

	private void initKomponenten() {
		// Label
		Font font = new Font("Arial", 20);
		lblAnzeigeStadtfuehrungen.setLayoutX(310);
		lblAnzeigeStadtfuehrungen.setLayoutY(40);
		lblAnzeigeStadtfuehrungen.setFont(font);
		lblAnzeigeStadtfuehrungen.setStyle("-fx-font-weight: bold;");
		pane.getChildren().add(lblAnzeigeStadtfuehrungen);
		// Textbereich
		txtAnzeigeStadtfuehrungen.setEditable(false);
		txtAnzeigeStadtfuehrungen.setLayoutX(310);
		txtAnzeigeStadtfuehrungen.setLayoutY(90);
		txtAnzeigeStadtfuehrungen.setPrefWidth(220);
		txtAnzeigeStadtfuehrungen.setPrefHeight(185);
		pane.getChildren().add(txtAnzeigeStadtfuehrungen);
		// Button
		btnAnzeigeStadtfuehrungen.setLayoutX(310);
		btnAnzeigeStadtfuehrungen.setLayoutY(290);
		pane.getChildren().add(btnAnzeigeStadtfuehrungen);
	}

	// add
	private void initKomponentenstadtbuecherei() {
		// Label
		Font font = new Font("Arial", 20);
		lblAnzeigeStadtbuecherei.setLayoutX(20);
		lblAnzeigeStadtbuecherei.setLayoutY(40);
		lblAnzeigeStadtbuecherei.setFont(font);
		lblAnzeigeStadtbuecherei.setStyle("-fx-font-weight: bold;");
		pane.getChildren().add(lblAnzeigeStadtbuecherei);
		// Textbereich
		txtAnzeigeStadtbuecherei.setEditable(false);
		txtAnzeigeStadtbuecherei.setLayoutX(20);
		txtAnzeigeStadtbuecherei.setLayoutY(90);
		txtAnzeigeStadtbuecherei.setPrefWidth(220);
		txtAnzeigeStadtbuecherei.setPrefHeight(185);
		pane.getChildren().add(txtAnzeigeStadtbuecherei);
		// Button
		btnAnzeigeStadtbuecherei.setLayoutX(20);
		btnAnzeigeStadtbuecherei.setLayoutY(290);
		pane.getChildren().add(btnAnzeigeStadtbuecherei);
	}

	private void initListener() {
		btnAnzeigeStadtfuehrungen.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent e) {
				zeigeStadtfuehrungenAn();

			}
		});
	}

	private void initListenerstadtbuecherei() {
		btnAnzeigeStadtbuecherei.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent e) {
				zeigeStadtbuechereiAn();

			}
		});
	}

	public void zeigeStadtfuehrungenAn() {
		if (this.stadtfuehrungModel.getStadtfuehrung().size() > 0) {
			StringBuffer text = new StringBuffer();
			for (Stadtfuehrung stadtfuehrung : this.stadtfuehrungModel.getStadtfuehrung()) {
				text.append(stadtfuehrung.gibStadtfuehrungZurueck(' '));
				text.append("\n\n");
			}
			txtAnzeigeStadtfuehrungen.setText(text.toString());
		} else {
			zeigeInformationsfensterAn("Bisher wurde keine Stadtf�hrung aufgenommen!");
		}
	}

	// add
	public void zeigeStadtbuechereiAn() {
		// add
		stadttourismusControl.leseStadtfuehrungAusCsvDatei();

		if (this.stadtbuechereiModel.getStadtbuecherei().size() > 0) {
			StringBuffer text = new StringBuffer();
			for (Stadtbuecherei stadtbuecherei : this.stadtbuechereiModel.getStadtbuecherei()) {
				text.append(stadtbuecherei.gibStadtbuechereiZurueck(' '));
				text.append("\n\n");
			}
			txtAnzeigeStadtbuecherei.setText(text.toString());
		} else {
			zeigeInformationsfensterAn("Bisher wurde keine Stadtbuecherei  in der csv-Datei!!");
		}
	}

	public void zeigeInformationsfensterAn(String meldung) {
		new MeldungsfensterAnzeiger(AlertType.INFORMATION, "Information", meldung).zeigeMeldungsfensterAn();
	}

	void zeigeFehlermeldungsfensterAn(String meldung) {

		new MeldungsfensterAnzeiger(AlertType.ERROR, "Fehler", meldung).zeigeMeldungsfensterAn();
	}

}
