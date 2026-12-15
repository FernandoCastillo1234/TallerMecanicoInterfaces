module org.example.examen1interfaces {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.examen1interfaces to javafx.fxml;
    opens org.example.examen1interfaces.controllers to javafx.fxml;
    exports org.example.examen1interfaces;
    exports org.example.examen1interfaces.models;
    exports org.example.examen1interfaces.data;
    exports org.example.examen1interfaces.common;
}
