package servicio.busqueda.comparadores;

import servicio.busqueda.ItemResultadoBusqueda;

import java.util.Comparator;

public class ComparadorFecha implements Comparator<ItemResultadoBusqueda> {
    @Override
    public int compare(ItemResultadoBusqueda i1, ItemResultadoBusqueda i2) {
        return i1.getMensajeDeBusqueda().getFechaHora().compareTo(i2.getMensajeDeBusqueda().getFechaHora());
    }
}
