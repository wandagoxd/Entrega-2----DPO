package Entities;

import java.util.List;

public class Pasteleria extends Platillo {

    private List<String> alergenos;

    public Pasteleria(String id, String nombre, double precio, List<String> alergenos) {
        super(id, nombre, precio);
        this.alergenos = alergenos;
    }

    public List<String> getAlergenos() { return alergenos; }

    public boolean tieneAlergenos() { return alergenos != null && !alergenos.isEmpty(); }
}
