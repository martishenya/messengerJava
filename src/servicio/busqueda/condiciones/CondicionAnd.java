package servicio.busqueda.condiciones;

import modelos.Mensaje;

public class CondicionAnd implements Condicion {

    Condicion c1;
    Condicion c2;

    public CondicionAnd(Condicion c1, Condicion c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    @Override
    public boolean apply(Mensaje mensaje) {
        return c1.apply(mensaje) && c2.apply(mensaje);
    }
}
