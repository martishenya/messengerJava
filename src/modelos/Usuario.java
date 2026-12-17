package modelos;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;

public class Usuario {

    private int id;
    private String nombre;
    private String apellido;
    private final String username; //usamos final aqui porque username es nuestro key para map y por eso tendremos la opcion de cambiarla
    private String contrasena;
    private LocalDateTime fechaHoraRegistro;
    private HashSet<Usuario> usuariosBloqueados;

    public Usuario(int id, String nombre, String apellido, String username, String contrasena) {

        this.id = id; //в идеале айдишник генерировать рандомно, добавить потом
        this.nombre = nombre;
        this.apellido = apellido;
        this.username = username;
        this.contrasena = contrasena;
        fechaHoraRegistro = LocalDateTime.now();
        usuariosBloqueados = new HashSet<>();

    }

    public String getUsername() {
        return username;
    }

    public String getNombre() {
        return nombre;
    }


    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getApellido() {
        return apellido;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(username, usuario.username);
    }

    public int bloquearUsuario(Usuario usuario){

        usuariosBloqueados.add(usuario);

        return 0;
    }

    public int desbloquearUsuario(Usuario usuario){

        usuariosBloqueados.remove(usuario);

        return 0;
    }

    public boolean isBloqueado(Usuario usuario){

        return usuariosBloqueados.contains(usuario);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(username);
    }
}
