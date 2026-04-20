package Logic;

import Entities.*;
import java.util.ArrayList;
import java.util.List;

public class Cafe {

    private List<Juego> inventario;
    private List<Mesa> mesas;
    private List<Usuario> usuarios;

    public Cafe() {
        inventario = new ArrayList<>();
        mesas = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    public void agregarJuego(Juego j) { inventario.add(j); }
    public void agregarMesa(Mesa m) { mesas.add(m); }
    public void agregarUsuario(Usuario u) { usuarios.add(u); }

    public Mesa buscarMesa(String id) {
        for (Mesa m : mesas) if (m.getId().equals(id)) return m;
        return null;
    }

    public Juego buscarJuego(String id) {
        for (Juego j : inventario) if (j.getId().equals(id)) return j;
        return null;
    }

    public Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) if (u.getId().equals(id)) return u;
        return null;
    }

    public String ordenarPlatillo(String mesaId, Platillo platillo) {
        Mesa mesa = buscarMesa(mesaId);
        if (mesa == null) return "ERROR: Mesa no encontrada.";
        mesa.agregarPedido(platillo);
        return "OK: " + platillo.getNombre() + " agregado a mesa " + mesaId;
    }

    public String prestarJuego(String usuarioId, String juegoId, String mesaId) {
        Juego juego = buscarJuego(juegoId);
        if (juego == null) return "ERROR: Juego no existe.";
        if (!juego.isDisponible()) return "CATALOGO: " + juego.getNombre() + " está en el catálogo pero NO disponible ahora.";

        Usuario usuario = buscarUsuario(usuarioId);
        if (usuario == null) return "ERROR: Usuario no encontrado.";

        if (usuario instanceof Empleado) {
            Empleado emp = (Empleado) usuario;
            if (emp.isEnTurno()) return "BLOQUEADO: El empleado está en turno.";
        }

        if (mesaId != null) {
            Mesa mesa = buscarMesa(mesaId);
            if (mesa == null) return "ERROR: Mesa no encontrada.";

            if (mesa.getJuegosPrestados().size() >= 2)
                return "BLOQUEADO: La mesa ya tiene 2 juegos prestados.";

            if (mesa.isHayNinos() && !juego.isAptaMenores5())
                return "BLOQUEADO: Juego no apto para menores de 5 años presentes en la mesa.";

            if ((mesa.isHayNinos() || mesa.isHayJovenes()) && juego.isSoloAdultos())
                return "BLOQUEADO: Juego exclusivo para adultos, hay menores en la mesa.";

            if (mesa.getNumPersonas() < juego.getMinJugadores() || mesa.getNumPersonas() > juego.getMaxJugadores())
                return "BLOQUEADO: Número de personas (" + mesa.getNumPersonas()
                       + ") no compatible con rango de jugadores [" + juego.getMinJugadores()
                       + "-" + juego.getMaxJugadores() + "].";

            if (juego.getCategoria() == Juego.Categoria.ACCION && mesa.tieneBebidaCaliente())
                return "BLOQUEADO: No se puede prestar juego de Acción en mesa con bebida caliente.";

            mesa.agregarJuego(juego);
        }

        juego.setDisponible(false);

        String advertencia = "";
        if (juego.isEsDificil()) {
            boolean hayMeseroCapacitado = false;
            for (Usuario u : usuarios) {
                if (u instanceof Mesero && ((Mesero) u).conoceJuego(juegoId) && ((Empleado) u).isEnTurno()) {
                    hayMeseroCapacitado = true;
                    break;
                }
            }
            if (!hayMeseroCapacitado)
                advertencia = "\nADVERTENCIA: Ningún mesero en turno conoce este juego. Puede que no logren entenderlo.";
        }

        return "OK: Juego '" + juego.getNombre() + "' prestado." + advertencia;
    }

    public String venderJuego(String usuarioId, Juego juego, double precio) {
        Usuario usuario = buscarUsuario(usuarioId);
        if (usuario == null) return "ERROR: Usuario no encontrado.";

        double subtotal = precio;
        double descuento = 0;

        if (usuario instanceof Empleado) {
            descuento = subtotal * 0.20;
        }

        double base = subtotal - descuento;
        double iva = base * 0.19;
        double total = base + iva;

        if (usuario instanceof Cliente) {
            ((Cliente) usuario).acumularPuntos(total);
        }

        return "Venta registrada para " + usuario.getNombre() + ".\n"
             + "  Subtotal: $" + String.format("%.2f", subtotal)
             + " | Descuento: $" + String.format("%.2f", descuento)
             + " | IVA (19%%): $" + String.format("%.2f", iva)
             + " | TOTAL: $" + String.format("%.2f", total);
    }

    public List<Juego> getInventario() { return inventario; }
    public List<Mesa> getMesas() { return mesas; }
    public List<Usuario> getUsuarios() { return usuarios; }
}
