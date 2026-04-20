package Entities;

public class Bebida extends Platillo {

    private boolean esCaliente;
    private boolean esAlcoholica;

    public Bebida(String id, String nombre, double precio, boolean esCaliente, boolean esAlcoholica) {
        super(id, nombre, precio);
        this.esCaliente = esCaliente;
        this.esAlcoholica = esAlcoholica;
    }

    public boolean isEsCaliente() { return esCaliente; }
    public boolean isEsAlcoholica() { return esAlcoholica; }
}
