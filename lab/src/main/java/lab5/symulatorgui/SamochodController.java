package lab5.symulatorgui;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import lab5.symulator.*;

import java.io.IOException;

public class SamochodController implements SamochodListener
{
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField gearboxProducerTextField;
    @FXML private TextField gearboxModelTextField;
    @FXML private TextField gearTextField;
    @FXML private TextField engineProducerTextField;
    @FXML private TextField engineModelTextField;
    @FXML private TextField rpmTextField;
    @FXML private TextField clutchProducerTextField;
    @FXML private TextField clutchModelTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;
    @FXML private Button throttleUpButton;
    @FXML private Button throttleDownButton;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize()
    {
        samochody.add(new Samochod("Opel Omega", "KR 11111", 1500,
                new Silnik("Opel", "2.2"),
                new SkrzyniaBiegow("R", "28", new Sprzeglo("Sachs", "R5")),
                new Pozycja()));

        samochody.add(new Samochod("Fiat Panda", "KR 22222", 900,
                new Silnik("Fiat", "1.2"),
                new SkrzyniaBiegow("ZF", "S5", new Sprzeglo("Valeo", "V8")),
                new Pozycja(200, 150)));

        carComboBox.setItems(samochody);

        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));

        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        mapPane.setOnMouseClicked(event -> {
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });
    }

    @Override
    public void update()
    {
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy)
    {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    private void refresh()
    {
        modelTextField.setText(samochod.getModel());
        speedTextField.setText(String.valueOf(samochod.getPredkosc()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        registrationTextField.setText(samochod.getNrRejestracyjny());
        weightTextField.setText(String.valueOf(samochod.getWaga()));

        gearboxProducerTextField.setText(samochod.getSkrzynia().getProducent());
        gearboxModelTextField.setText(samochod.getSkrzynia().getModel());

        engineProducerTextField.setText(samochod.getSilnik().getProducent());
        engineModelTextField.setText(samochod.getSilnik().getModel());

        clutchProducerTextField.setText(samochod.getSkrzynia().getSprzeglo().getProducent());
        clutchModelTextField.setText(samochod.getSkrzynia().getSprzeglo().getModel());
        clutchStateTextField.setText(samochod.getSkrzynia().getSprzeglo().getStanSprzegla() ? "wciśnięte" : "zwolnione");

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    private void pokazBlad(String wiadomosc)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onAddCarButton() throws IOException
    {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochod nowy)
    {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

    public boolean istniejeNumer(String nrRejestracyjny)
    {
        for (Samochod s : samochody)
        {
            if (s.getNrRejestracyjny().equalsIgnoreCase(nrRejestracyjny))
            {
                return true;
            }
        }
        return false;
    }

    @FXML
    private void onStartButton() {
        samochod.wlacz();
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onThrottleUpButton() {
        samochod.dodajGazu();
    }

    @FXML
    private void onThrottleDownButton() {
        samochod.ujmijGazu();
    }

    @FXML
    private void onClutchPressButton() {
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onClutchReleaseButton() {
        samochod.zwolnijSprzeglo();
    }
}