package Entities;

public class Cocinero extends Empleado {

    public Cocinero(String id, String login, String password, String nombre, String codigoDescuento) {
        super(id, login, password, nombre, codigoDescuento);
    }

    @Override
    public String getTipo() { return "COCINERO"; }
}
