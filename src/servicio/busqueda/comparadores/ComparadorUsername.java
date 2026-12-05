package servicio.busqueda.comparadores;

import servicio.busqueda.ItemResultadoBusqueda;

import java.util.Comparator;

public class ComparadorUsername implements Comparator<ItemResultadoBusqueda> {
    @Override
    public int compare(ItemResultadoBusqueda i1, ItemResultadoBusqueda i2) {
        return i1.getMensajeDeBusqueda().getRemitente().getUsername().compareToIgnoreCase(i2.getMensajeDeBusqueda().getRemitente().getUsername());
    }
}