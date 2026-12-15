package org.example.interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/**
 * Controlador de la ficha de una mascota.
 * Muestra todos sus datos, su historial de visitas y el total facturado (H6),
 * y permite registrar visitas nuevas (H7).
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
    private DatePicker dateVisita;

    @FXML
    private TextField txtMotivo;

    @FXML
    private TextField txtImporte;

    @FXML
    private Button btnRegistrar;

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
     * H6 y H8: muestra el número de visitas de la mascota y la suma
     * de sus importes (coste total).
     */
    private void actualizarTotal() {
        double total = 0;
        for (Visita visita : mascota.getVisitas()) {
            total += visita.getImporte();
        }
        lblTotalFacturado.setText("Visitas: " + mascota.getVisitas().size()
                + "   Total facturado: " + String.format("%.2f €", total));
    }

    /**
     * H7: valida los datos de la visita y, si son correctos, la registra
     * en la mascota y actualiza al momento el historial, el total y la
     * fecha de última visita.
     *
     * @param event evento del botón Registrar
     */
    @FXML
    void registrarVisita(ActionEvent event) {
        LocalDate fecha = dateVisita.getValue();
        String motivo = txtMotivo.getText().trim();
        String textoImporte = txtImporte.getText().trim().replace(",", ".");

        // Los tres campos son necesarios para registrar una visita
        if (fecha == null || motivo.isEmpty() || textoImporte.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Datos incompletos");
            alerta.setHeaderText(null);
            alerta.setContentText("Fecha, motivo e importe son obligatorios.");
            alerta.showAndWait();
            return;
        }

        // El importe tiene que ser un número mayor o igual que 0
        double importe;
        try {
            importe = Double.parseDouble(textoImporte);
        } catch (NumberFormatException e) {
            importe = -1;
        }
        if (importe < 0) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Importe no válido");
            alerta.setHeaderText(null);
            alerta.setContentText("El importe tiene que ser un número (por ejemplo 25 o 25,50).");
            alerta.showAndWait();
            return;
        }

        Visita visita = new Visita(null, fecha, motivo, importe);
        mascotaDAO.registrarVisita(mascota.getId(), visita);

        // Refrescar la pantalla al momento
        cargarVisitas();
        actualizarTotal();
        mostrarDatos();

        // Limpiar el formulario para la siguiente visita
        dateVisita.setValue(null);
        txtMotivo.clear();
        txtImporte.clear();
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