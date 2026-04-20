package Entities;

import java.util.ArrayList;
import java.util.List;

public class Mesero extends Empleado {

    private List<String> juegosDominados;

    public Mesero(String id, String login, String password, String nombre, String codigoDescuento) {
        super(id, login, password, nombre, codigoDescuento);
        this.juegosDominados = new ArrayList<>();
    }

    public void agregarJuegoDominado(String juegoId) { juegosDominados.add(juegoId); }

    public boolean conoceJuego(String juegoId) { return juegosDominados.contains(juegoId); }

    @Override
    public String getTipo() { return "MESERO"; }

    public List<String> getJuegosDominados() { return juegosDominados; }
}
