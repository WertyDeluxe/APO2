module org.felipe.pruebaoregon {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.felipe.pruebaoregon to javafx.fxml;
    exports org.felipe.pruebaoregon;
    exports org.felipe.pruebaoregon.model;
    opens org.felipe.pruebaoregon.model to javafx.fxml;
    exports org.felipe.pruebaoregon.controller;
    opens org.felipe.pruebaoregon.controller to javafx.fxml;
}