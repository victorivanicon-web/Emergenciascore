public class EmergencyEvent {

    // Campos de la emergencia
    String tipo;
    String ubicacion;
    String nombreUsuario;
    String telefono;
    int gravedad;

    public EmergencyEvent(String tipo,
                          String ubicacion,
                          String nombreUsuario,
                          String telefono,
                          int gravedad) {

        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.nombreUsuario = nombreUsuario;
        this.telefono = telefono;
        this.gravedad = gravedad;
    }

    // --- GETTERS ---

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return  "Tipo: " + tipo +
                " | Ubicación: " + ubicacion +
                " | Usuario: " + nombreUsuario +
                " | Tel: " + telefono +
                " | Gravedad: " + gravedad;
    }
}
