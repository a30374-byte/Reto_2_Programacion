import java.util.Scanner;

public class Pokemon {

    private static final Scanner teclado = new Scanner(System.in);
    
    public static class Constantes {//Constantes con los tipos y sus relaciones de efectividad

        public static final String[] TIPOS = {
                "ACERO", "AGUA", "BICHO", "DRAGON", "ELECTRICO", "FANTASMA",
                "FUEGO", "HADA", "HIELO", "LUCHA", "NORMAL", "PLANTA",
                "PSIQUICO", "ROCA", "SINIESTRO", "TIERRA", "VENENO", "VOLADOR"
        };
        
        public static final int[][] TABLA_TIPOS = {//1 = neutro, 2 = muy eficaz, 5 = poco eficaz, 0 = no afecta
                {5,5,1,1,5,1,5,2,2,1,1,1,1,2,1,1,1,1},
                {1,5,1,5,1,1,2,1,1,1,1,5,1,2,1,2,1,1},
                {5,1,1,1,1,5,5,5,1,5,1,2,2,1,2,1,5,5},
                {5,1,1,2,1,1,1,0,1,1,1,1,1,1,1,1,1,1},
                {1,2,1,5,5,1,1,1,1,1,1,5,1,1,1,0,1,2},
                {1,1,1,1,1,2,1,1,1,1,0,1,2,1,5,1,1,1},
                {2,5,2,5,1,1,5,1,2,1,1,2,1,5,1,1,1,1},
                {5,1,1,2,1,1,5,1,1,2,1,1,1,1,2,1,5,1},
                {5,5,1,2,1,1,5,1,5,1,1,2,1,1,1,2,1,2},
                {2,1,5,1,1,0,1,5,2,1,2,1,5,2,2,1,5,5},
                {5,1,1,1,1,0,1,1,1,1,1,1,1,5,1,1,1,1},
                {5,2,5,5,1,1,5,1,1,1,1,5,1,2,1,2,5,5},
                {5,1,1,1,1,1,1,1,1,2,1,1,5,1,0,1,2,1},
                {5,1,2,1,1,1,2,1,2,5,1,1,1,1,1,5,1,2},
                {1,1,1,1,1,2,1,5,1,5,1,1,2,1,5,1,1,1},
                {2,1,5,1,2,1,2,1,1,1,1,5,1,2,1,1,2,0},
                {0,1,1,1,1,5,1,2,1,1,1,2,1,5,1,5,5,1},
                {1,1,2,1,5,1,1,1,1,2,1,2,1,5,1,1,1,1}
        };
    }

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = solicitarEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> mostrarDebilidades();
                case 2 -> mostrarEficacesContra();
                case 3 -> mostrarDanioGeneral();
                case 4 -> mostrarInformacionCombate();
                case 5 -> System.out.println("Adios, nos vemos pronto");
                default -> System.out.println("Opción no válida. Inténtalo de nuevo.");
            }

            System.out.println();

        } while (opcion != 5);
    }

    private static void mostrarMenu() {

        System.out.println("1. Mostrar debilidades (1 o 2 tipos defensores)");
        System.out.println("2. Mostrar a quién hace daño eficaz (1 tipo atacante)");
        System.out.println("3. Mostrar daño de un tipo contra todos");
        System.out.println("4. Enfrentamiento directo (Atacante vs Defensor/es)");
        System.out.println("5. Salir");
    }
    
    private static void mostrarDebilidades() {//opcion 1: muestra las debilidades de uno o dos tipos

        int cantidad = solicitarEntero("¿Cuántos tipos tiene el Pokémon defensor? (1 o 2): ");

        if (cantidad != 1 && cantidad != 2) {
            System.out.println("Cantidad incorrecta.");
            return;
        }

        mostrarTiposDisponibles();

        int tipoDef1 = buscarTipo("Introduce el tipo del Pokémon: ");
        if (tipoDef1 == -1) return;

        int tipoDef2 = -1;

        if (cantidad == 2) {
            tipoDef2 = buscarTipo("Introduce el segundo tipo del Pokémon: ");
            if (tipoDef2 == -1) return;
        }

        System.out.println("\nDebilidades de " + Constantes.TIPOS[tipoDef1]
                + (cantidad == 2 ? " / " + Constantes.TIPOS[tipoDef2] : "") + ":");

        for (int atacante = 0; atacante < Constantes.TIPOS.length; atacante++) {

            double multiplicador = cantidad == 1
                    ? mapearValor(Constantes.TABLA_TIPOS[atacante][tipoDef1])
                    : obtenerMultiplicadorCombinado(atacante, tipoDef1, tipoDef2);

            if (multiplicador > 1) {
                System.out.println("- " + Constantes.TIPOS[atacante]
                        + " : x" + (int) multiplicador);
            }
        }
    }
    
    private static void mostrarEficacesContra() {//opcion 2: muestra los tipos contra los que un ataque es muy eficaz

        mostrarTiposDisponibles();

        int tipoAtacante = buscarTipo("Introduce el tipo del ataque: ");
        if (tipoAtacante == -1) return;

        System.out.println("\nEl tipo " + Constantes.TIPOS[tipoAtacante]
                + " es MUY EFICAZ contra:");

        mostrarRelacionesTipo(tipoAtacante, true);
    }
    
    private static void mostrarDanioGeneral() {//opcion 3: muestra la efectividad de un tipo contra todos los demás

        mostrarTiposDisponibles();

        int tipoAtacante = buscarTipo("Introduce el tipo del ataque: ");
        if (tipoAtacante == -1) return;

        System.out.println("\nDaño del tipo " + Constantes.TIPOS[tipoAtacante]
                + " contra todos los tipos:");

        mostrarRelacionesTipo(tipoAtacante, false);
    }
    
    private static void mostrarRelacionesTipo(int atacante, boolean soloEficaces) {// OPCIONES 2 y 3: reutiliza el recorrido de la tabla de efectividades

        for (int defensor = 0; defensor < Constantes.TIPOS.length; defensor++) {

            int valor = Constantes.TABLA_TIPOS[atacante][defensor];

            if (!soloEficaces) {
                System.out.println(Constantes.TIPOS[defensor] + " : "
                        + interpretarValorTabla(valor));
            } else if (valor == 2) {
                System.out.println("- " + Constantes.TIPOS[defensor]);
            }
        }
    }

    private static void mostrarInformacionCombate() {//opcion 4: calcula el resultado de un enfrentamiento directo

        mostrarTiposDisponibles();

        int tipoAtacante = buscarTipo("Introduce el tipo del atacante: ");
        if (tipoAtacante == -1) return;

        int cantidad = solicitarEntero("¿El oponente tiene 1 o 2 tipos? (1 o 2): ");

        if (cantidad != 1 && cantidad != 2) {
            System.out.println("Cantidad incorrecta.");
            return;
        }

        int tipoDef1 = buscarTipo("Introduce el primer tipo del oponente: ");
        if (tipoDef1 == -1) return;

        double multiplicador;

        if (cantidad == 1) {
            multiplicador = mapearValor(
                    Constantes.TABLA_TIPOS[tipoAtacante][tipoDef1]);
        } else {
            int tipoDef2 = buscarTipo("Introduce el segundo tipo del oponente: ");
            if (tipoDef2 == -1) return;

            multiplicador = obtenerMultiplicadorCombinado(
                    tipoAtacante, tipoDef1, tipoDef2);
        }

        System.out.println("Resultado del ataque: "
                + interpretarMultiplicador(multiplicador));
    }
    
    private static void mostrarTiposDisponibles() {//muestra todos los tipos disponibles

        System.out.print("Tipos disponibles: ");

        for (String tipo : Constantes.TIPOS) {
            System.out.print(tipo + " ");
        }

        System.out.println();
    }
    
    private static int buscarTipo(String mensaje) {//busca el tipo introducido y devuelve su posición en el array

        System.out.print(mensaje);
        String entrada = teclado.next().toUpperCase();

        for (int i = 0; i < Constantes.TIPOS.length; i++) {
            if (Constantes.TIPOS[i].equals(entrada)) {
                return i;
            }
        }

        System.out.println("El tipo introducido no existe.");
        return -1;
    }

    private static double mapearValor(int valorTabla) {//convierte los valores de la tabla en multiplicadores

        return switch (valorTabla) {
            case 5 -> 0.5;
            case 2 -> 2.0;
            case 0 -> 0.0;
            default -> 1.0;
        };
    }
    
    private static double obtenerMultiplicadorCombinado(//multiplica las efectividades cuando el defensor tiene dos tipos
            int atacante, int def1, int def2) {

        return mapearValor(Constantes.TABLA_TIPOS[atacante][def1])
                * mapearValor(Constantes.TABLA_TIPOS[atacante][def2]);
    }
    
    private static String interpretarMultiplicador(double multiplicador) {//traduce el multiplicador del combate a un resultado comprensible

        if (multiplicador == 0) return "NO AFECTA";
        if (multiplicador < 1) return "NO MUY EFICAZ";
        if (multiplicador == 1) return "NEUTRO";

        return "MUY EFICAZ (x" + (int) multiplicador + ")";
    }

    private static String interpretarValorTabla(int valor) {//interpreta directamente los valores de la tabla original

        return switch (valor) {
            case 1 -> "NEUTRO";
            case 0 -> "NO AFECTA";
            case 2 -> "MUY EFICAZ";
            case 5 -> "NO MUY EFICAZ";
            default -> "DESCONOCIDO";
        };
    }
    
    private static int solicitarEntero(String mensaje) {//solicita un número y repite la petición si la entrada no es válida

        System.out.print(mensaje);

        while (!teclado.hasNextInt()) {
            System.out.print("Por favor, introduce un número válido: ");
            teclado.next();
        }

        return teclado.nextInt();
    }
}
