package servicio.busqueda.condiciones;

import modelos.Mensaje;

public class CondicionTexto implements Condicion {

    private final String text;

    public CondicionTexto(String text) {
        this.text = text;
    }


    @Override
    public boolean apply(Mensaje mensaje) {
        return mensaje.getTexto().contains(text);
    }
}
