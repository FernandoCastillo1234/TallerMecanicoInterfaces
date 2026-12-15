package org.example.examen1interfaces.common;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.examen1interfaces.TallerApp;
import org.example.examen1interfaces.controllers.AltaController;
import org.example.examen1interfaces.controllers.FichaController;
import org.example.examen1interfaces.controllers.MainController;
import org.example.examen1interfaces.data.TallerDatos;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;

    private static final TallerDatos datos = new TallerDatos();

    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(TallerApp.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main-view.fxml":
                    return new MainController(datos);
                case "alta-view.fxml":
                    return new AltaController(datos);
                case "ficha-view.fxml":
                    return new FichaController(datos);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Taller AutoPlus - " + title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
