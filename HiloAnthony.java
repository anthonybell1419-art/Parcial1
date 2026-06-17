public class HiloAnthony extends Thread {
    public void run() {

        while (true) {

            try {
            

                Thread.sleep(30000);

                System.out.println("\nGuardando automatico...");

            } catch (Exception e) {

                System.out.println("Error en hilo");
            }
        }
    }

    public Object getIdentificaion() {
        throw new UnsupportedOperationException("Unimplemented method 'getIdentificaion'");
    }

    public void agregarReserva(Reserva r) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarReserva'");
    }

}
