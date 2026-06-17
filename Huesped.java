public class Huesped extends Persona {

    public Huesped(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    @Override
    public String toString() {
        return identificacion + " - " + nombre;
    }
}