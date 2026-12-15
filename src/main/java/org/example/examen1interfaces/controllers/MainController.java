package org.example.examen1interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.collections.ListChangeListener;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.examen1interfaces.common.AppContext;
import org.example.examen1interfaces.common.SceneNavigator;
import org.example.examen1interfaces.data.TallerDatos;
import org.example.examen1interfaces.models.Vehiculo;

import java.net.URL;
import java.util.Locale;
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
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnFicha;
    @FXML
    private Label lblTurismos;
    @FXML
    private Label lblFurgonetas;
    @FXML
    private Label lblMotos;
    @FXML
    private Label lblTotal;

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

        btnEliminar.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        btnFicha.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());

        table.setOnMouseClicked(evento -> {
            if (evento.getClickCount() == 2 && table.getSelectionModel().getSelectedItem() != null) {
                verFicha(null);
            }
        });

        actualizarResumen();
        datos.getVehiculos().addListener((ListChangeListener<Vehiculo>) cambio -> actualizarResumen());
    }

    private void actualizarResumen() {
        lblTurismos.setText(String.valueOf(datos.contarPorTipo(TallerDatos.TURISMO)));
        lblFurgonetas.setText(String.valueOf(datos.contarPorTipo(TallerDatos.FURGONETA)));
        lblMotos.setText(String.valueOf(datos.contarPorTipo(TallerDatos.MOTO)));
        lblTotal.setText(String.format(Locale.forLanguageTag("es-ES"), "%,.2f €", datos.totalFacturado()));
    }

    @FXML
    public void nuevo(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("alta-view.fxml", "Alta de vehículo");
    }

    @FXML
    public void verFicha(ActionEvent actionEvent) {
        Vehiculo vehiculo = table.getSelectionModel().getSelectedItem();
        if (vehiculo == null) {
            return;
        }
        AppContext.getInstance().put("vehiculo", vehiculo);
        SceneNavigator.navigateToInjection("ficha-view.fxml", "Ficha de vehículo");
    }

    @FXML
    public void eliminar(ActionEvent actionEvent) {
        Vehiculo vehiculo = table.getSelectionModel().getSelectedItem();
        if (vehiculo == null) {
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(table.getScene().getWindow());
        alert.setTitle("Eliminar vehículo");
        alert.setHeaderText("¿Eliminar el vehículo " + vehiculo.getMatricula() + "?");
        alert.setContentText("Propietario: " + vehiculo.getPropietario() + "\nSe borrarán también sus reparaciones. Esta acción no se puede deshacer.");

        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            datos.bajaVehiculo(vehiculo);
            table.getSelectionModel().clearSelection();
        }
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
