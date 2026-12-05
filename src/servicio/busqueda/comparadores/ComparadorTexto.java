package servicio.busqueda.comparadores;

import servicio.busqueda.ItemResultadoBusqueda;

import java.util.Comparator;

public class ComparadorTexto implements Comparator<ItemResultadoBusqueda> {
    @Override
    public int compare(ItemResultadoBusqueda i1, ItemResultadoBusqueda i2) {
        return i1.getMensajeDeBusqueda().getTexto().compareTo(i2.getMensajeDeBusqueda().getTexto());
    }
}
