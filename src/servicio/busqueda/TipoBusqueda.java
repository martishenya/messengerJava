package servicio.busqueda;

import servicio.busqueda.condiciones.Condicion;
import servicio.busqueda.condiciones.CondicionFecha;
import servicio.busqueda.condiciones.CondicionTexto;
import servicio.busqueda.condiciones.CondicionUsername;

import java.time.LocalDate;

public enum TipoBusqueda {

    TEXTO("texto:"){
        @Override
        public Condicion crearCond(String text){
            return new CondicionTexto(text);
        }
    },
    USERNAME("username:") {
        @Override
        public Condicion crearCond(String username) {
            return new CondicionUsername(username);
        }
    },
    FECHA("fecha:") {
        @Override
        public Condicion crearCond (String fecha){

//            вот тут разобарться с форматом который вводить пользователю нужно
            LocalDate fechaFormat = LocalDate.parse(fecha);

            return new CondicionFecha(fechaFormat);
        }
    };

    private final String prefijo;


    TipoBusqueda(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public abstract Condicion crearCond(String valor);
}
