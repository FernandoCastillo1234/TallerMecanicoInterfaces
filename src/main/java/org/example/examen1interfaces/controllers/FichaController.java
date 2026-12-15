package org.example.examen1interfaces.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.examen1interfaces.common.AppContext;
import org.example.examen1interfaces.common.SceneNavigator;
import org.example.examen1interfaces.data.TallerDatos;
import org.example.examen1interfaces.models.Reparacion;
import org.example.examen1interfaces.models.Vehiculo;

import java.net.URL;
import java.time.LocalDate;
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
    @FXML
    private Label lblNumReparaciones;
    @FXML
    private Label lblCosteTotal;
    @FXML
    private DatePicker dateReparacion;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;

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

        dateReparacion.setValue(LocalDate.now());
        txtImporte.setTextFormatter(new TextFormatter<String>(cambio ->
                cambio.getControlNewText().matches("\\d{0,6}([.,]\\d{0,2})?") ? cambio : null));

        if (AppContext.getInstance().getDatos().containsKey("vehiculo")) {
            vehiculo = (Vehiculo) AppContext.getInstance().get("vehiculo");
            lblMatricula.setText(vehiculo.getMatricula());
            lblTipo.setText(vehiculo.getTipo());
            lblFecha.setText(vehiculo.getFechaMatriculacion() == null ? "--" : vehiculo.getFechaMatriculacion().format(FORMATO_FECHA));
            lblTelefono.setText(vehiculo.getTelefono() == null ? "--" : vehiculo.getTelefono());
            lblPropietario.setText(vehiculo.getPropietario());
            // la tabla muestra la ObservableList del propio vehículo, por eso la reparación nueva aparece sin recargar
            tableReparaciones.setItems(vehiculo.getReparaciones());

            actualizarTotales();
            vehiculo.getReparaciones().addListener((ListChangeListener<Reparacion>) cambio -> actualizarTotales());
        }
    }

    private void actualizarTotales() {
        lblNumReparaciones.setText(String.valueOf(vehiculo.getReparaciones().size()));
        lblCosteTotal.setText(String.format(ES, "%,.2f €", vehiculo.getCosteTotal()));
    }

    @FXML
    public void anadirReparacion(ActionEvent actionEvent) {
        LocalDate fecha = dateReparacion.getValue();
        String motivo = txtMotivo.getText().trim();
        String textoImporte = txtImporte.getText().trim().replace(',', '.');
        double importe = textoImporte.isEmpty() || textoImporte.equals(".") ? 0 : Double.parseDouble(textoImporte);

        String errores = "";
        if (fecha == null) {
            errores += "- La fecha es obligatoria.\n";
        } else if (fecha.isAfter(LocalDate.now())) {
            errores += "- La fecha no puede ser futura.\n";
        }
        if (motivo.isEmpty()) {
            errores += "- El motivo es obligatorio.\n";
        }
        if (importe <= 0) {
            errores += "- El importe debe ser mayor que 0.\n";
        }

        if (!errores.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(txtMotivo.getScene().getWindow());
            alert.setTitle("Nueva reparación");
            alert.setHeaderText("Revisa los datos de la reparación");
            alert.setContentText(errores);
            alert.showAndWait();
            return;
        }

        datos.registrarReparacion(vehiculo, new Reparacion(fecha, motivo, importe));
        dateReparacion.setValue(LocalDate.now());
        txtMotivo.clear();
        txtImporte.clear();
    }

    @FXML
    public void cerrar(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Vehículos");
    }
}
