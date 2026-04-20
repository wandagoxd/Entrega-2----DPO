package Entities;

import java.util.ArrayList;
import java.util.List;

public class Mesa {

    private String id;
    private int capacidad;
    private int numPersonas;
    private boolean hayNinos;
    private boolean hayJovenes;
    private List<Juego> juegosPrestados;
    private List<Platillo> pedidos;

    public Mesa(String id, int capacidad, int numPersonas, boolean hayNinos, boolean hayJovenes) {
        this.id = id;
        this.capacidad = capacidad;
        this.numPersonas = numPersonas;
        this.hayNinos = hayNinos;
        this.hayJovenes = hayJovenes;
        this.juegosPrestados = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public boolean tieneBebidaCaliente() {
        for (Platillo p : pedidos) {
            if (p instanceof Bebida && ((Bebida) p).isEsCaliente()) return true;
        }
        return false;
    }

    public void agregarPedido(Platillo p) { pedidos.add(p); }

    public void agregarJuego(Juego j) { juegosPrestados.add(j); }

    public String getId() { return id; }
    public int getCapacidad() { return capacidad; }
    public int getNumPersonas() { return numPersonas; }
    public boolean isHayNinos() { return hayNinos; }
    public boolean isHayJovenes() { return hayJovenes; }
    public List<Juego> getJuegosPrestados() { return juegosPrestados; }
    public List<Platillo> getPedidos() { return pedidos; }

    @Override
    public String toString() {
        return "Mesa " + id + " | Personas: " + numPersonas + "/" + capacidad
               + " | Niños: " + hayNinos + " | Jóvenes: " + hayJovenes
               + " | Juegos: " + juegosPrestados.size();
    }
}
