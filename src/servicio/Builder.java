package servicio;

import modelos.Chat;
import modelos.Mensaje;
import modelos.Usuario;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Builder {

    public static void datosEjemplo(GestorMensajeria mensajeria){

        mensajeria.crearUsuario("Arjun", "Penkar", "A", "1234");
        mensajeria.crearUsuario("Carla", "Zhu", "carlaaa", "1234");
        mensajeria.crearUsuario("Maxim", "Martishenya", "makson", "1234");
        mensajeria.crearUsuario("Pablo", "Garcia", "pablo", "1234");

        Usuario us1 = mensajeria.buscarUsuario("A");
        Usuario us2 = mensajeria.buscarUsuario("carlaaa");
        Usuario us3 = mensajeria.buscarUsuario("makson");
        Usuario us4 = mensajeria.buscarUsuario("pablo");

        mensajeria.crearChatPrivado(us1, us2);
        mensajeria.crearChatPrivado(us1, us3);
        mensajeria.crearChatPrivado(us2, us3);
        mensajeria.crearChatPrivado(us3, us4);

        Chat chat12 = mensajeria.buscarChatPrivado(us1, us2);
        Chat chat13 = mensajeria.buscarChatPrivado(us1, us3);
        Chat chat23 = mensajeria.buscarChatPrivado(us2, us3);
        Chat chat34 = mensajeria.buscarChatPrivado(us3, us4);

        // Chat Arjun y Carla

        anadirMensajeEjemplo(chat12, us1, "Hola que tal?", LocalDateTime.of(2026, 12, 1, 10, 30));
        anadirMensajeEjemplo(chat12, us2, "Hola, bien y tu??", LocalDateTime.of(2026, 12, 1, 10, 32));
        anadirMensajeEjemplo(chat12, us1, "Has preparado el parcial de Java?", LocalDateTime.of(2026, 12, 3, 17, 15));
        anadirMensajeEjemplo(chat12, us2, "Tengo los apuntes de Java.", LocalDateTime.of(2026, 12, 3, 17, 20));
        anadirMensajeEjemplo(chat12, us2, "Te los paso esta tarde.", LocalDateTime.of(2026, 12, 3, 17, 21));

        // Chat Arjun y Max

        anadirMensajeEjemplo(chat13, us3, "Hola, recuerdas cuando tenemos el parcial de Java?", LocalDateTime.of(2026, 12, 1, 12, 10));
        anadirMensajeEjemplo(chat13, us1, "Hola, este jueves, no?", LocalDateTime.of(2026, 12, 1, 12, 15));
        anadirMensajeEjemplo(chat13, us3, "Tenemos que terminar el proyecto.", LocalDateTime.of(2026, 12, 2, 16, 30));
        anadirMensajeEjemplo(chat13, us1, "Estoy trabajando en la busqueda global.", LocalDateTime.of(2026, 12, 4, 18, 45));
        anadirMensajeEjemplo(chat13, us3, "Perfecto, luego revisamos el codigo.", LocalDateTime.of(2026, 12, 4, 18, 50));

        // Chat Max y Carla

        anadirMensajeEjemplo(chat23, us2, "Hola, tienes los apuntes?", LocalDateTime.of(2026, 12, 2, 9, 15));
        anadirMensajeEjemplo(chat23, us3, "Si, tengo los apuntes de Java.", LocalDateTime.of(2026, 12, 2, 9, 20));
        anadirMensajeEjemplo(chat23, us2, "Gracias por la ayuda.", LocalDateTime.of(2026, 12, 2, 9, 25));
        anadirMensajeEjemplo(chat23, us3, "Nos vemos manana.", LocalDateTime.of(2026, 12, 3, 20, 10));

        // Chat Max y Pablo

        anadirMensajeEjemplo(chat34, us4, "Has terminado el proyecto de Java?", LocalDateTime.of(2026, 12, 3, 14, 30));
        anadirMensajeEjemplo(chat34, us3, "Todavia estoy trabajando en el proyecto.", LocalDateTime.of(2026, 12, 3, 14, 35));
        anadirMensajeEjemplo(chat34, us4, "Podemos revisar el codigo juntos.", LocalDateTime.of(2026, 12, 4, 11, 45));

        // Grupo Universidad (Arjun, Carla, Max y Pablo)

        ArrayList<Usuario> participantes1 = new ArrayList<>();

        participantes1.add(us2);
        participantes1.add(us3);
        participantes1.add(us4);

        Chat grupo1 = mensajeria.crearChatGrupo("Universidad", participantes1, us1);

        anadirMensajeEjemplo(grupo1, us4, "Manana tenemos el parcial de Java.", LocalDateTime.of(2026, 12, 3, 10, 15));
        anadirMensajeEjemplo(grupo1, us2, "Tengo los apuntes de Java.", LocalDateTime.of(2026, 12, 3, 10, 20));
        anadirMensajeEjemplo(grupo1, us3, "Alguien quiere estudiar esta tarde?", LocalDateTime.of(2026, 12, 3, 10, 25));
        anadirMensajeEjemplo(grupo1, us1, "Podemos quedar en la biblioteca.", LocalDateTime.of(2026, 12, 3, 10, 30));
        anadirMensajeEjemplo(grupo1, us2, "Perfecto, a las cinco.", LocalDateTime.of(2026, 12, 3, 10, 32));
        anadirMensajeEjemplo(grupo1, us4, "Hola mundo", LocalDateTime.of(2026, 12, 5, 12, 10));

        // Grupo Proyecto Messenger (Max, Carla y Arjun)

        ArrayList<Usuario> participantes2 = new ArrayList<>();

        participantes2.add(us2);
        participantes2.add(us1);

        Chat grupo2 = mensajeria.crearChatGrupo("Proyecto Messenger", participantes2, us3);

        anadirMensajeEjemplo(grupo2, us3, "He terminado la busqueda global.", LocalDateTime.of(2026, 12, 4, 19, 10));
        anadirMensajeEjemplo(grupo2, us1, "Hay que probar los filtros.", LocalDateTime.of(2026, 12, 4, 19, 15));
        anadirMensajeEjemplo(grupo2, us2, "Tambien tenemos que probar la ordenacion.", LocalDateTime.of(2026, 12, 4, 19, 20));
        anadirMensajeEjemplo(grupo2, us3, "Hola mundo", LocalDateTime.of(2026, 12, 5, 10, 30));
        anadirMensajeEjemplo(grupo2, us2, "El proyecto de Java va bastante bien.", LocalDateTime.of(2026, 12, 5, 10, 35));
        anadirMensajeEjemplo(grupo2, us1, "Luego hacemos un pull request.", LocalDateTime.of(2026, 12, 5, 10, 40));

    }

    private static void anadirMensajeEjemplo(Chat chat, Usuario remitente, String texto, LocalDateTime fechaHora){

        Mensaje mensaje = new Mensaje(0, texto, remitente);
        mensaje.setFechaHora(fechaHora);
        chat.anadirMensaje(mensaje);

    }
}