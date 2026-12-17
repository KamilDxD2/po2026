package agh.po.symulatorgui;

import agh.po.lab5.RodzajSilnika;
import agh.po.lab5.Samochod;
import agh.po.lab5.Silnik;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {
    private SamochodController mainController;

    @FXML
    private TextField modelTextField;
    @FXML
    private TextField registrationTextField;
    @FXML
    private ComboBox<RodzajSilnika> engineComboBox;
    @FXML
    private ComboBox<Integer> gearsComboBox;
    @FXML
    private Button confirmButton;
    @FXML
    private Button cancelButton;

    @FXML
    private void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();
        gearsComboBox.getItems().addAll(4, 5, 6);
        gearsComboBox.getSelectionModel().select(Integer.valueOf(5));
    }

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        String rejestracja = registrationTextField.getText().trim();

        if (model.isEmpty()) {
            pokazBlad("Podaj model.");
            return;
        }
        if (rejestracja.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny.");
            return;
        }
        if (mainController.czyRejestracjaZajeta(rejestracja)) {
            pokazBlad("Samochód o numerze " + rejestracja + " jest już na liście.");
            return;
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        Samochod nowy = new Samochod(model, rejestracja, gearsComboBox.getValue(), silnik);
        mainController.dodajSamochod(nowy);
        zamknij();
    }

    @FXML
    private void onCancelButton() {
        zamknij();
    }

    private void zamknij() {
        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
