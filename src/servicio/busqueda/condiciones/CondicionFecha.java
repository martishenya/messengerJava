package servicio.busqueda.condiciones;

import modelos.Mensaje;

import java.time.LocalDate;

public class CondicionFecha implements Condicion {

    private final LocalDate fecha;

    public CondicionFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public boolean apply(Mensaje mensaje) {
        return mensaje.getFechaHora().toLocalDate().isEqual(fecha);
    }
}
