package agh.po.symulatorgui;

import agh.po.lab5.Komponent;
import agh.po.lab5.Samochod;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class SamochodController {
    private static final int ZMIANA_OBROTOW = 500;

    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    private ComboBox<Samochod> carComboBox;
    @FXML
    private Button addCarButton;
    @FXML
    private Button removeCarButton;
    @FXML
    private TextField modelTextField;
    @FXML
    private TextField registrationTextField;
    @FXML
    private TextField weightTextField;
    @FXML
    private TextField speedTextField;
    @FXML
    private TextField carStatusTextField;
    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;
    @FXML
    private TextField gearboxNameTextField;
    @FXML
    private TextField gearboxPriceTextField;
    @FXML
    private TextField gearboxWeightTextField;
    @FXML
    private TextField gearTextField;
    @FXML
    private Button gearDownButton;
    @FXML
    private Button gearUpButton;
    @FXML
    private TextField engineNameTextField;
    @FXML
    private TextField enginePriceTextField;
    @FXML
    private TextField engineWeightTextField;
    @FXML
    private TextField rpmTextField;
    @FXML
    private Button increaseThrottleButton;
    @FXML
    private Button decreaseThrottleButton;
    @FXML
    private TextField clutchNameTextField;
    @FXML
    private TextField clutchPriceTextField;
    @FXML
    private TextField clutchWeightTextField;
    @FXML
    private TextField clutchStatusTextField;
    @FXML
    private Button pressClutchButton;
    @FXML
    private Button releaseClutchButton;
    @FXML
    private StackPane mapPane;
    @FXML
    private ImageView carImageView;

    @FXML
    private void initialize() {
        samochody.add(new Samochod("Fiat 126p", "KR 2026", 5));
        samochody.add(new Samochod("Syrena 105", "KR 67890", 5));
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();
        carComboBox.setOnAction(event -> {
            Samochod wybranySamochod = carComboBox.getSelectionModel().getSelectedItem();
            if (wybranySamochod != null) {
                samochod = wybranySamochod;
                refresh();
            }
        });
        refresh();
    }

    private void refresh() {
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNumerRejestracyjny());
        int obroty = samochod.getSilnik().getObroty();

        carStatusTextField.setText(obroty > 0 ? "Włączony" : "Wyłączony");
        gearboxNameTextField.setText(nazwaKomponentu(samochod.getSkrzynia()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getBieg()));
        engineNameTextField.setText(nazwaKomponentu(samochod.getSilnik()));
        rpmTextField.setText(obroty + " obr./min");
        clutchNameTextField.setText(nazwaKomponentu(samochod.getSkrzynia().getSprzeglo()));
        clutchStatusTextField.setText(
                samochod.getSkrzynia().getSprzeglo().isWcisniete() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    private String nazwaKomponentu(Komponent komponent) {
        return (komponent.getProducent() + " " + komponent.getModel()).trim();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Włączono samochód.");
        refresh();
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Wyłączono samochód.");
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        System.out.println("Kliknięto: bieg w górę.");
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        System.out.println("Kliknięto: bieg w dół.");
        refresh();
    }

    @FXML
    private void onIncreaseThrottleButton() {
        samochod.getSilnik().zwiekszObroty(ZMIANA_OBROTOW);
        System.out.println("Dodano gazu.");
        refresh();
    }

    @FXML
    private void onDecreaseThrottleButton() {
        samochod.getSilnik().zmniejszObroty(ZMIANA_OBROTOW);
        System.out.println("Ujęto gazu.");
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        System.out.println("Wciśnięto sprzęgło.");
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        System.out.println("Zwolniono sprzęgło.");
        refresh();
    }
}
