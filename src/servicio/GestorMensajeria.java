package servicio;

import modelos.*;
import servicio.busqueda.condiciones.Condicion;
import servicio.busqueda.Parser;
import servicio.busqueda.ItemResultadoBusqueda;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class GestorMensajeria {

    private HashMap<String, Usuario> usuarios;
    private ArrayList<Chat> chats;

    public GestorMensajeria() {
        usuarios = new HashMap<>();
        chats = new ArrayList<>();
    }

    //        para ahora casi todos estos codigos de error no sirven en practica pero lo dejamos por seguridad de la lógica
    //        teniendo en cuenta que tenemos las comprobaciones en la parte de menu
    //        asi separamos la logica de ui y logica interna del prorgama
    //        tambien esto sera util si vamos a seguir desarrollando el proyecto ya fuera del curso(lo que queremos hacer)



    //    ------------------------------------ USUARIOS -----------------------------------------



    public int crearUsuario( String nombre, String apellido, String username, String contrasena) {

        int id = 0;

        if (buscarUsuario(username) == null) {

            Usuario usuario = new Usuario(id, nombre, apellido, username, contrasena);
            usuarios.put(username.toLowerCase(Locale.ROOT), usuario); //local root usamos para no tener problemas con dif idiomas

            return 0;

        } else {

            return -1;
//            ERROR: ya existe el username introducido

        }
    }

    public Usuario buscarUsuario(String username){

        return usuarios.get(username.toLowerCase(Locale.ROOT));

    }

    public ArrayList<Usuario> getUsuarios(){
        return new ArrayList<>(usuarios.values());

    }

    public int modificarContrasena(Usuario usuario, String contrasenaNueva, String contrasenaActual){


        if (usuario == null){

            return -2;
//            ERROR: no existe el usuario con el username introducido que hay que modificar

        }

        if(!usuario.getContrasena().equals(contrasenaActual)){

            return -5;
//            ERROR: contrasena introducida no coincide con la contrasena actual

        }

        usuario.setContrasena(contrasenaNueva);

        return 0;

    }

    public int eliminarUsuario(Usuario usuario){

//        Guard Clause
        if (usuario == null){

            return -2;
        }

        Usuario output = usuarios.remove(usuario.getUsername().toLowerCase(Locale.ROOT));


        if( output == null){

            return -2;
            //            ERROR: no existe el usuario con el username introducido que hay que eliminar
        }
        return 0;

    }


    //    ------------------------------------ BLOQEAR USUARIOS -----------------------------------------

    public int bloquearUsuario(Usuario usuarioActivo, Usuario usuarioABloquear){

        if(usuarioActivo.equals(usuarioABloquear)){

            // ERROR: no  puede bloquear a uno mismo
            return -13;
        }


        return usuarioActivo.bloquearUsuario(usuarioABloquear);
    }

    public int desbloquearUsuario(Usuario usuarioActivo, Usuario usuarioADesbloquear){

        return usuarioActivo.desbloquearUsuario(usuarioADesbloquear);

    }

    public boolean existBloqueo(Usuario usuario1, Usuario usuario2){

        //aqui comprobamos en dos direcciones
        return usuario1.isBloqueado(usuario2) ||
                usuario2.isBloqueado(usuario1);
    }

    //    ------------------------------------ CHATS -----------------------------------------

    public int crearChatPrivado(Usuario usuario1, Usuario usuario2){

        if(usuario1.equals(usuario2)){

            return -3;
//            ERROR: no se puede crear chatPrivado con usuarios iguales

        }else if(existeChatPrivado(usuario1, usuario2)){

            return -4;
//            ERROR: el chatPrivado entre usuarios ya existe

        }


        ChatPrivado chatPriv = new ChatPrivado(0, usuario1, usuario2);
        chats.add(chatPriv);

        return 0;

    }

    public Chat crearChatGrupo(String nombre, ArrayList<Usuario> listUsuarios, Usuario usuarioCreador){

        ChatGrupo chatGrupo = new ChatGrupo(0, nombre, usuarioCreador, listUsuarios);
        chats.add(chatGrupo);

        return chatGrupo;
    }

    public int eliminarChat(Chat chat){


        chats.remove(chat);
        return 0;

    }

    // usamos sobrecarga para no tener que modificar el código existente
    public ArrayList<Chat> buscarChatsPorUsuario(Usuario usuario){

        return buscarChatsPorUsuario(usuario, false);
    }


    public ArrayList<Chat> buscarChatsPorUsuario(Usuario usuario, boolean adminGrupo){

        ArrayList<Chat> chatsUsuario = new ArrayList<>();

        for(Chat c : chats){

            if(c.contieneUsuario(usuario)){

                if(adminGrupo && c instanceof ChatGrupo){

                    if(!((ChatGrupo) c).getUsuarioCreador().equals(usuario)){

                        continue;

                    }

                }

                chatsUsuario.add(c);

            }
        }

        return chatsUsuario;

    }

    public ChatPrivado buscarChatPrivado(Usuario usuario1, Usuario usuario2){

        ArrayList<Chat> chatsUsuario = buscarChatsPorUsuario(usuario1);

        for(Chat c : chatsUsuario){

            if(c instanceof ChatPrivado && c.contieneUsuario(usuario2) ){

                return ((ChatPrivado) c);

            }

        }

        return null;
    }

    private boolean existeChatPrivado(Usuario usuario1, Usuario usuario2){

        return buscarChatPrivado(usuario1, usuario2) != null;

    }

    //    ------------------------------------ GRUPOS -----------------------------------------

    public int modificarNombreGrupo(ChatGrupo chat, Usuario usuarioActivo, String nombre){

        if(!chat.contieneUsuario(usuarioActivo)){
            return -11;
        }

        if(nombre.isBlank()){
//            ERROR: el grupo no puede tener el nombre vacio
            return -6;
        }

        chat.setNombre(nombre);
        return 0;
    }

    public int anadirUsuariosGrupo(ChatGrupo chat, Usuario usuarioActivo, ArrayList<Usuario> usuarios){

        if(!chat.contieneUsuario(usuarioActivo)){
            return -11;
        }

        return chat.anadirParticipantes(usuarios);
    }

    public int eliminarUsuarioGrupo(ChatGrupo chat, Usuario usuarioActivo, Usuario usuarioAEliminar){

        if(!chat.isAdmin(usuarioActivo)){
            //ERROR: solo admins del grupo tienen permisos de eliminar participants
            return -8;
        }


        if(chat.getUsuarioCreador().equals(usuarioAEliminar)){
            //ERROR: no se puede eliminar el creador del grupo
            return -9;
        }

        if(chat.isAdmin(usuarioAEliminar) && !chat.getUsuarioCreador().equals(usuarioActivo)){
            // ERROR: solo el creador puede eliminar administradores
            return -10;
        }

        return chat.eliminarUsuario(usuarioAEliminar);
    }

    public int setAdministradores(ChatGrupo chat, Usuario usuarioActivo, Usuario nuevoAdmin){

        if(!chat.getUsuarioCreador().equals(usuarioActivo)){
            //ERROR: solo creador del grupo tiene permisos de set admins
            return -7;
        }

        if(!chat.contieneUsuario(nuevoAdmin)){

            //            ERROR: el usuario para poner a admin no esta en el grupo
            return -12;
        }

        return chat.anadirAdmin(nuevoAdmin);
    }

    //    ------------------------------------ MENSAJES -----------------------------------------

    public int enviarMensaje(Chat chat, Usuario remitente, String texto){

        return enviarMensaje(chat, remitente, texto, null);
    }


    public int enviarMensaje(Chat chat, Usuario remitente, String texto, Mensaje mensajeRespondido){

        if(!chat.contieneUsuario(remitente)){
            return -11;
        }

        if(chat instanceof ChatPrivado){

            Usuario destinatario = ((ChatPrivado) chat).getSegundoParticipante(remitente);

            if(existBloqueo(remitente, destinatario)){
                // ERROR: existe un bloqueo entre los usuarios
                return -14;
            }
        }

        if(texto.isBlank()){
            return -17;
        }

        if(mensajeRespondido != null && !chat.getMensajes().contains(mensajeRespondido)){
            return -15;
        }


        Mensaje mensaje = new Mensaje(0, texto, remitente);

        mensaje.setMensajeRespondido(mensajeRespondido);

        chat.anadirMensaje(mensaje);

        return 0;

    }

    public int editarMensaje(Usuario usuarioActivo, Mensaje mensaje, String nuevoTexto){

        if(!mensaje.getRemitente().equals(usuarioActivo)){
            return -16;
        }

        if(nuevoTexto.isBlank()){
            return -17;
        }

        return mensaje.editarTexto(nuevoTexto);
    }

    public int eliminarMensaje(Chat chat, Usuario usuarioActivo, Mensaje mensaje){

        if(!mensaje.getRemitente().equals(usuarioActivo)){
            return -16;
        }

        return chat.eliminarMensaje(mensaje);
    }

    //para busqueda global
    public ArrayList<ItemResultadoBusqueda> buscarMensajes(String rawLine, Usuario usuario){

        ArrayList<Chat> chats = buscarChatsPorUsuario(usuario);

        ArrayList<ItemResultadoBusqueda> mensajesChatsFiltrados = new ArrayList<>();

        Condicion condicion = Parser.parser(rawLine);

        for (Chat c: chats){

            for (Mensaje m: c.getMensajes()){

                if(condicion.apply(m)){

                    ItemResultadoBusqueda resBusqueda = new ItemResultadoBusqueda(c, m);

                    mensajesChatsFiltrados.add(resBusqueda);

                }

            }

        }

        return mensajesChatsFiltrados;
    }
}
