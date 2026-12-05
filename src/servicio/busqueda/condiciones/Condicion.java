package servicio.busqueda.condiciones;

import modelos.Mensaje;

public interface Condicion {

    public boolean apply(Mensaje mensaje);


}
