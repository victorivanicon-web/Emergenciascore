public class Main {

    public static void main(String[] args) {

        // Mensaje de ayuda
        System.out.println("=====================================");
        System.out.println(" SISTEMA DE EMERGENCIAS 112 (SIMULADO)");
        System.out.println("=====================================");
        System.out.println(" Instrucciones:");
        System.out.println(" - Para cada pregunta, escribe el número de la opción.");
        System.out.println(" - Ejemplo: escribe 1 para 'Sí', 2 para 'No', etc.");
        System.out.println("=====================================\n");

        EmergencyDetector detector = new EmergencyDetector();
        AlertSender sender = new AlertSender("112", "alertas.txt");

        System.out.println("=== INICIANDO SISTEMA ===");

        EmergencyEvent event = detector.detectar();

        sender.enviarAlerta(event);
        sender.notificarContacto(event);

        System.out.println("\nPrograma finalizado.");
    }
}
