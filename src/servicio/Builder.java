package servicio;

import modelos.Chat;
import modelos.Usuario;

import java.util.ArrayList;

public class Builder {

    public static void datosEjemplo(GestorMensajeria mensajeria){

        // Usuarios
        mensajeria.crearUsuario("Arjun", "Penkar", "A", "1234");
        mensajeria.crearUsuario("Carla", "Zhu", "carlaaa", "1234");
        mensajeria.crearUsuario("Maxim", "Martishenya", "makson", "1234");
        mensajeria.crearUsuario("Pablo", "Garcia", "pablo", "1234");

        Usuario us1 = mensajeria.buscarUsuario("A");
        Usuario us2 = mensajeria.buscarUsuario("carlaaa");
        Usuario us3 = mensajeria.buscarUsuario("makson");
        Usuario us4 = mensajeria.buscarUsuario("pablo");

        // Chats privados
        mensajeria.crearChatPrivado(us1, us2);
        mensajeria.crearChatPrivado(us1, us3);
        mensajeria.crearChatPrivado(us2, us3);
        mensajeria.crearChatPrivado(us3, us4);

        Chat chat12 = mensajeria.buscarChatPrivado(us1, us2);
        Chat chat13 = mensajeria.buscarChatPrivado(us1, us3);
        Chat chat23 = mensajeria.buscarChatPrivado(us2, us3);
        Chat chat34 = mensajeria.buscarChatPrivado(us3, us4);

        // Chat privado: Arjun y Carla
        mensajeria.enviarMensaje(chat12, us1, "Hola que tal?");
        mensajeria.enviarMensaje(chat12, us2, "Hola, bien y tu??");
        mensajeria.enviarMensaje(chat12, us1, "Has preparado el parcial de Java?");
        mensajeria.enviarMensaje(chat12, us2, "Tengo los apuntes de Java.");
        mensajeria.enviarMensaje(chat12, us2, "Te los paso esta tarde.");

        // Chat privado: Arjun y Maxim
        mensajeria.enviarMensaje(chat13, us3, "Hola, recuerdas cuando tenemos el parcial de Java?");
        mensajeria.enviarMensaje(chat13, us1, "Hola, este jueves, no?");
        mensajeria.enviarMensaje(chat13, us3, "Tenemos que terminar el proyecto.");
        mensajeria.enviarMensaje(chat13, us1, "Estoy trabajando en la busqueda global.");
        mensajeria.enviarMensaje(chat13, us3, "Perfecto, luego revisamos el codigo.");

        // Chat privado: Carla y Maxim
        mensajeria.enviarMensaje(chat23, us2, "Hola, tienes los apuntes?");
        mensajeria.enviarMensaje(chat23, us3, "Si, tengo los apuntes de Java.");
        mensajeria.enviarMensaje(chat23, us2, "Gracias por la ayuda.");
        mensajeria.enviarMensaje(chat23, us3, "Nos vemos manana.");

        // Chat privado: Maxim y Pablo
        mensajeria.enviarMensaje(chat34, us4, "Has terminado el proyecto de Java?");
        mensajeria.enviarMensaje(chat34, us3, "Todavia estoy trabajando en el proyecto.");
        mensajeria.enviarMensaje(chat34, us4, "Podemos revisar el codigo juntos.");

        // Grupo: Universidad
        ArrayList<Usuario> participantes1 = new ArrayList<>();
        participantes1.add(us2);
        participantes1.add(us3);
        participantes1.add(us4);

        Chat grupo1 = mensajeria.crearChatGrupo(
                "Universidad", participantes1, us1);

        mensajeria.enviarMensaje(grupo1, us4, "Manana tenemos el parcial de Java.");
        mensajeria.enviarMensaje(grupo1, us2, "Tengo los apuntes de Java.");
        mensajeria.enviarMensaje(grupo1, us3, "Alguien quiere estudiar esta tarde?");
        mensajeria.enviarMensaje(grupo1, us1, "Podemos quedar en la biblioteca.");
        mensajeria.enviarMensaje(grupo1, us2, "Perfecto, a las cinco.");
        mensajeria.enviarMensaje(grupo1, us4, "Hola mundo");

        // Grupo: Proyecto Messenger
        ArrayList<Usuario> participantes2 = new ArrayList<>();
        participantes2.add(us2);
        participantes2.add(us1);

        Chat grupo2 = mensajeria.crearChatGrupo(
                "Proyecto Messenger", participantes2, us3);

        mensajeria.enviarMensaje(grupo2, us3, "He terminado la busqueda global.");
        mensajeria.enviarMensaje(grupo2, us1, "Hay que probar los filtros.");
        mensajeria.enviarMensaje(grupo2, us2, "Tambien tenemos que probar la ordenacion.");
        mensajeria.enviarMensaje(grupo2, us3, "Hola mundo");
        mensajeria.enviarMensaje(grupo2, us2, "El proyecto de Java va bastante bien.");
        mensajeria.enviarMensaje(grupo2, us1, "Luego hacemos un pull request.");
    }
}