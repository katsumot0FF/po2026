
package agh.po.carGUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CarApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                CarApp.class.getResource("gui.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Symulator samochodu");
        stage.setScene(scene);
        stage.show();
    }
}
