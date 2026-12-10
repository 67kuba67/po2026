package lab5.symulatorgui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import lab5.symulator.*;

public class SamochodController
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

    private Samochod samochod = new Samochod("Opel Omega", "KR 11111", 1500,
            new Silnik("Opel", "2.2"),
            new SkrzyniaBiegow("R", "28", new Sprzeglo("Sachs", "R5")),
            new Pozycja());

    @FXML
    public void initialize()
    {
        refresh();
    }

    private void refresh()
    {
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
    }

    @FXML
    private void onStartButton() {
        System.out.println("Wlacz");
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onStopButton() {
        System.out.println("Wylacz");
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        System.out.println("Zwieksz bieg");
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            System.out.println("Blad: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        System.out.println("Zmniejsz bieg");
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            System.out.println("Blad: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onThrottleUpButton() {
        System.out.println("Dodaj gazu");
        samochod.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onThrottleDownButton() {
        System.out.println("Ujmij gazu");
        samochod.getSilnik().zmniejszObroty();
        refresh();
    }

    @FXML
    private void onClutchPressButton() {
        System.out.println("Wcisnij sprzeglo");
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onClutchReleaseButton() {
        System.out.println("Zwolnij sprzeglo");
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }
}