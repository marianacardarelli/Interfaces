package org.example.interfaces.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import org.example.interfaces.common.SceneNavigator;
import org.example.interfaces.data.MascotaDAO;
import org.example.interfaces.models.Mascota;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

/**
 * Controlador de la pantalla de alta de mascota.
 * Recoge los datos del formulario, los valida y guarda la nueva mascota.
 */
public class AltaController implements Initializable {

    @FXML
    private TextField txtNombre;

    @FXML
    private ChoiceBox<String> choiceEspecie;

    @FXML
    private DatePicker dateNacimiento;

    @FXML
    private TextField txtDueno;

    @FXML
    private TextField txtTelefono;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnCancelar;

    private final MascotaDAO mascotaDAO;

    /**
     * Constructor que recibe el DAO por inyección.
     *
     * @param mascotaDAO DAO de mascotas compartido por la aplicación
     */
    public AltaController(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    /**
     * Rellena el ChoiceBox con las especies disponibles.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        choiceEspecie.getItems().addAll("Perro", "Gato", "Conejo", "Ave");
    }

    /**
     * Valida el formulario y, si es correcto, guarda la mascota
     * y vuelve a la pantalla principal.
     *
     * @param event evento del botón Guardar
     */
    @FXML
    void guardar(ActionEvent event) {
        String nombre = txtNombre.getText().trim();
        String especie = choiceEspecie.getValue();
        LocalDate fechaNacimiento = dateNacimiento.getValue();
        String dueno = txtDueno.getText().trim();
        String telefono = txtTelefono.getText().trim();

        // Campos obligatorios: nombre, especie y dueño
        if (nombre.isEmpty() || especie == null || dueno.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Datos incompletos");
            alerta.setHeaderText(null);
            alerta.setContentText("Nombre, especie y dueño son obligatorios.");
            alerta.showAndWait();
            return;
        }

        // El teléfono es opcional, pero si se escribe solo puede tener números
        if (!telefono.isEmpty() && !telefono.matches("[0-9]+")) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Teléfono no válido");
            alerta.setHeaderText(null);
            alerta.setContentText("El teléfono solo puede contener números.");
            alerta.showAndWait();
            return;
        }

        Mascota mascota = new Mascota(nombre, especie, fechaNacimiento, dueno, telefono);
        mascotaDAO.save(mascota);

        SceneNavigator.navigateToInjection("principal-view.fxml", "Clínica Huellas");
    }

    /**
     * Vuelve a la pantalla principal sin guardar nada.
     *
     * @param event evento del botón Cancelar
     */
    @FXML
    void cancelar(ActionEvent event) {
        SceneNavigator.navigateToInjection("principal-view.fxml", "Clínica Huellas");
    }
}