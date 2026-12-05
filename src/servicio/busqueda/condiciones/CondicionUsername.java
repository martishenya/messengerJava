package servicio.busqueda.condiciones;

import modelos.Mensaje;

public class CondicionUsername implements Condicion {

    private final String username;

    public CondicionUsername(String username) {
        this.username = username;
    }

    @Override
    public boolean apply(Mensaje mensaje) {
        return mensaje.getRemitente().getUsername().equalsIgnoreCase(username);
    }
}
