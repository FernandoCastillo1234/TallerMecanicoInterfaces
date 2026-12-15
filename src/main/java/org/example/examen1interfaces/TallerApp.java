package org.example.examen1interfaces;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.example.examen1interfaces.common.SceneNavigator;

public class TallerApp extends Application {

    @Override
    public void start(Stage stage) {
        stage.getIcons().add(new Image(TallerApp.class.getResourceAsStream("images/icono.png")));
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Vehículos");
        stage.show();
    }
}
