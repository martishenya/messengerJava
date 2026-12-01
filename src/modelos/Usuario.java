package modelos;
import java.time.LocalDateTime;
import java.util.Objects;

public class Usuario {

    private int id;
    private String nombre;
    private String apellido;
    private final String username; //usamos final aqui porque username es nuestro key para map y por eso tendremos la opcion de cambiarla
    private String contrasena;
    private LocalDateTime fechaHoraRegistro;

    public Usuario(int id, String nombre, String apellido, String username, String contrasena) {

        this.id = id; //в идеале айдишник генерировать рандомно, добавить потом
        this.nombre = nombre;
        this.apellido = apellido;
        this.username = username;
        this.contrasena = contrasena;
        fechaHoraRegistro = LocalDateTime.now();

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

    @Override
    public int hashCode() {
        return Objects.hashCode(username);
    }
}
