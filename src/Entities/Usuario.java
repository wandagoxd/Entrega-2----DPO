package Entities;

public abstract class Usuario {

    protected String id;
    protected String login;
    protected String password;
    protected String nombre;

    public Usuario(String id, String login, String password, String nombre) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.nombre = nombre;
    }

    public boolean validarCredenciales(String login, String password) {
        return this.login.equals(login) && this.password.equals(password);
    }

    public abstract String getTipo();

    public String getId() { return id; }
    public String getLogin() { return login; }
    public String getNombre() { return nombre; }
}