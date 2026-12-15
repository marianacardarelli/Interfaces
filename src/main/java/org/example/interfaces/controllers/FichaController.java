package org.example.interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.interfaces.common.AppContext;
import org.example.interfaces.common.SceneNavigator;
import org.example.interfaces.data.MascotaDAO;
import org.example.interfaces.models.Mascota;
import org.example.interfaces.models.Visita;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/**
 * Controlador de la ficha de una mascota.
 * Muestra todos sus datos, su historial de visitas y el total facturado.
 */
public class FichaController implements Initializable {

    @FXML
    private Label lblNombre;

    @FXML
    private Label lblEspecie;

    @FXML
    private Label lblFechaNacimiento;

    @FXML
    private Label lblDueno;

    @FXML
    private Label lblTelefono;

    @FXML
    private Label lblUltimaVisita;

    @FXML
    private TableView<Visita> tablaVisitas;

    @FXML
    private TableColumn<Visita, String> colFecha;

    @FXML
    private TableColumn<Visita, String> colMotivo;

    @FXML
    private TableColumn<Visita, String> colImporte;

    @FXML
    private Label lblTotalFacturado;

    @FXML
    private Button btnVolver;

    private final MascotaDAO mascotaDAO;

    /** Mascota que se está mostrando, recogida del AppContext. */
    private Mascota mascota;

    /** Formato de fecha para mostrar al usuario (dd/mm/aaaa). */
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Constructor que recibe el DAO por inyección.
     *
     * @param mascotaDAO DAO de mascotas compartido por la aplicación
     */
    public FichaController(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    /**
     * Recoge la mascota seleccionada del AppContext, configura las columnas
     * de la tabla y muestra los datos, las visitas y el total.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        mascota = (Mascota) AppContext.getInstance().get("mascota");

        colFecha.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getFecha().format(formato)));
        colMotivo.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getMotivo()));
        colImporte.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.format("%.2f €", cellData.getValue().getImporte())));

        mostrarDatos();
        cargarVisitas();
        actualizarTotal();
    }

    /**
     * Rellena los Labels con los datos de la mascota.
     * Si un dato opcional no existe, se muestra un guion.
     */
    private void mostrarDatos() {
        lblNombre.setText(mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblDueno.setText(mascota.getNombreDueno());

        if (mascota.getFechaNacimiento() != null) {
            lblFechaNacimiento.setText(mascota.getFechaNacimiento().format(formato));
        } else {
            lblFechaNacimiento.setText("-");
        }

        if (mascota.getTelefonoDueno() != null && !mascota.getTelefonoDueno().isEmpty()) {
            lblTelefono.setText(mascota.getTelefonoDueno());
        } else {
            lblTelefono.setText("-");
        }

        if (mascota.getUltimaVisita() != null) {
            lblUltimaVisita.setText(mascota.getUltimaVisita().format(formato));
        } else {
            lblUltimaVisita.setText("-");
        }
    }

    /**
     * Carga en la tabla el historial de visitas de la mascota.
     */
    private void cargarVisitas() {
        tablaVisitas.setItems(FXCollections.observableArrayList(mascota.getVisitas()));
    }

    /**
     * Suma los importes de todas las visitas y muestra el total facturado.
     */
    private void actualizarTotal() {
        double total = 0;
        for (Visita visita : mascota.getVisitas()) {
            total += visita.getImporte();
        }
        lblTotalFacturado.setText("Total facturado: " + String.format("%.2f €", total));
    }

    /**
     * Vuelve a la pantalla principal.
     *
     * @param event evento del botón Volver
     */
    @FXML
    void volver(ActionEvent event) {
        SceneNavigator.navigateToInjection("principal-view.fxml", "Clínica Huellas");
    }
}