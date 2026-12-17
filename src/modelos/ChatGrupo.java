package modelos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class ChatGrupo extends Chat{

    private String nombre;
    private Usuario usuarioCreador;
    private HashSet<Usuario> admins;


    public ChatGrupo(int id, String nombre, Usuario usuarioCreador, ArrayList<Usuario> usuarios) {
        super(id);
        this.nombre = nombre;
        this.usuarioCreador = usuarioCreador;
        admins = new HashSet<>();
        admins.add(usuarioCreador);
        anadirParticipante(usuarioCreador);

        anadirParticipantes(usuarios);

    }



    //    garantizamos que no se puede anadir el creador en la lista por las comprobaciones que estan fuera
    public int anadirParticipantes(ArrayList<Usuario> usuarios){

        for(Usuario u : usuarios){

            anadirParticipante(u);

        }

        return 0;

    }

    public String getNombre() {
        return nombre;
    }

    public Usuario getUsuarioCreador() {
        return usuarioCreador;
    }

    public boolean isAdmin(Usuario usuario){

        return admins.contains(usuario);

    }

    public ArrayList<Usuario> getAdmins(){
        return new ArrayList<>(admins);
    }

    public int anadirAdmin(Usuario usuario){

        admins.add(usuario);

        return 0;
    }

    public int eliminarUsuario(Usuario usuario){

        participantes.remove(usuario);
        admins.remove(usuario);

        return 0;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
