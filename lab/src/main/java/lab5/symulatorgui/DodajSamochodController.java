package lab5.symulatorgui;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lab5.symulator.*;

public class DodajSamochodController
{
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    private SamochodController mainController;

    public void setMainController(SamochodController mainController)
    {
        this.mainController = mainController;
    }

    @FXML
    public void initialize()
    {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onConfirmButton()
    {
        String model = modelTextField.getText().trim();
        String nrRejestracyjny = registrationTextField.getText().trim();

        if (model.isEmpty())
        {
            pokazBlad("Podaj model");
            return;
        }
        if (nrRejestracyjny.isEmpty())
        {
            pokazBlad("Podaj numer rejestracyjny");
            return;
        }
        if (mainController.istniejeNumer(nrRejestracyjny))
        {
            pokazBlad("Samochód o takim numerze jest już na liście");
            return;
        }

        double waga;
        try
        {
            waga = Double.parseDouble(weightTextField.getText().trim());
        }
        catch (NumberFormatException e)
        {
            pokazBlad("Waga musi być liczbą");
            return;
        }
        if (waga <= 0)
        {
            pokazBlad("Waga musi być większa od zera");
            return;
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        Samochod nowy = new Samochod(model, nrRejestracyjny, waga, silnik,
                new SkrzyniaBiegow("ZF", "S5", new Sprzeglo("Sachs", "R5")),
                new Pozycja());

        mainController.dodajSamochod(nowy);
        zamknij();
    }

    @FXML
    private void onCancelButton()
    {
        zamknij();
    }

    private void zamknij()
    {
        Stage stage = (Stage) confirmButton.getScene().getWindow();
        stage.close();
    }

    private void pokazBlad(String wiadomosc)
    {
        new Alert(Alert.AlertType.ERROR, wiadomosc).showAndWait();
    }
}