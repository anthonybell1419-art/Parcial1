import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GestorHotel hotel =
                new GestorHotel();

        Thread hiloSecundario_ProcesoAsincrono =
                new Thread(() -> {

                    while (true) {

                        try {

                            Thread.sleep(10000);

                            System.out.println(
                                    "\n[Sistema activo]");

                        } catch (Exception e) {
                        }
                    }
                });

        hiloSecundario_ProcesoAsincrono.setDaemon(true);
        hiloSecundario_ProcesoAsincrono.start();

        boolean isFlujoActivo_ControlGeneral =
                true;

        while
        (isFlujoActivo_ControlGeneral) {

            System.out.println("\n1. Registrar huesped");
            System.out.println("2. Listar huespedes");
            System.out.println("3. Buscar huesped");
            System.out.println("4. Registrar habitacion");
            System.out.println("5. Crear reserva");
            System.out.println("6. Historial");
            System.out.println("7. Total reservas");
            System.out.println("8. Guardar");
            System.out.println("9. Cargar");
            System.out.println("10. Salir");

            int op = sc.nextInt();
            sc.nextLine();

            try {

                switch (op) {

                    case 1:

                        System.out.print("Nombre: ");
                        String nom =
                                sc.nextLine();

                        System.out.print("ID: ");
                        String id =
                                sc.nextLine();

                        hotel.registrarHuesped(
                                new Huesped(
                                        nom,
                                        id));

                        break;

                    case 2:

                        for (Huesped h :
                                hotel.getHuespedes()) {

                            System.out.println(h);
                        }

                        break;

                    case 3:

                        System.out.print("ID: ");
                        id = sc.nextLine();

                        System.out.println(
                                hotel.buscarHuesped(id));

                        break;

                    case 4:

                        System.out.print(
                                "Numero: ");

                        int num =
                                sc.nextInt();

                        System.out.print(
                                "Costo: ");

                        double costo =
                                sc.nextDouble();

                        hotel.registrarHabitacion(
                                new Habitacion(
                                        num,
                                        costo));

                        break;

                    case 5:

                        System.out.print("ID: ");
                        id = sc.next();

                        System.out.print(
                                "Habitacion: ");

                        num = sc.nextInt();

                        System.out.print(
                                "Noches: ");

                        int noches =
                                sc.nextInt();

                        hotel.crearReserva(
                                id,
                                num,
                                noches);

                        break;

                    case 6:

                        System.out.print(
                                "ID: ");

                        id = sc.next();

                        hotel.historial(id);

                        break;

                    case 7:

                        System.out.println(
                                hotel.totalReservas());

                        break;

                    case 8:

                        hotel.guardarArchivo();

                        System.out.println(
                                "Guardado");

                        break;

                    case 9:

                        hotel.cargarArchivo();

                        System.out.println(
                                "Cargado");

                        break;

                    case 10:

                        isFlujoActivo_ControlGeneral =
                                false;

                        break;
                }

            } catch (Exception e) {

                System.out.println(
                        e.getMessage());
            }
        }
    }
}