import java.util.Scanner;

public class EmergencyDetector {

    int umbralGravedad = 5; // si es menor que esto, pide confirmación

    public EmergencyDetector() {
    }

    public EmergencyEvent detectar() {
        Scanner scanner = new Scanner(System.in);

        // 1. ¿ACTIVAR EMERGENCIA?
        System.out.println("¿Quieres activar una emergencia?");
        System.out.println("1. Sí");
        System.out.println("2. No");
        System.out.print("Opción: ");
        String opcionActivar = scanner.nextLine();

        if (!opcionActivar.equals("1")) {
            System.out.println("No se ha activado ninguna emergencia.");
            return null;
        }

        // 2. TIPO DE EMERGENCIA
        String tipo = elegirTipoEmergencia(scanner);

        // 3. UBICACIÓN
        String ubicacion = elegirUbicacion(scanner);

        // 4. DATOS DEL USUARIO
        String[] datos = elegirDatosUsuario(scanner);
        String nombre = datos[0];
        String telefono = datos[1];

        // 5. GRAVEDAD
        int gravedad = elegirGravedad(scanner);

        // 6. VALIDACIÓN POR UMBRAL
        if (gravedad < umbralGravedad) {
            System.out.println("\nLa gravedad es baja (" + gravedad + ").");
            System.out.println("¿Seguro que quieres enviar la emergencia?");
            System.out.println("1. Sí, enviar");
            System.out.println("2. No, cancelar");
            System.out.print("Opción: ");
            String confirma = scanner.nextLine();
            if (!confirma.equals("1")) {
                System.out.println("Emergencia cancelada.");
                return null;
            }
        }

        return new EmergencyEvent(tipo, ubicacion, nombre, telefono, gravedad);
    }

    private String elegirTipoEmergencia(Scanner scanner) {
        while (true) {
            System.out.println("\nSelecciona el tipo de emergencia:");
            System.out.println("1. Sanitaria");
            System.out.println("2. Accidente");
            System.out.println("3. Fuego");
            System.out.println("4. Otra");
            System.out.print("Opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1": return "Sanitaria";
                case "2": return "Accidente";
                case "3": return "Fuego";
                case "4":
                    System.out.print("Escribe el tipo de emergencia: ");
                    return scanner.nextLine();
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    private String elegirUbicacion(Scanner scanner) {
        while (true) {
            System.out.println("\nSelecciona la ubicación:");
            System.out.println("1. Casa");
            System.out.println("2. Trabajo");
            System.out.println("3. Vía pública");
            System.out.println("4. Otra");
            System.out.print("Opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1": return "Casa";
                case "2": return "Trabajo";
                case "3": return "Vía pública";
                case "4":
                    System.out.print("Escribe la ubicación: ");
                    return scanner.nextLine();
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    private String[] elegirDatosUsuario(Scanner scanner) {
        while (true) {
            System.out.println("\nDatos del usuario:");
            System.out.println("1. Usar datos por defecto");
            System.out.println("2. Escribir mis datos");
            System.out.print("Opción: ");
            String opcion = scanner.nextLine();

            if (opcion.equals("1")) {
                return new String[]{"Usuario", "600000000"};
            } else if (opcion.equals("2")) {
                System.out.print("Escribe tu nombre: ");
                String nombre = scanner.nextLine();
                System.out.print("Escribe tu teléfono: ");
                String telefono = scanner.nextLine();
                return new String[]{nombre, telefono};
            } else {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    private int elegirGravedad(Scanner scanner) {
        while (true) {
            System.out.println("\nSelecciona la gravedad:");
            System.out.println("1. Leve (poco grave)");
            System.out.println("2. Media");
            System.out.println("3. Grave");
            System.out.println("4. Escribir un número (1-10)");
            System.out.print("Opción: ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1": return 3;
                case "2": return 6;
                case "3": return 9;
                case "4": return leerNumeroGravedad(scanner);
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    private int leerNumeroGravedad(Scanner scanner) {
        while (true) {
            System.out.print("Escribe un número del 1 al 10: ");
            String texto = scanner.nextLine();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= 1 && valor <= 10) {
                    return valor;
                } else {
                    System.out.println("Debe ser entre 1 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("No es un número válido.");
            }
        }
    }
}
