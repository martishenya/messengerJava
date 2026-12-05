package servicio.busqueda;

import modelos.Chat;
import modelos.Mensaje;

public class ItemResultadoBusqueda {

    private final Chat chat;
    private final Mensaje mensaje;

    public ItemResultadoBusqueda(Chat chat, Mensaje mensaje) {
        this.chat = chat;
        this.mensaje = mensaje;
    }

    public Chat getChatDeBusqueda() {
        return chat;
    }

    public Mensaje getMensajeDeBusqueda() {
        return mensaje;
    }
}
