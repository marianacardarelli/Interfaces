package org.example.interfaces;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.interfaces.common.SceneNavigator;
import org.example.interfaces.data.MascotaListDAO;

/**
 * Clase principal de la aplicación Clínica Huellas.
 * <p>
 * Crea los datos en memoria, configura el navegador de escenas y muestra
 * la ventana principal.
 * </p>
 */
public class AppG1 extends Application {

    @Override
    public void start(Stage stage) {
        SceneNavigator.setStage(stage);
        SceneNavigator.setDAO(new MascotaListDAO());
        SceneNavigator.navigateToInjection("principal-view.fxml", "Clínica Huellas");
        stage.show();
    }
}