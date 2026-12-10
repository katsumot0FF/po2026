package agh.po.carGUI;

import agh.po.lab5.*;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import static java.time.zone.ZoneRulesProvider.refresh;

public class Carjoystick {
    public TextField modelTextField;
    public TextField registrationTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public Button startButton;
    public Button stopButton;
    public TextField transmissionNameTextField;
    public TextField transmissionPriceTextField;
    public TextField transmissionWeightTextField;
    public TextField gearTextField;
    public Button increaseGearButton;
    public Button decreaseGearButton;
    public TextField engineNameTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField rpmTextField;
    public Button increaseRPMButton;
    public Button decreaseRPMButton;
    public TextField clutchNameTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    public TextField clutchStateTextField;
    public Button pressClutchButton;
    public Button releaseClutchButton;
    public ComboBox<Car> carComboBox;
    public Button addCarButton;
    public Button removeCarButton;
    public Pane map;
    public ImageView carImageView;
    public Car car;

    private void refresh() {

        modelTextField.setText(car.getModel());

        registrationTextField.setText(
                car.getRegistration());

        weightTextField.setText(
                String.valueOf(car.getWeight()));

        speedTextField.setText(
                String.valueOf(car.getSpeed()));

        rpmTextField.setText(
                String.valueOf(car.getEngine().getRPM()));

        gearTextField.setText(
                String.valueOf(
                        car.getTransmission().getCurrentGear()));

        clutchStateTextField.setText(
                car.getClutch().isPressed()
                        ? "Wciśnięte"
                        : "Zwolnione");

        carImageView.setTranslateX(
                car.getPosition().getX());

        carImageView.setTranslateY(
                car.getPosition().getY());
    }



    @FXML
    private void onStartButton() {
        if (car == null) return;

        car.turnOn();
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (car == null) return;

        car.turnOff();
        refresh();
    }
    @FXML
    private void onIncreaseRPMButton() {
        if (car == null) return;

        car.getEngine().increaseRPM(500);
        refresh();
    }

    @FXML
    private void onDecreaseRPMButton() {
        if (car == null) return;

        car.getEngine().decreaseRPM(500);
        refresh();
    }
    @FXML
    private void onPressClutchButton() {
        if (car == null) return;

        car.getClutch().press();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (car == null) return;

        car.getClutch().release();
        refresh();
    }
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    @FXML
    private void onIncreaseGearButton() {
        if (car == null) return;

        try {
            car.getTransmission().increaseGear();
        } catch (Exception e) {
            showError(e.getMessage());
        }

        refresh();
    }

    @FXML
    private void onDecreaseGearButton() {
        if (car == null) return;

        try {
            car.getTransmission().decreaseGear();
        } catch (Exception e) {
            showError(e.getMessage());
        }

        refresh();
    }
    private void refreshComponent(
            Component component,
            TextField name,
            TextField price,
            TextField weight) {

        name.setText(component.getManufacturer()
                + " " + component.getModel());

        price.setText(
                String.valueOf(component.getPrice()));

        weight.setText(
                String.valueOf(component.getWeight()));
    }
    private final ObservableList<Car> cars =
            FXCollections.observableArrayList();


    @FXML
    private void initialize() {

        cars.add(new Car(
                new Engine("Fiat", 110, 3500, "1.4", 6000),
                new Transmission("Fiat", 40, 2000, "5-speed",
                        5, new Clutch("LUK", 8, 600, "Standard")),
                new Positionxy(),
                "Fiat Punto", "KR 12345", 170
        ));

        cars.add(new Car(
                new Engine("Audi", 150, 6000, "2.0", 6500),
                new Transmission("ZF", 55, 3500, "6-speed",
                        6, new Clutch("Sachs", 10, 800, "Standard")),
                new Positionxy(80, 60),
                "Audi A4", "KR 67890", 220
        ));

        carComboBox.setItems(cars);

        carComboBox.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldCar, newCar) -> {
                    car = newCar;
                    refresh();
                });

        carComboBox.getSelectionModel().selectFirst();

        car = carComboBox.getSelectionModel()
                .getSelectedItem();

        refresh();
    }




}
