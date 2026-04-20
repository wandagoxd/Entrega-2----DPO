package Entities;

public abstract class Empleado extends Usuario {

    private boolean enTurno;
    private String codigoDescuento;

    public Empleado(String id, String login, String password, String nombre, String codigoDescuento) {
        super(id, login, password, nombre);
        this.codigoDescuento = codigoDescuento;
        this.enTurno = false;
    }

    public boolean isEnTurno() { return enTurno; }
    public void setEnTurno(boolean enTurno) { this.enTurno = enTurno; }
    public String getCodigoDescuento() { return codigoDescuento; }
}
