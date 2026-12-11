package ec.edu.espoch.javafxcal.controlador.modelo;

import ec.edu.espoch.javafxcal.modelo.implementacion.Operaciones;
import ec.edu.espoch.javafxcal.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.javafxcal.modelo.objeto.Operacion;

public class ControladorModelo {

    public String controlarOperacion(String uno, String dos) {

        try {
            float num1 = Float.parseFloat(uno);
            float num2 = Float.parseFloat(dos);

            Operacion operacion = new Operacion(num1, num2);
            InterfazOperacion interfazoperacion = new Operaciones();
            float respuesta = (float) interfazoperacion.sumar(operacion);
            String res = String.valueOf(respuesta);
            return res;
        } catch (Exception e) {

        }
        return "";
    }
}
