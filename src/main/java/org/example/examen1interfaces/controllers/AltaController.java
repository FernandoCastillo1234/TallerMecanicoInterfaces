package org.example.examen1interfaces.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import org.example.examen1interfaces.common.SceneNavigator;
import org.example.examen1interfaces.data.TallerDatos;
import org.example.examen1interfaces.models.Vehiculo;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AltaController implements Initializable {

    @FXML
    private TextField txtMatricula;
    @FXML
    private ChoiceBox<String> choiceTipo;
    @FXML
    private DatePicker dateFecha;
    @FXML
    private TextField txtPropietario;
    @FXML
    private TextField txtTelefono;

    private final TallerDatos datos;

    public AltaController(TallerDatos datos) {
        this.datos = datos;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        choiceTipo.getItems().addAll(datos.getTipos());

        // TextFormatter filtra cada pulsación: si el texto resultante no cumple el patrón, el cambio se descarta
        txtTelefono.setTextFormatter(new TextFormatter<String>(cambio ->
                cambio.getControlNewText().matches("\\d{0,15}") ? cambio : null));

        txtMatricula.setTextFormatter(new TextFormatter<String>(cambio -> {
            cambio.setText(cambio.getText().toUpperCase());
            return cambio.getControlNewText().length() <= 7 ? cambio : null;
        }));
    }

    @FXML
    public void guardar(ActionEvent actionEvent) {
        String matricula = txtMatricula.getText().trim();
        String tipo = choiceTipo.getValue();
        LocalDate fecha = dateFecha.getValue();
        String propietario = txtPropietario.getText().trim();
        String telefono = txtTelefono.getText().trim();

        String errores = "";
        if (matricula.isEmpty()) {
            errores += "- La matrícula es obligatoria.\n";
        } else if (!matricula.matches("\\d{4}[A-Z]{3}")) {
            errores += "- La matrícula debe tener 4 números y 3 letras, por ejemplo 1234ABC.\n";
        } else if (datos.existeMatricula(matricula)) {
            errores += "- Ya existe un vehículo con la matrícula " + matricula + ".\n";
        }
        if (tipo == null) {
            errores += "- Elige el tipo de vehículo.\n";
        }
        if (fecha != null && fecha.isAfter(LocalDate.now())) {
            errores += "- La fecha de matriculación no puede ser futura.\n";
        }
        if (propietario.isEmpty()) {
            errores += "- El propietario es obligatorio.\n";
        }

        if (!errores.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(txtMatricula.getScene().getWindow());
            alert.setTitle("Alta de vehículo");
            alert.setHeaderText("Revisa los datos del formulario");
            alert.setContentText(errores);
            alert.showAndWait();
            return;
        }

        Vehiculo vehiculo = new Vehiculo(matricula, tipo, fecha, propietario, telefono.isEmpty() ? null : telefono);
        datos.altaVehiculo(vehiculo);
        SceneNavigator.navigateToInjection("main-view.fxml", "Vehículos");
    }

    @FXML
    public void cancelar(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Vehículos");
    }
}
