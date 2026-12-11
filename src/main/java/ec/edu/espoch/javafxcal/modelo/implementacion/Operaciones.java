package ec.edu.espoch.javafxcal.modelo.implementacion;

import ec.edu.espoch.javafxcal.modelo.interfaz.InterfazOperacion;
import ec.edu.espoch.javafxcal.modelo.objeto.Operacion;

public class Operaciones implements InterfazOperacion {

    @Override
    public double sumar(Operacion operacion) {
        return operacion.getNumUno() + operacion.getNumDos();
    }
}
