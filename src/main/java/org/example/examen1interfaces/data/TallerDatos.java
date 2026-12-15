package org.example.examen1interfaces.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.examen1interfaces.models.Reparacion;
import org.example.examen1interfaces.models.Vehiculo;

import java.time.LocalDate;

public class TallerDatos {

    public static final String TURISMO = "Turismo";
    public static final String FURGONETA = "Furgoneta";
    public static final String MOTO = "Moto";

    private final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();

    public TallerDatos() {
        cargarDatosEjemplo();
    }

    public ObservableList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public ObservableList<String> getTipos() {
        return FXCollections.observableArrayList(TURISMO, FURGONETA, MOTO);
    }

    public boolean existeMatricula(String matricula) {
        for (Vehiculo v : vehiculos) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) {
                return true;
            }
        }
        return false;
    }

    public boolean altaVehiculo(Vehiculo vehiculo) {
        if (existeMatricula(vehiculo.getMatricula())) {
            return false;
        }
        vehiculos.add(vehiculo);
        return true;
    }

    public void bajaVehiculo(Vehiculo vehiculo) {
        vehiculos.remove(vehiculo);
    }

    public void registrarReparacion(Vehiculo vehiculo, Reparacion reparacion) {
        vehiculo.addReparacion(reparacion);
    }

    public int contarPorTipo(String tipo) {
        int total = 0;
        for (Vehiculo v : vehiculos) {
            if (v.getTipo().equals(tipo)) {
                total++;
            }
        }
        return total;
    }

    public double totalFacturado() {
        double total = 0;
        for (Vehiculo v : vehiculos) {
            total += v.getCosteTotal();
        }
        return total;
    }

    private void cargarDatosEjemplo() {
        Vehiculo v1 = new Vehiculo("1234ABC", TURISMO, LocalDate.of(2018, 6, 20), "Javier Ortega", "600555666");
        v1.addReparacion(new Reparacion(LocalDate.of(2025, 2, 14), "Cambio de frenos", 180.50));
        v1.addReparacion(new Reparacion(LocalDate.of(2025, 3, 2), "Revisión pre-ITV", 65.00));

        Vehiculo v2 = new Vehiculo("5678DEF", TURISMO, LocalDate.of(2020, 1, 15), "Lucía Romero Gil", "611222333");
        v2.addReparacion(new Reparacion(LocalDate.of(2025, 5, 10), "Cambio de aceite y filtros", 95.00));

        Vehiculo v3 = new Vehiculo("9012GHJ", FURGONETA, LocalDate.of(2016, 9, 3), "Transportes Ruiz", "955123456");
        v3.addReparacion(new Reparacion(LocalDate.of(2024, 11, 22), "Cambio de embrague", 620.00));
        v3.addReparacion(new Reparacion(LocalDate.of(2025, 4, 8), "Sustitución de neumáticos", 340.00));
        v3.addReparacion(new Reparacion(LocalDate.of(2025, 9, 30), "Revisión general", 120.00));

        Vehiculo v4 = new Vehiculo("3456KLM", FURGONETA, null, "Pedro Sánchez Mora", null);

        Vehiculo v5 = new Vehiculo("7890NPR", MOTO, LocalDate.of(2021, 4, 11), "Marta Díaz León", "622444555");
        v5.addReparacion(new Reparacion(LocalDate.of(2025, 6, 18), "Cambio de cadena", 85.90));

        Vehiculo v6 = new Vehiculo("2468STV", MOTO, LocalDate.of(2019, 7, 25), "Carlos Navarro", "633777888");

        Vehiculo v7 = new Vehiculo("1357WXY", TURISMO, LocalDate.of(2022, 12, 1), "Ana Belén Torres", "644999000");
        v7.addReparacion(new Reparacion(LocalDate.of(2025, 10, 5), "Cambio de batería", 110.00));

        vehiculos.addAll(v1, v2, v3, v4, v5, v6, v7);
    }
}
