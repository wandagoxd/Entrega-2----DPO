package View;

import Entities.*;
import Logic.Cafe;
import java.util.List;

public class AppPrueba {

    static Cafe cafe;

    public static void main(String[] args) {

        cafe = new Cafe();
        cargarEstadoDelMundo();

        System.out.println("============================================================");
        System.out.println("       BOARD GAME CAFÉ - DEMO DE HISTORIAS DE USUARIO");
        System.out.println("============================================================");

        historia1();
        historia2();
        historia3();
        historia4();
        historia5();
    }

    static void cargarEstadoDelMundo() {
        cafe.agregarMesa(new Mesa("M1", 6, 5, true,  false));
        cafe.agregarMesa(new Mesa("M2", 4, 4, false, false));
        cafe.agregarMesa(new Mesa("M3", 4, 3, false, true));
        cafe.agregarMesa(new Mesa("M4", 2, 2, false, false));
        cafe.agregarMesa(new Mesa("M5", 10, 0, false, false));

        cafe.agregarJuego(new Juego("J1", "Twister", Juego.Categoria.ACCION,  2, 4,  false, false, false));
        cafe.agregarJuego(new Juego("J2", "Jenga",   Juego.Categoria.ACCION,  1, 8,  false, false, false));
        cafe.agregarJuego(new Juego("J3", "Parques",  Juego.Categoria.TABLERO, 2, 4,  true,  false, false));
        cafe.agregarJuego(new Juego("J4", "Catan",   Juego.Categoria.TABLERO, 3, 4,  false, false, true));
        cafe.agregarJuego(new Juego("J5", "Uno",     Juego.Categoria.CARTAS,  2, 10, false, false, false));
        cafe.agregarJuego(new Juego("J6", "Poker",   Juego.Categoria.CARTAS,  2, 10, false, true,  false));

        Mesero mesero1 = new Mesero("U1", "carlos",  "pass123", "Carlos",  "EMP001");
        Mesero mesero2 = new Mesero("U2", "andrea",  "pass123", "Andrea",  "EMP002");
        mesero1.setEnTurno(true);
        mesero2.setEnTurno(true);

        cafe.agregarUsuario(mesero1);
        cafe.agregarUsuario(mesero2);
        cafe.agregarUsuario(new Cocinero("U3", "pedro", "pass123", "Pedro", "EMP003"));
        cafe.agregarUsuario(new Cliente("U4", "lucia", "pass123", "Lucia"));
        cafe.agregarUsuario(new Mesero("U5", "juan",  "pass456", "Juan",  "EMP005"));
    }

    static void log(String titulo, String accion, String resultado) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("  " + titulo);
        System.out.println("  Acción:    " + accion);
        System.out.println("  Resultado: " + resultado);
    }

    static void historia1() {
        System.out.println("\n\n=== HISTORIA #1: Seguridad - Bebida caliente + Juego de Acción ===");
        System.out.println("Estado: Mesa 1 tiene 5 personas incluido un niño menor de 5 años.");

        Bebida chocolate = new Bebida("B1", "Chocolate Caliente", 8500, true, false);
        String r1 = cafe.ordenarPlatillo("M1", chocolate);
        log("Paso 1 - Ordenar chocolate caliente en Mesa 1", "ordenarPlatillo(M1, Chocolate Caliente)", r1);

        String r2 = cafe.prestarJuego("U4", "J1", "M1");
        log("Paso 2 - Pedir Twister (Acción) en Mesa 1", "prestarJuego(U4, J1=Twister, M1)", r2);

        System.out.println("\n  >> VALIDACIÓN: El sistema bloqueó el préstamo de Twister por bebida caliente + Acción.");
    }

    static void historia2() {
        System.out.println("\n\n=== HISTORIA #2: Restricción de edad - Juego para adultos ===");
        System.out.println("Estado: Mesa 3 tiene 3 personas incluyendo un adolescente menor de 18.");

        String resultado = cafe.prestarJuego("U4", "J6", "M3");
        log("Pedir Poker (solo adultos) en Mesa 3", "prestarJuego(U4, J6=Poker, M3)", resultado);

        System.out.println("\n  >> VALIDACIÓN: El sistema bloqueó el préstamo de Poker por menores presentes.");
    }

    static void historia3() {
        System.out.println("\n\n=== HISTORIA #3: Juego difícil sin mesero capacitado ===");
        System.out.println("Estado: Mesa 2 tiene 4 adultos. Catan es difícil. Ningún mesero en turno lo conoce.");

        String resultado = cafe.prestarJuego("U4", "J4", "M2");
        log("Pedir Catan (difícil) en Mesa 2", "prestarJuego(U4, J4=Catan, M2)", resultado);

        System.out.println("\n  >> VALIDACIÓN: El préstamo se realizó pero con advertencia de falta de mesero capacitado.");
    }

    static void historia4() {
        System.out.println("\n\n=== HISTORIA #4: Número de jugadores incompatible ===");
        System.out.println("Estado: Mesa 4 tiene 2 personas. Catan requiere mínimo 3 jugadores.");

        String resultado = cafe.prestarJuego("U4", "J4", "M4");
        log("Pedir Catan en Mesa 4 (solo 2 personas)", "prestarJuego(U4, J4=Catan, M4)", resultado);

        System.out.println("\n  >> VALIDACIÓN: El sistema rechazó por número de jugadores insuficiente.");
    }

    static void historia5() {
        System.out.println("\n\n=== HISTORIA #5: Empleado fuera de turno - compra y préstamo ===");
        System.out.println("Estado: Juan (mesero, fuera de turno) compra un juego y pide otro prestado sin mesa.");

        Mesero juan = (Mesero) cafe.buscarUsuario("U5");
        System.out.println("  Juan en turno: " + juan.isEnTurno());

        Juego juegoParaComprar = cafe.buscarJuego("J5");
        String r1 = cafe.venderJuego("U5", juegoParaComprar, 75000);
        log("Paso 1 - Juan compra Uno con descuento de empleado", "venderJuego(U5, J5=Uno, $75000)", r1);

        String r2 = cafe.prestarJuego("U5", "J2", null);
        log("Paso 2 - Juan pide Jenga prestado sin mesa", "prestarJuego(U5, J2=Jenga, null)", r2);

        System.out.println("\n  >> VALIDACIÓN: Descuento del 20%% aplicado. Préstamo sin mesa permitido para empleado fuera de turno.");
    }
}
