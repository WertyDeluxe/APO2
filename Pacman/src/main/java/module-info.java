module icesi.pacman {
    requires javafx.controls;
    requires javafx.fxml;


    opens icesi.pacman to javafx.fxml;
    exports icesi.pacman;
    exports icesi.pacman.controller;
    opens icesi.pacman.controller to javafx.fxml;
    exports icesi.pacman.model;
    opens icesi.pacman.model to javafx.fxml;
}