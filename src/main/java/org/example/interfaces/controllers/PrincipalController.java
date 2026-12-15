package org.example.interfaces.controllers;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PrincipalController {

    @FXML
    private Label lblVisitas;
    @FXML
    private Button btnNueva;
    @FXML
    private TableView tablaMascotas;
    @FXML
    private Button btnEliminar;
    @FXML
    private TableColumn colNombre;
    @FXML
    private TableColumn colEspecie;
    @FXML
    private Button btnVerFicha;
    @FXML
    private TextField txtBuscar;
    @FXML
    private Label lblEspecies;
    @FXML
    private TableColumn colDueno;
    @FXML
    private Label lblFacturado;
    

    @FXML
    public void verFicha(ActionEvent actionEvent) {
    }

    @FXML
    public void nuevaMascota(ActionEvent actionEvent) {
    }

    @FXML
    public void eliminarMascota(ActionEvent actionEvent) {
    }
}