package Entities;

public class Juego {

    public enum Categoria { CARTAS, TABLERO, ACCION }

    private String id;
    private String nombre;
    private Categoria categoria;
    private int minJugadores;
    private int maxJugadores;
    private boolean aptaMenores5;
    private boolean soloAdultos;
    private boolean esDificil;
    private boolean disponible;

    public Juego(String id, String nombre, Categoria categoria, int minJugadores, int maxJugadores,
                 boolean aptaMenores5, boolean soloAdultos, boolean esDificil) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.minJugadores = minJugadores;
        this.maxJugadores = maxJugadores;
        this.aptaMenores5 = aptaMenores5;
        this.soloAdultos = soloAdultos;
        this.esDificil = esDificil;
        this.disponible = true;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public int getMinJugadores() { return minJugadores; }
    public int getMaxJugadores() { return maxJugadores; }
    public boolean isAptaMenores5() { return aptaMenores5; }
    public boolean isSoloAdultos() { return soloAdultos; }
    public boolean isEsDificil() { return esDificil; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " (" + categoria + ")"
               + (esDificil ? " *DIFICIL*" : "")
               + " | Jugadores: " + minJugadores + "-" + maxJugadores
               + " | Disponible: " + disponible;
    }
}
