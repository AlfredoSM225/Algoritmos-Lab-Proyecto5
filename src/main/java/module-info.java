module com.example.algoritmosjuegos {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;

    exports GUI;

    opens GUI to javafx.fxml;

    opens GestorVideojuegos to javafx.base;
}