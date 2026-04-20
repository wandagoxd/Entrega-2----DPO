package Entities;

public class Cliente extends Usuario {

    private String mesaId;
    private int puntosFidelidad;

    public Cliente(String id, String login, String password, String nombre) {
        super(id, login, password, nombre);
        this.mesaId = null;
        this.puntosFidelidad = 0;
    }

    @Override
    public String getTipo() { return "CLIENTE"; }

    public String getMesaId() { return mesaId; }
    public void setMesaId(String mesaId) { this.mesaId = mesaId; }
    public int getPuntosFidelidad() { return puntosFidelidad; }
    public void acumularPuntos(double totalVenta) { puntosFidelidad += (int)(totalVenta * 0.01); }
}
