package org.example.examen1interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.examen1interfaces.data.TallerDatos;
import org.example.examen1interfaces.models.Vehiculo;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ChoiceBox<String> choiceTipo;
    @FXML
    private TableView<Vehiculo> table;
    @FXML
    private TableColumn<Vehiculo, String> cMatricula;
    @FXML
    private TableColumn<Vehiculo, String> cTipo;
    @FXML
    private TableColumn<Vehiculo, String> cPropietario;

    private final TallerDatos datos;
    private FilteredList<Vehiculo> filtrados;

    public MainController(TallerDatos datos) {
        this.datos = datos;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cMatricula.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMatricula()));
        cTipo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getTipo()));
        cPropietario.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getPropietario()));

        choiceTipo.getItems().add("Todos");
        choiceTipo.getItems().addAll(datos.getTipos());
        choiceTipo.getSelectionModel().selectFirst();

        filtrados = new FilteredList<>(datos.getVehiculos());
        table.setItems(filtrados);

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> filtrar());
        choiceTipo.valueProperty().addListener((observable, oldValue, newValue) -> filtrar());
    }

    private void filtrar() {
        String texto = txtBuscar.getText().trim().toUpperCase();
        String tipo = choiceTipo.getValue();
        filtrados.setPredicate(vehiculo -> {
            boolean coincideMatricula = vehiculo.getMatricula().toUpperCase().contains(texto);
            boolean coincideTipo = tipo.equals("Todos") || vehiculo.getTipo().equals(tipo);
            return coincideMatricula && coincideTipo;
        });
    }
}
