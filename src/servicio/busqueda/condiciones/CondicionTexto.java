package servicio.busqueda.condiciones;

import modelos.Mensaje;

import java.util.Locale;

public class CondicionTexto implements Condicion {

    private final String text;

    public CondicionTexto(String text) {
        this.text = text;
    }


    @Override
    public boolean apply(Mensaje mensaje) {
        return mensaje.getTexto().toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT));
    }
}
