import java.io.*;
import java.util.ArrayList;

public class GestorHotel {

    private ArrayList<Huesped> huespedes;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Reserva> reservas;

    public GestorHotel() {

        huespedes = new ArrayList<>();
        habitaciones = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    public void registrarHuesped(Huesped h)
            throws ReservaException {

        for (Huesped x : huespedes) {

            if (x.getIdentificacion()
                    .equals(h.getIdentificacion())) {

                throw new ReservaException(
                        "Huesped duplicado");
            }
        }

        huespedes.add(h);
    }

    public ArrayList<Huesped> getHuespedes() {
        return huespedes;
    }

    public Huesped buscarHuesped(String id) {

        for (Huesped h : huespedes) {

            if (h.getIdentificacion()
                    .equals(id)) {

                return h;
            }
        }

        return null;
    }

    public void registrarHabitacion(
            Habitacion h) {

        habitaciones.add(h);
    }

    public Habitacion buscarHabitacion(
            int numero) {

        for (Habitacion h : habitaciones) {

            if (h.getNumero() == numero) {
                return h;
            }
        }

        return null;
    }

    public void crearReserva(
            String id,
            int numero,
            int noches)
            throws ReservaException {

        if (noches <= 0)
            throw new ReservaException(
                    "Noches invalidas");

        Huesped h =
                buscarHuesped(id);

        Habitacion hab =
                buscarHabitacion(numero);

        if (h == null)
            throw new ReservaException(
                    "Huesped no existe");

        if (hab == null)
            throw new ReservaException(
                    "Habitacion no existe");

        if (hab.isOcupada())
            throw new ReservaException(
                    "Habitacion ocupada");

        Reserva r =
                new Reserva(h, hab, noches);

        reservas.add(r);

        hab.setOcupada(true);
    }

    public void historial(String id) {

        for (Reserva r : reservas) {

            if (r.getHuesped()
                    .getIdentificacion()
                    .equals(id)) {

                System.out.println(r);
            }
        }
    }

    public double totalReservas() {

        double suma = 0;

        for (Reserva r : reservas) {
            suma += r.getTotal();
        }

        return suma;
    }

    public void guardarArchivo()
            throws IOException {

        FileWriter manejadorDestino_FileI_O =
                new FileWriter("hotel.txt");

        for (Huesped h : huespedes) {

            manejadorDestino_FileI_O.write(
                    h.getIdentificacion()
                    + ";"
                    + h.getNombre()
                    + "\n");
        }

        manejadorDestino_FileI_O.close();
    }

    public void cargarArchivo()
            throws IOException {

        BufferedReader manejadorDestino_FileI_O =
                new BufferedReader(
                        new FileReader("hotel.txt"));

        String linea;

        while ((linea =
                manejadorDestino_FileI_O.readLine())
                != null) {

            String datos[] =
                    linea.split(";");

            huespedes.add(
                    new Huesped(
                            datos[1],
                            datos[0]));
        }

        manejadorDestino_FileI_O.close();
    }
}