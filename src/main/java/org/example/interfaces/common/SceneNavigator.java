package org.example.interfaces.common;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.interfaces.AppG1;
import org.example.interfaces.controllers.PrincipalController;
import org.example.interfaces.data.DAO;
import org.example.interfaces.models.Mascota;
import org.example.interfaces.models.Visita;

import java.io.IOException;

/**
 * Clase utilitaria para navegar entre las vistas FXML de la aplicación.
 * <p>
 * Mantiene una única referencia al {@link Stage} compartido y cambia la escena
 * mostrada en él. También guarda los DAO para inyectarlos en los controladores.
 * Todos sus miembros son estáticos.
 * </p>
 */
public class SceneNavigator {

    /** Escenario principal de la aplicación sobre el que se muestran las escenas. */
    private static Stage stage;

    /** DAO de mascotas compartido por los controladores. */
    private static DAO<Mascota> mascotaDAO;

    /** DAO de visitas compartido por los controladores. */
    private static DAO<Visita> visitaDAO;

    /**
     * Registra el escenario que se utilizará en las siguientes navegaciones.
     *
     * @param stage el {@link Stage} principal de la aplicación
     */
    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    /**
     * Registra los DAO que se inyectarán en los controladores.
     *
     * @param mascotaDAO DAO de mascotas
     * @param visitaDAO  DAO de visitas
     */
    public static void setDAO(DAO<Mascota> mascotaDAO, DAO<Visita> visitaDAO) {
        SceneNavigator.mascotaDAO = mascotaDAO;
        SceneNavigator.visitaDAO = visitaDAO;
    }

    /**
     * Carga la vista FXML indicada y la muestra en el escenario registrado.
     * El controlador lo crea JavaFX con su constructor sin parámetros.
     *
     * @param fxml  nombre del fichero FXML a cargar (relativo a {@code views/})
     * @param title título de la ventana
     */
    public static void navigateTo(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(AppG1.class.getResource("views/" + fxml));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Carga la vista FXML indicada creando su controlador mediante una factoría,
     * para poder inyectarle los DAO por el constructor.
     *
     * @param fxml  nombre del fichero FXML a cargar (relativo a {@code views/})
     * @param title título de la ventana
     * @throws IllegalArgumentException si el FXML no corresponde a ninguna vista conocida
     */
    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(AppG1.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "principal-view.fxml": return new PrincipalController(mascotaDAO, visitaDAO);
                // Cuando existan, se añaden aquí:
                // case "alta-view.fxml":  return new AltaController(mascotaDAO);
                // case "ficha-view.fxml": return new FichaController(mascotaDAO, visitaDAO);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
