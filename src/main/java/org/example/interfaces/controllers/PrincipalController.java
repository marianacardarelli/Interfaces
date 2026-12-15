package org.example.interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.interfaces.common.AppContext;
import org.example.interfaces.common.SceneNavigator;
import org.example.interfaces.data.MascotaDAO;
import org.example.interfaces.models.Mascota;
import org.example.interfaces.models.Visita;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

/**
 * Controlador de la ventana principal.
 * <p>
 * Muestra el listado de mascotas (H1), permite buscarlas por nombre (H2),
 * darlas de baja (H3), muestra el resumen de la clínica (H4) y da acceso
 * al alta (H5) y a la ficha (H6).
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
     * Configura las columnas de la tabla, carga las mascotas, prepara la
     * búsqueda, desactiva los botones Eliminar y Ver ficha mientras no haya
     * selección y calcula el resumen.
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

        /* H3 y H6: sin fila seleccionada no se puede eliminar ni ver la ficha (diseño defensivo) */
        btnEliminar.setDisable(true);
        btnVerFicha.setDisable(true);
        tablaMascotas.getSelectionModel().selectedItemProperty().addListener((observable, oldSelection, newSelection) -> {
            btnEliminar.setDisable(newSelection == null);
            btnVerFicha.setDisable(newSelection == null);
        });

        /* H4: resumen */
        actualizarResumen();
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
     * H4 y H8: calcula cuántas mascotas hay de cada especie, el número
     * total de visitas y el total facturado por la clínica, y los muestra
     * en el resumen.
     */
    private void actualizarResumen() {
        /* Cuántas mascotas hay de cada especie: especie -> cantidad */
        Map<String, Integer> porEspecie = new HashMap<>();
        for (Mascota mascota : mascotaDAO.findAll()) {
            String especie = mascota.getEspecie();
            if (porEspecie.containsKey(especie)) {
                porEspecie.put(especie, porEspecie.get(especie) + 1);
            } else {
                porEspecie.put(especie, 1);
            }
        }

        String textoEspecies = "";
        for (String especie : porEspecie.keySet()) {
            textoEspecies = textoEspecies + especie + ": " + porEspecie.get(especie) + "   ";
        }
        lblEspecies.setText(textoEspecies);

        /* H8: número de visitas y total facturado de todas las mascotas */
        int totalVisitas = 0;
        double totalFacturado = 0;
        for (Mascota mascota : mascotaDAO.findAll()) {
            for (Visita visita : mascota.getVisitas()) {
                totalVisitas = totalVisitas + 1;
                totalFacturado = totalFacturado + visita.getImporte();
            }
        }
        lblVisitas.setText("Visitas: " + totalVisitas);
        lblFacturado.setText("Total facturado: " + String.format("%.2f €", totalFacturado));
    }

    /**
     * H5: botón "Nueva Mascota". Abre la pantalla de alta.
     *
     * @param event evento generado al pulsar el botón
     */
    @FXML
    void nuevaMascota(ActionEvent event) {
        SceneNavigator.navigateToInjection("alta-view.fxml", "Clínica Huellas - Alta de mascota");
    }

    /**
     * H6: botón "Ver Ficha". Guarda la mascota seleccionada en el
     * AppContext y abre la pantalla de la ficha.
     *
     * @param event evento generado al pulsar el botón
     */
    @FXML
    void verFicha(ActionEvent event) {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        AppContext.getInstance().put("mascota", seleccionada);
        SceneNavigator.navigateToInjection("ficha-view.fxml", "Clínica Huellas - Ficha de mascota");
    }

    /**
     * H3: botón "Eliminar". Pide confirmación y, si se acepta, borra la
     * mascota seleccionada (sus visitas se borran con ella), recarga la
     * tabla y actualiza el resumen.
     *
     * @param actionEvent evento generado al pulsar el botón
     */
    @FXML
    public void eliminarMascota(ActionEvent actionEvent) {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Eliminar mascota");
        alert.setHeaderText("¿Eliminar a " + seleccionada.getNombre() + "?");
        alert.setContentText("También se borrarán sus visitas. Esta acción no se puede deshacer.");
        Optional<ButtonType> respuesta = alert.showAndWait();

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            mascotaDAO.deleteById(seleccionada.getId());
            cargarTabla();
            actualizarResumen();
        }
    }
}