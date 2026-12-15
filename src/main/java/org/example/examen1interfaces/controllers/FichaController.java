package org.example.examen1interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.examen1interfaces.common.AppContext;
import org.example.examen1interfaces.common.SceneNavigator;
import org.example.examen1interfaces.data.TallerDatos;
import org.example.examen1interfaces.models.Reparacion;
import org.example.examen1interfaces.models.Vehiculo;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Locale ES = Locale.forLanguageTag("es-ES");

    @FXML
    private Label lblMatricula;
    @FXML
    private Label lblTipo;
    @FXML
    private Label lblFecha;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblPropietario;
    @FXML
    private TableView<Reparacion> tableReparaciones;
    @FXML
    private TableColumn<Reparacion, String> cFecha;
    @FXML
    private TableColumn<Reparacion, String> cMotivo;
    @FXML
    private TableColumn<Reparacion, String> cImporte;

    private final TallerDatos datos;
    private Vehiculo vehiculo;

    public FichaController(TallerDatos datos) {
        this.datos = datos;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cFecha.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getFecha().format(FORMATO_FECHA)));
        cMotivo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory(row -> new SimpleStringProperty(String.format(ES, "%,.2f €", row.getValue().getImporte())));

        if (AppContext.getInstance().getDatos().containsKey("vehiculo")) {
            vehiculo = (Vehiculo) AppContext.getInstance().get("vehiculo");
            lblMatricula.setText(vehiculo.getMatricula());
            lblTipo.setText(vehiculo.getTipo());
            lblFecha.setText(vehiculo.getFechaMatriculacion() == null ? "--" : vehiculo.getFechaMatriculacion().format(FORMATO_FECHA));
            lblTelefono.setText(vehiculo.getTelefono() == null ? "--" : vehiculo.getTelefono());
            lblPropietario.setText(vehiculo.getPropietario());
            tableReparaciones.setItems(vehiculo.getReparaciones());
        }
    }

    @FXML
    public void cerrar(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Vehículos");
    }
}
