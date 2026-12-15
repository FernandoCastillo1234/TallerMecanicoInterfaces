package org.example.examen1interfaces.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class Vehiculo {

    private String matricula;
    private String tipo;
    private LocalDate fechaMatriculacion;
    private String propietario;
    private String telefono;
    private final ObservableList<Reparacion> reparaciones = FXCollections.observableArrayList();

    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion, String propietario, String telefono) {
        this.matricula = matricula;
        this.tipo = tipo;
        this.fechaMatriculacion = fechaMatriculacion;
        this.propietario = propietario;
        this.telefono = telefono;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    public void setFechaMatriculacion(LocalDate fechaMatriculacion) {
        this.fechaMatriculacion = fechaMatriculacion;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ObservableList<Reparacion> getReparaciones() {
        return reparaciones;
    }

    public void addReparacion(Reparacion reparacion) {
        reparaciones.add(reparacion);
    }

    public double getCosteTotal() {
        double total = 0;
        for (Reparacion r : reparaciones) {
            total += r.getImporte();
        }
        return total;
    }
}
