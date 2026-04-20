package Entities;

public class Administrador extends Usuario {

    public Administrador(String id, String login, String password, String nombre) {
        super(id, login, password, nombre);
    }

    @Override
    public String getTipo() { return "ADMIN"; }
}
