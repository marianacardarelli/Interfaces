package org.example.interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.interfaces.data.MascotaDAO;
import org.example.interfaces.models.Mascota;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controlador de la ventana principal.
 * <p>
 * Muestra el listado de mascotas (H1) y permite buscarlas por nombre (H2).
 * </p>
 */
public class PrincipalController implements Initializable {

    /** Campo de texto para buscar mascotas por nombre. */
    @FXML
    private TextField txtBuscar;

    /** Tabla con el listado de mascotas. */
    @FXML
    private TableView<Mascota> tablaMascotas;

    /** Columna con el nombre de la mascota. */
    @FXML
    private TableColumn<Mascota, String> colNombre;

    /** Columna con la especie de la mascota. */
    @FXML
    private TableColumn<Mascota, String> colEspecie;

    /** Columna con el nombre del dueño. */
    @FXML
    private TableColumn<Mascota, String> colDueno;

    /** Botón para dar de alta una mascota nueva. */
    @FXML
    private Button btnNueva;

    /** Botón para abrir la ficha de la mascota seleccionada. */
    @FXML
    private Button btnVerFicha;

    /** Botón para eliminar la mascota seleccionada. */
    @FXML
    private Button btnEliminar;

    /** Resumen de cuántas mascotas hay de cada especie. */
    @FXML
    private Label lblEspecies;

    /** Número total de visitas. */
    @FXML
    private Label lblVisitas;

    /** Total facturado por la clínica. */
    @FXML
    private Label lblFacturado;

    /** DAO de mascotas, inyectado por el constructor desde SceneNavigator. */
    private final MascotaDAO mascotaDAO;

    /**
     * Crea el controlador inyectando el DAO.
     *
     * @param mascotaDAO DAO con las mascotas (y sus visitas) en memoria
     */
    public PrincipalController(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    /**
     * Se invoca automáticamente después de cargar el FXML.
     * <p>
     * Configura las columnas de la tabla, carga las mascotas y prepara la búsqueda.
     * </p>
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        /* H1: qué muestra cada columna */
        colNombre.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombre()));
        colEspecie.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getEspecie()));
        colDueno.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombreDueno()));

        /* H1: cargar las mascotas */
        cargarTabla();

        /* H2: cada vez que cambia el texto de búsqueda, se vuelve a filtrar */
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> cargarTabla());
    }

    /**
     * H1 y H2: rellena la tabla con las mascotas cuyo nombre contiene
     * el texto escrito en el buscador (sin distinguir mayúsculas).
     */
    private void cargarTabla() {
        String texto = txtBuscar.getText().trim().toLowerCase();

        tablaMascotas.getItems().clear();
        for (Mascota mascota : mascotaDAO.findAll()) {
            if (mascota.getNombre().toLowerCase().contains(texto)) {
                tablaMascotas.getItems().add(mascota);
            }
        }
    }

    /**
     * Botón "Nueva Mascota". Se implementa en la H5.
     *
     * @param actionEvent evento generado al pulsar el botón
     */
    @FXML
    public void nuevaMascota(ActionEvent actionEvent) {
    }

    /**
     * Botón "Ver Ficha". Se implementa en la H6.
     *
     * @param actionEvent evento generado al pulsar el botón
     */
    @FXML
    public void verFicha(ActionEvent actionEvent) {
    }

    /**
     * Botón "Eliminar". Se implementa en la H3.
     *
     * @param actionEvent evento generado al pulsar el botón
     */
    @FXML
    public void eliminarMascota(ActionEvent actionEvent) {
    }
}