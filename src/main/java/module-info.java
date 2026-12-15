module org.example.interfaces {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;

    opens org.example.interfaces to javafx.fxml;
    exports org.example.interfaces;

    opens org.example.interfaces.controllers to javafx.fxml;
    exports org.example.interfaces.controllers;
}