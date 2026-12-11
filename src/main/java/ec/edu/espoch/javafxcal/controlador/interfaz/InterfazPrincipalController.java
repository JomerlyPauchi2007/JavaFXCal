package ec.edu.espoch.javafxcal.controlador.interfaz;

import ec.edu.espoch.javafxcal.controlador.modelo.ControladorModelo;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class InterfazPrincipalController {

    ControladorModelo controladorModelo = new ControladorModelo();

    @FXML
    private TextField Num1;

    @FXML
    private TextField Num2;

    @FXML
    private Label Resultado;

    @FXML
    private Label Mensaje;

    @FXML
    private Button Sumar;

    @FXML
    private Button Limpiar;

    @FXML
    private void Sumar() {
        String num1 = Num1.getText();
        String num2 = Num2.getText();
        String res = controladorModelo.controlarOperacion(num1, num2);
        Mostrar(res);
    }

    @FXML
    private void Limpiar() {
        Num1.clear();
        Num2.clear();
        Resultado.setText("");
    }

    public String getNumOne() {

        return Num1.getText();
    }

    public String getNumTwo() {

        return Num2.getText();
    }

    public void Mostrar(String res) {

        System.out.println("La respuesta es: " + res);

        Resultado.setText(res);

    }
}
