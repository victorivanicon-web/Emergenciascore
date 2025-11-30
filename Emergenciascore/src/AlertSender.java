import java.io.FileWriter;
import java.io.IOException;

/**
 * Envía la alerta:
 * - La muestra por consola
 * - La guarda en un archivo de texto
 */
public class AlertSender {

    String destino;
    String archivoLog;

    public AlertSender(String destino, String archivoLog) {
        this.destino = destino;
        this.archivoLog = archivoLog;
    }

    public void enviarAlerta(EmergencyEvent event) {
        if (event == null) {
            System.out.println("No hay emergencia para enviar.");
            return;
        }

        System.out.println("\n=== ENVIANDO ALERTA ===");
        System.out.println("Destino: " + destino);
        System.out.println(event.toString());

        try (FileWriter writer = new FileWriter(archivoLog, true)) {
            writer.write(event.toString());
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Error al escribir en archivo: " + e.getMessage());
        }
    }

    public void notificarContacto(EmergencyEvent event) {
        if (event == null) {
            return;
        }

        System.out.println("\n(Notificación simulada)");
        System.out.println("Enviando SMS a " + event.getNombreUsuario() +
                " al número " + event.getTelefono());
    }
}
