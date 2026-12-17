package agh.po.symulatorgui;

import agh.po.lab5.Komponent;
import agh.po.lab5.Pozycja;
import agh.po.lab5.Samochod;
import agh.po.lab5.SamochodListener;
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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class SamochodController implements SamochodListener {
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
    private VBox controlsPane;
    @FXML
    private Pane mapPane;
    @FXML
    private ImageView carImageView;

    @FXML
    private void initialize() {
        samochody.add(new Samochod("Fiat 126p", "KR 2026", 5));
        samochody.add(new Samochod("Syrena 105", "KR 67890", 5));
        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event -> ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        mapPane.setOnMouseClicked(event -> {
            if (samochod == null)
                return;
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null)
            samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null)
            samochod.addListener(this);
        refresh();
    }

    private void refresh() {
        controlsPane.setDisable(samochod == null);
        carImageView.setVisible(samochod != null);
        if (samochod == null) {
            for (TextField pole : List.of(modelTextField, registrationTextField, weightTextField, speedTextField,
                    carStatusTextField, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField,
                    gearTextField, engineNameTextField, enginePriceTextField, engineWeightTextField, rpmTextField,
                    clutchNameTextField, clutchPriceTextField, clutchWeightTextField, clutchStatusTextField)) {
                pole.clear();
            }
            return;
        }

        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNumerRejestracyjny());
        int obroty = samochod.getSilnik().getObroty();

        weightTextField.setText(samochod.getWaga() + " kg");
        speedTextField.setText(String.format("%.0f km/h", samochod.getPredkosc()));
        carStatusTextField.setText(obroty > 0 ? "Włączony" : "Wyłączony");
        pokazKomponent(samochod.getSkrzynia(), gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getBieg()));
        pokazKomponent(samochod.getSilnik(), engineNameTextField, enginePriceTextField, engineWeightTextField);
        rpmTextField.setText(obroty + " obr./min");
        pokazKomponent(samochod.getSkrzynia().getSprzeglo(), clutchNameTextField, clutchPriceTextField,
                clutchWeightTextField);
        clutchStatusTextField.setText(
                samochod.getSkrzynia().getSprzeglo().isWcisniete() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    private void pokazKomponent(Komponent komponent, TextField nazwa, TextField cena, TextField waga) {
        nazwa.setText((komponent.getProducent() + " " + komponent.getModel()).trim());
        cena.setText(String.format("%.2f zł", komponent.getCena()));
        waga.setText(komponent.getWaga() + " kg");
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    @FXML
    private void onRemoveCarButton() {
        if (samochod == null)
            return;
        Samochod usuwany = samochod;
        samochody.remove(usuwany);
        usuwany.interrupt();
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

    public boolean czyRejestracjaZajeta(String rejestracja) {
        for (Samochod s : samochody) {
            if (s.getNumerRejestracyjny().equalsIgnoreCase(rejestracja)) {
                return true;
            }
        }
        return false;
    }

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Włączono samochód.");
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Wyłączono samochód.");
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        System.out.println("Kliknięto: bieg w górę.");
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        System.out.println("Kliknięto: bieg w dół.");
    }

    @FXML
    private void onIncreaseThrottleButton() {
        samochod.zwiekszObroty(ZMIANA_OBROTOW);
        System.out.println("Dodano gazu.");
    }

    @FXML
    private void onDecreaseThrottleButton() {
        samochod.zmniejszObroty(ZMIANA_OBROTOW);
        System.out.println("Ujęto gazu.");
    }

    @FXML
    private void onPressClutchButton() {
        samochod.wcisnijSprzeglo();
        System.out.println("Wciśnięto sprzęgło.");
    }

    @FXML
    private void onReleaseClutchButton() {
        samochod.zwolnijSprzeglo();
        System.out.println("Zwolniono sprzęgło.");
    }
}
