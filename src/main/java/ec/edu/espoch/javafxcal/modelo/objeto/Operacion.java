package ec.edu.espoch.javafxcal.modelo.objeto;

public class Operacion {

    private double numUno;
    private double numDos;

    public Operacion(double numUno, double numDos) {
        this.numUno = numUno;
        this.numDos = numDos;
    }

    public double getNumUno() {
        return numUno;
    }

    public void setNumUno(double numUno) {
        this.numUno = numUno;
    }

    public double getNumDos() {
        return numDos;
    }

    public void setNumDos(double numDos) {
        this.numDos = numDos;
    }
}
