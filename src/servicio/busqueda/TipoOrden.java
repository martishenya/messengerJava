package servicio.busqueda;

import servicio.busqueda.comparadores.ComparadorFecha;
import servicio.busqueda.comparadores.ComparadorTexto;
import servicio.busqueda.comparadores.ComparadorUsername;

import java.util.Comparator;

public enum TipoOrden {

//    en teoria podriamos usar enum ya existente TipoBusqueda pero para tener
//    las opciones de anadir nuevas formas de ordenar creamos este nuevo enum

    USERNAME{
        @Override
        public Comparator<ItemResultadoBusqueda> getComparator(){
            return new ComparadorUsername();
        }
    },
    TEXTO{
        @Override
        public Comparator<ItemResultadoBusqueda> getComparator() {
            return new ComparadorTexto();
        }
        },
    FECHA {
        @Override
        public Comparator<ItemResultadoBusqueda> getComparator() {
            return new ComparadorFecha();
        }
    };

    public abstract Comparator<ItemResultadoBusqueda> getComparator();

}
