package vista;

import modelos.*;
import servicio.GestorMensajeria;
import servicio.Sesion;
import servicio.busqueda.ItemResultadoBusqueda;
import servicio.busqueda.TipoBusqueda;
import servicio.busqueda.TipoOrden;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

//AQUI IMPLEMENTAMOS TODOS LOS METODOS RELACIONADOS CON CHATS

public class MenuChat {

    private Scanner sc;
    private GestorMensajeria mensajeria;
    private Sesion sesion;

    public MenuChat(Scanner sc, GestorMensajeria mensajeria, Sesion sesion) {
        this.sc = sc;
        this.mensajeria = mensajeria;
        this.sesion = sesion;
    }


    //    ------------------------------------ LOS METODOS CENTRALES DE CREAR/NAVEGAR -----------------------------------------

    public void crearChatPrivado(){

        int check;
        int opcUsuario;
        Usuario usuario;
        ArrayList<Usuario> listaUsuarios = mensajeria.getUsuarios();

        listaUsuarios.remove(sesion.getUsuarioActivo());

//        limpiarConsola();
        System.out.println("Elige la persona con quien quieres empezar a chatear y introduce el numero correspondiente:");

        if(listaUsuarios.isEmpty()){
            System.out.println("No hay usuarios en el sistema");
            return;
        }

        mostrarListaUsuarios(listaUsuarios);

        do{

            opcUsuario = sc.nextInt();
            sc.nextLine();

            if(opcUsuario < 1 || opcUsuario > listaUsuarios.size()){

                System.out.println("El valor introducido no es valido, elige otra vez! ");

            }else {

                usuario = listaUsuarios.get(opcUsuario - 1);
                check = mensajeria.crearChatPrivado(sesion.getUsuarioActivo(), usuario);
                break;
            }

        }while(true);


        Chat chat = mensajeria.buscarChatPrivado(sesion.getUsuarioActivo(), usuario);
        if(check == -4){
            System.out.println("Ya tienes el chat con esta persona, te trasladamos al chat..");
//                pararProg();
            abrirChat(chat);
            return;
        }

        abrirChat(chat);

    }


    public void crearChatGrupo(){

        String nombre;

        int i = 1;

        int opcUsuario;

        Usuario usuarioActivo = sesion.getUsuarioActivo();

//        ArrayList<Usuario> usuariosAAnadir  = new ArrayList<>();
        ArrayList<Usuario> usuariosDisponibles = mensajeria.getUsuarios();

        usuariosDisponibles.remove(usuarioActivo);

        if(usuariosDisponibles.isEmpty()){
            System.out.println("No hay usuarios disponibles para crear un grupo");
            return;
        }

        System.out.println("Introduce el nombre para el grupo nuevo:");
        nombre = sc.nextLine();

        if(nombre.isBlank()){
            System.out.println("El nombre del grupo no puede estar vacio");
            return;
        }

        ArrayList<Usuario> usuariosAAnadir = selectUsuarios(usuariosDisponibles);

        if(usuariosAAnadir.isEmpty()){
            return;
        }

        Chat chat = mensajeria.crearChatGrupo(nombre, usuariosAAnadir, usuarioActivo);
        abrirChat(chat);
    }


    public void misChats(){

        int opc;
        Usuario usuarioActual = sesion.getUsuarioActivo();
        ArrayList<Chat> chatsUsuario = mensajeria.buscarChatsPorUsuario(usuarioActual);

        if(chatsUsuario.isEmpty()){

            System.out.println("Todavia no tienes ningun chat ");
//            pararProg();
            return;

        }

//        limpiarConsola();
        System.out.println("Elige un chat/grupo para seguir chateando: ");
        mostrarListaChats(chatsUsuario);

        do{

            opc = sc.nextInt();
            sc.nextLine();

            if(opc < 1 || opc > chatsUsuario.size()){

                System.out.println("El valor introducido no es valido, elige otra vez! ");


            }else{

                break;
            }

        }while(true);

        Chat chatActual = chatsUsuario.get(opc -1);

        abrirChat(chatActual);
    }

    private void abrirChat(Chat chat){

        int opc;

        while(true){
//            limpiarConsola();


            mostrarListaMensajes(chat);

            System.out.println("Elige la accion:");
            System.out.println("1. Enviar mensaje");

            if(chat instanceof ChatGrupo){

                System.out.println("2. Ajustes del grupo");

            }else{

                Usuario usuarioActivo = sesion.getUsuarioActivo();


                Usuario otroUsuario = ((ChatPrivado) chat).getSegundoParticipante(usuarioActivo);

                if(usuarioActivo.isBloqueado(otroUsuario)){

                    System.out.println("2. Desbloquear usuario");

                }else{


                    System.out.println("2. Bloquear usuario");
                }
            }

            System.out.println("3. Editar mensaje");
            System.out.println("4. Eliminar mensaje");
            System.out.println("5. Responder a mensaje");

            System.out.println("0. Volver");
//        luego aqui anadimos editar/borrar/etc..

            opc = sc.nextInt();
            sc.nextLine();

            switch(opc){

                case 1:
//                    limpiarConsola();
                    mostrarListaMensajes(chat);
                    enviarMensaje(chat);
                    break;

                case 2:
                    if(chat instanceof ChatGrupo){

                        ajustesGrupo((ChatGrupo) chat);

                    }else{

                        gestBloqueo((ChatPrivado) chat);
                    }

                    break;

                case 3:

                    editarMensaje(chat);
                    break;

                case 4:

                    eliminarMensaje(chat);
                    break;


                case 5:

                    responderMensaje(chat);
                    break;
                case 0:

                    return;
                default:
                    System.out.println("El valor introducido no es valido, prueba otra vez!");



//                    pararProg();

                    break;

            }
        }
    }

    //    ------------------------------------ AJUSTES DE GRUPO -----------------------------------------

    private void ajustesGrupo(ChatGrupo chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        int opc;

        do{

            System.out.printf("===== AJUSTES DEL GRUPO: %s =====%n", chat.getNombre());

            System.out.println("1. Añadir usuarios");

            if(chat.isAdmin(usuarioActivo)){
                System.out.println("2. Eliminar usuarios");
            }

            System.out.println("3. Modificar el nombre del grupo");

            if(chat.getUsuarioCreador().equals(usuarioActivo)){
                System.out.println("4. Nombrar administrador");
            }

            System.out.println("0. Volver");

            opc = sc.nextInt();
            sc.nextLine();

            switch(opc){

                case 1:

                    anadirUsuariosGrupo(chat);
                    break;

                case 2:

                    if(chat.isAdmin(usuarioActivo)){
                        eliminarUsuariosGrupo(chat);
                    }else{
                        System.out.println("No tienes permisos");
                    }

                    break;

                case 3:

                    modificarNombreGrupo(chat);

                    break;

                case 4:

                    if(chat.getUsuarioCreador().equals(usuarioActivo)){
                        setAdministradores(chat);
                    }else{
                        System.out.println("No tienes permisos");
                    }

                    break;

                case 0:

                    return;

                default:

                    System.out.println("El valor introducido no es valido, prueba otra vez!");
                    break;
            }

        }while(true);
    }

    private void modificarNombreGrupo(ChatGrupo chat){

        System.out.printf("Nombre actual: %s%n", chat.getNombre());
        System.out.println("Introduce nuevo nombre para el grupo:");

        String nombre = sc.nextLine();

        int check = mensajeria.modificarNombreGrupo(chat, sesion.getUsuarioActivo(), nombre);

        if(check != 0){
            System.out.println("Error con la modificacion");
        }
    }

    private void anadirUsuariosGrupo(ChatGrupo chat){

        ArrayList<Usuario> usuariosDisponibles = mensajeria.getUsuarios();

        usuariosDisponibles.removeAll(chat.getParticipantes());

        if(usuariosDisponibles.isEmpty()){
            System.out.println("No hay usuarios disponibles para añadir");
            return;
        }

        ArrayList<Usuario> usuariosAAnadir = selectUsuarios(usuariosDisponibles);

        if(usuariosAAnadir.isEmpty()){
            return;
        }

        int check = mensajeria.anadirUsuariosGrupo(chat, sesion.getUsuarioActivo(), usuariosAAnadir);

        if(check == 0){
            System.out.println("Usuarios añadidos correctamente");
        }else{
            System.out.println("No se han podido añadir los usuarios");
        }
    }

    private void eliminarUsuariosGrupo(ChatGrupo chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        ArrayList<Usuario> usuariosDisponibles = chat.getParticipantes();

        if(chat.getUsuarioCreador().equals(usuarioActivo)){

            usuariosDisponibles.remove(usuarioActivo);

        }else{

            usuariosDisponibles.removeAll(chat.getAdmins());
        }

        if(usuariosDisponibles.isEmpty()){
            System.out.println("No hay usuarios disponibles para eliminar");
            return;
        }

        System.out.println("Selecciona los usuarios que quieres eliminar:");

        ArrayList<Usuario> usuariosAEliminar = selectUsuarios(usuariosDisponibles);

        for(Usuario u : usuariosAEliminar){

            int check = mensajeria.eliminarUsuarioGrupo(chat, usuarioActivo, u);

            if(check != 0){
                System.out.printf("Error de eliminar al usuario %s%n", u.getUsername());
            }
        }
    }

    private void setAdministradores(ChatGrupo chat){

        ArrayList<Usuario> adminsPotenc = chat.getParticipantes();

        adminsPotenc.removeAll(chat.getAdmins());

        if(adminsPotenc.isEmpty()){
            System.out.println("No hay usuarios disponibles para convertirlos en administradores");
            return;
        }

        System.out.println("Elige nuevo administrador/-es:");

        ArrayList<Usuario> nuevosAdmins = selectUsuarios(adminsPotenc);

        for(Usuario u : nuevosAdmins){

            int check = mensajeria.setAdministradores(chat, sesion.getUsuarioActivo(), u);

            if(check != 0){
                System.out.printf("Error de nombrar administrador a %s%n", u.getUsername());
            }
        }
    }

    //    ------------------------------------ BLOCK USUARIO -----------------------------------------

    private void gestBloqueo(ChatPrivado chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        Usuario otroUsuario = chat.getSegundoParticipante(usuarioActivo);

        if(usuarioActivo.isBloqueado(otroUsuario)){

            int check = mensajeria.desbloquearUsuario(usuarioActivo, otroUsuario);

            if(check == 0){
                System.out.println("Usuario desbloqueado!");
            }


        }else{

            int check = mensajeria.bloquearUsuario(usuarioActivo, otroUsuario);


            if(check == 0){
                System.out.println("Usuario bloqueado!");
            }
        }
    }

    //    ------------------------------------ GESTIONAR MENSAJES -----------------------------------------

    private void enviarMensaje(Chat chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        String textMensaje;
        System.out.println("Escribe tu nuevo mensaje:");

        textMensaje = sc.nextLine();

        int check = mensajeria.enviarMensaje(chat, usuarioActivo, textMensaje);

        if(check == -14){
            System.out.println("Hay bloqeo entre usuarios");
        }else if(check != 0){
            System.out.println("Error del envio");
        }

    }

    private void editarMensaje(Chat chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        ArrayList<Mensaje> misMensajes = buscarMensajesUsuarioAct(chat);

        Mensaje mensaje = selectMensaje(chat, misMensajes);

        if(mensaje == null){
            return;
        }

        System.out.printf("Texto actual: %s%n", mensaje.getTexto());

        System.out.println("Introduce el nuevo texto:");

        String nuevoTexto = sc.nextLine();

        int check = mensajeria.editarMensaje(usuarioActivo, mensaje, nuevoTexto);

        if(check == 0){
            System.out.println("Mensaje editado correctamente");
        }else{
            System.out.println("No se ha podido editar el mensaje");
        }
    }

    private void eliminarMensaje(Chat chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        ArrayList<Mensaje> misMensajes = buscarMensajesUsuarioAct(chat);

        Mensaje mensaje = selectMensaje(chat, misMensajes);

        if(mensaje == null){
            return;
        }

        System.out.printf("Eliminar el mensaje \"%s\"? [y/n]%n", mensaje.getTexto());

        char opc = sc.next().charAt(0);
        sc.nextLine();

        if(opc != 'y'){
            return;
        }

        int check = mensajeria.eliminarMensaje(chat, usuarioActivo, mensaje);

        if(check == 0){
            System.out.println("Mensaje eliminado correctamente");
        }else{
            System.out.println("No se ha podido eliminar el mensaje");
        }
    }

    private void responderMensaje(Chat chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        Mensaje mensajeRespondido = selectMensaje(chat, chat.getMensajes());

        if(mensajeRespondido == null){
            return;
        }

        System.out.printf("Respondiendo a: %s [%s]%n",
                mensajeRespondido.getTexto(),
                mensajeRespondido.getRemitente().getUsername());

        System.out.println("Escribe tu respuesta:");

        String texto = sc.nextLine();

        int check = mensajeria.enviarMensaje(chat, usuarioActivo, texto, mensajeRespondido);

        if(check == -14){
            System.out.println("Hay un bloqueo entre los usuarios");
        }else if(check != 0){
            System.out.println("No se ha podido enviar la respuesta");
        }
    }

    //    ------------------------------------ BUSCAR/ORDENAR MENSAKES -----------------------------------------

    public void buscarMensajesMenu(){

        Usuario usuarioActual = sesion.getUsuarioActivo();

        ArrayList<Chat> chatsUsuario = mensajeria.buscarChatsPorUsuario(usuarioActual);

        ArrayList<ItemResultadoBusqueda> mensajesFiltrados;

        String rawLine;

        if(chatsUsuario.isEmpty()){

            System.out.println("Todavia no tienes ningun chat ");
//            pararProg();
            return;
        }

        int opc;

        do{

            System.out.println("Elige la opcion:");
            System.out.println("1. La busqueda avanzada");
            System.out.println("2. La busqueda simplificada");
            System.out.println("0. Volver ");

            opc = sc.nextInt();
            sc.nextLine();

            switch(opc){

                case 1:
                    System.out.println("""

                        ===== BÚSQUEDA AVANZADA =====
                
                        Introduce uno o varios filtros de búsqueda:
                
                          username:usuario       Buscar mensajes de un usuario.
                          texto:palabra          Buscar mensajes que contengan un texto.
                          fecha:AAAA-MM-DD       Buscar mensajes de una fecha concreta.
                
                        Instrucciones:
                          - Separa los filtros mediante espacios.
                          - Si el texto contiene espacios, escríbelo entre comillas dobles.
                          - Puedes combinar varios filtros en una misma búsqueda.
                          - Los mensajes deben cumplir todos los filtros indicados.
                
                        Ejemplos:
                          username:carla
                          texto:"Hola mundo"
                          fecha:2026-12-05
                          username:carla texto:"Hola mundo"
                          username:carla texto:examen fecha:2026-12-05
                
                        =============================
                        """);

                    System.out.println("Introduce la búsqueda: ");


                    rawLine = sc.nextLine();

                    mensajesFiltrados = mensajeria.buscarMensajes(rawLine, usuarioActual);

                    if(mensajesFiltrados.isEmpty()){

                        System.out.println("No se han encontrado resultados :(");

                        break;

                    }

                    resultadosBusquedaMenu(mensajesFiltrados);
                    break;
                case 2:
                    busquedaSimplificada();
                    break;

                case 0:

                    return;

                default:

                    System.out.println("El valor introducido no es valido, prueba otra vez!");

                    break;
            }

        }while(true);

    }

    private void busquedaSimplificada(){

        int opc;

        Usuario usuarioActual = sesion.getUsuarioActivo();

        ArrayList<ItemResultadoBusqueda> mensajesFiltrados;

        String rawLine = "";

        System.out.println("===== BUSQUEDA SIMPLIFICADA =====");
        System.out.println("Elige la condicion que quieres anadir(la cantidad de condiciones no esta limitada)");

        do{
            System.out.printf("Filtros actuales: %s%n", rawLine);

            System.out.println("1. Por username");
            System.out.println("2. Por texto");
            System.out.println("3. Por fecha");
            if(!rawLine.isEmpty()){
                System.out.println("4. Buscar ");
                System.out.println("5. Limpiar los filtros introducidos ");
            }


            System.out.println("0. Volver");

            opc = sc.nextInt();
            sc.nextLine();

            switch (opc){

                case 1:

                    System.out.println("Introduce el username:");

                    rawLine += "username:";
                    rawLine += sc.nextLine();
                    rawLine += " ";
                    break;

                case 2:

                    System.out.println("Introduce el texto:");

                    rawLine += "texto:\"";
                    rawLine += sc.nextLine();
                    rawLine += "\" ";
                    break;

                case 3:

                    System.out.println("Introduce la fecha[AAAA-MM-DD]:");

                    rawLine += "fecha:";
                    rawLine += sc.nextLine();
                    rawLine += " ";

                    break;

                case 4:

                    if(rawLine.isEmpty()){

                        System.out.println("Todavia no has introducido ninguna condicion :(");
                        break;
                    }

                    mensajesFiltrados = mensajeria.buscarMensajes(rawLine, usuarioActual);

                    if(mensajesFiltrados.isEmpty()){

                        System.out.println("No se han encontrado resultados :(");

                        break;
                    }

                    resultadosBusquedaMenu(mensajesFiltrados);
                    break;

                case 5:

                    rawLine = "";
                    System.out.println("Se han eliminado todos los filtros");

                    break;

                case 0:

                    return;

                default:

                    System.out.println("El valor introducido no es valido, prueba otra vez!");

                    break;
            }

        }while(true);

    }

    private void resultadosBusquedaMenu(ArrayList<ItemResultadoBusqueda> mensajesFiltrados){

        int opc;

        TipoOrden tipoOrdenAct = TipoOrden.USERNAME;

        do{
            System.out.printf("===== RESULTADOS DE BÚSQUEDA (%d resultado/-s ) =====%n", mensajesFiltrados.size());

            ordenarResultadosBusqueda(mensajesFiltrados, tipoOrdenAct);
            mostrarResultadoBusqueda(mensajesFiltrados);

            System.out.println("====================================================");

            System.out.printf("[1-%d] Abrir el chat del mensaje encontrado%n", mensajesFiltrados.size());
            System.out.printf("-1. Ordenar por username(alfabeticamente)%c%n", (tipoOrdenAct == TipoOrden.USERNAME) ? '*' : ' ');
            System.out.printf("-2. Ordenar por texto(alfabeticamente)%c%n", (tipoOrdenAct == TipoOrden.TEXTO) ? '*' : ' ');
            System.out.printf("-3. Ordenar por fecha%c%n", (tipoOrdenAct == TipoOrden.FECHA) ? '*' : ' ');
            System.out.println(" 0. Volver");

            opc = sc.nextInt();
            sc.nextLine();

            switch(opc){

                case -1:
                    tipoOrdenAct = TipoOrden.USERNAME;
                    break;
                case -2:
                    tipoOrdenAct = TipoOrden.TEXTO;
                    break;
                case -3:
                    tipoOrdenAct = TipoOrden.FECHA;
                    break;
                case 0:

                    return;

                default:
                    if(opc <= mensajesFiltrados.size() && opc > -3){

                        abrirChat(mensajesFiltrados.get(opc - 1).getChatDeBusqueda());

                    }else{

                        System.out.println("El valor introducido no es valido, prueba otra vez!");

                        break;

                    }

            }



        }while(true);


    }

    //    aqui tenemos void porque ordenamos la lista original y todos los cambios se quedan
    private void ordenarResultadosBusqueda(ArrayList<ItemResultadoBusqueda> mensajesAOrdenar, TipoOrden tipoOrden){

        mensajesAOrdenar.sort(tipoOrden.getComparator());

    }

    private void mostrarResultadoBusqueda(ArrayList<ItemResultadoBusqueda> resultadosBusqueda){

        Usuario usuarioActual = sesion.getUsuarioActivo();

        int i = 0;

        for(ItemResultadoBusqueda item : resultadosBusqueda){

            i++;

            Chat chatAct = item.getChatDeBusqueda();
            Mensaje mensajeAct = item.getMensajeDeBusqueda();
            LocalDateTime fechaHoraAct = mensajeAct.getFechaHora();

            if(chatAct instanceof ChatPrivado){

                Usuario otroParticipante = ((ChatPrivado) chatAct).getSegundoParticipante(usuarioActual);

                System.out.printf("%d. Chat con %s (%s %s)%n", i, otroParticipante.getUsername(), otroParticipante.getNombre(), otroParticipante.getApellido());

            }else if(chatAct instanceof ChatGrupo){

                String nombreGrupo = ((ChatGrupo) chatAct).getNombre();

                System.out.printf("%d. Grupo %s%n", i, nombreGrupo);

            }

            System.out.printf("De: %s || %d/%d/%d %02d:%02d%n", mensajeAct.getRemitente().getUsername(),fechaHoraAct.getDayOfMonth(),fechaHoraAct.getMonthValue(),fechaHoraAct.getYear(), fechaHoraAct.getHour(), fechaHoraAct.getMinute()  );
            System.out.printf("\"%s\"%n%n", mensajeAct.getTexto());

        }

    }


    //    ------------------------------------ ADDICIONALES -----------------------------------------

    private ArrayList<Usuario> selectUsuarios(ArrayList<Usuario> usuariosDisponibles){

        ArrayList<Usuario> usuariosAAnadir = new ArrayList<>();

        int i = 1;
        int opcUsuario;

        while(!usuariosDisponibles.isEmpty()){

            System.out.printf("Selecciona el usuario num: %d%n", i);
            mostrarListaUsuarios(usuariosDisponibles);
            System.out.println("0. Volver");

            opcUsuario = sc.nextInt();
            sc.nextLine();

            if(opcUsuario == 0){
                break;
            }

            if(opcUsuario < 1 || opcUsuario > usuariosDisponibles.size()){

                System.out.println("El valor introducido no es valido, elige otra vez!");

            }else{

                Usuario usuario = usuariosDisponibles.remove(opcUsuario - 1);
                usuariosAAnadir.add(usuario);

                i++;

                if(usuariosDisponibles.isEmpty()){

                    System.out.println("No hay mas usuarios disponibles");
                    break;
                }

                System.out.println("Seguir seleccionando?[y/n]");

                char opc = sc.next().charAt(0);
                sc.nextLine();

                if(opc != 'y'){
                    break;
                }
            }
        }

        return usuariosAAnadir;
    }

    private Mensaje selectMensaje(Chat chat, ArrayList<Mensaje> mensajesDisponibles){

        if(mensajesDisponibles.isEmpty()){
            System.out.println("No hay mensajes disponibles");
            return null;
        }

        int opc;

        mostrarListaMensajes(chat, mensajesDisponibles);

        System.out.println("Selecciona el mensaje:");
        System.out.println("0. Volver");

        do{

            opc = sc.nextInt();
            sc.nextLine();

            if(opc == 0){
                return null;
            }

            if(opc < 1 || opc > mensajesDisponibles.size()){

                System.out.println("El valor introducido no es valido");

            }else{

                return mensajesDisponibles.get(opc - 1);
            }

        }while(true);
    }

    private ArrayList<Mensaje> buscarMensajesUsuarioAct(Chat chat){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        ArrayList<Mensaje> misMensajes = new ArrayList<>();

        for(Mensaje m : chat.getMensajes()){

            if(m.getRemitente().equals(usuarioActivo)){
                misMensajes.add(m);
            }
        }

        return misMensajes;
    }

    //    ------------------------------------ TODOS DE MOSTRAR(UNA LISTA DE ALGO) -----------------------------------------


    private void mostrarListaUsuarios(ArrayList<Usuario> usuarios){
//        ArrayList<Usuario> usuarios = mensajeria.getUsuarios();
        Usuario usuarioActivo = sesion.getUsuarioActivo();


        int i = 0;

        for(Usuario u : usuarios){

            i++;
            System.out.printf("%d. %s (%s %s)%n", i, u.getUsername(), u.getNombre(), u.getApellido());

        }

    }

    public void mostrarListaChats(ArrayList<Chat> chatsUsuario){

        Usuario usuarioActual = sesion.getUsuarioActivo();

        int i = 0;

        for(Chat c : chatsUsuario){

            i++;

            if(c instanceof ChatPrivado){

                Usuario otroParticipante = ((ChatPrivado) c).getSegundoParticipante(usuarioActual);

                System.out.printf("%d. %s (%s %s)%n", i, otroParticipante.getUsername(), otroParticipante.getNombre(), otroParticipante.getApellido());

            }else if(c instanceof ChatGrupo){

                String nombreGrupo = ((ChatGrupo) c).getNombre();

                System.out.printf("%d. %s%n", i, nombreGrupo);

            }
        }

    }

    //sobrecarga
    private void mostrarListaMensajes(Chat chat){

        mostrarListaMensajes(chat, chat.getMensajes());
    }

    private void mostrarListaMensajes(Chat chat, ArrayList<Mensaje> mensajes){

        Usuario usuarioActivo = sesion.getUsuarioActivo();

        ArrayList<Mensaje> todosMensajes = chat.getMensajes();

        int i = 1;

        System.out.println("----------------");

        for(Mensaje m : mensajes){

            String remitente;

            if(m.getRemitente().equals(usuarioActivo)){
                remitente = "yo";
            }else{
                remitente = m.getRemitente().getUsername();
            }

            if(m.isRespuesta()){

                Mensaje mensajeRespondido = m.getMensajeRespondido();

                if(todosMensajes.contains(mensajeRespondido)){

                    System.out.printf("    > %s [%s]%n",
                            mensajeRespondido.getTexto(),
                            mensajeRespondido.getRemitente().getUsername());

                }else{

                    System.out.println("    > Mensaje eliminado");
                }
            }



            System.out.printf("(%d). %s [%s]", i, m.getTexto(), remitente);

            if(m.isEditado()){
                System.out.print(" (editado)");
            }

            System.out.println();

            i++;
        }

        System.out.println("----------------");
    }

}
