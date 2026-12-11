module ec.edu.espoch.javafxcal {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.javafxcal.controlador.interfaz to javafx.fxml;
    exports ec.edu.espoch.javafxcal;
    exports ec.edu.espoch.javafxcal.controlador.interfaz;
}
