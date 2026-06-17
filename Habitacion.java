public class Habitacion {

    private int numero;
    private double costoNoche;
    private boolean ocupada;

    public Habitacion(int numero, double costoNoche) {
        this.numero = numero;
        this.costoNoche = costoNoche;
        this.ocupada = false;
    }

    public int getNumero() {
        return numero;
    }

    public double getCostoNoche() {
        return costoNoche;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    @Override
    public String toString() {
        return "Habitacion " + numero +
                " Costo:" + costoNoche +
                " Ocupada:" + ocupada;
    }
}