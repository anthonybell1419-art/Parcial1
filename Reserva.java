import java.time.LocalDate;

public class Reserva {

    private Huesped huesped;
    private Habitacion habitacion;
    private int noches;
    private double total;
    private LocalDate fecha;

    public Reserva(Huesped huesped,
                   Habitacion habitacion,
                   int noches) {

        this.huesped = huesped;
        this.habitacion = habitacion;
        this.noches = noches;

        total = noches * habitacion.getCostoNoche();

        fecha = LocalDate.now();
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {

        return fecha +
                " | " +
                huesped.getNombre() +
                " | Hab:" +
                habitacion.getNumero() +
                " | Total:" +
                total;
    }
}