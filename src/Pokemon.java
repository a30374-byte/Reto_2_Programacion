import Constantes.Constantes;

import java.util.Scanner;

public class Pokemon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iChoice;
        int iWeaknessChoice;

        do {
            do {
                System.out.println("TABLA DE TIPOS - POKEMON");
                System.out.println("1 - Mostrar Debilidades");
                System.out.println("2 - Mostrar Tipos Eficaces");
                System.out.println("3 - Mostrar Tabla Para 1 Tipo");
                System.out.println("4 - Mostrar Ataque vs Atacado");
                System.out.println("5 - Salir");
                iChoice = sc.nextInt();

                if (iChoice < 1 || iChoice > 5) {
                    System.out.println("Opción incorrecta");
                    System.out.println();
                }
            } while (iChoice < 1 || iChoice > 5);

            System.out.println();

            switch (iChoice) {
                case 1:
                    do {
                        System.out.println("¿Tu pokemon tiene 1 o 2 tipos?");
                        iWeaknessChoice = sc.nextInt();

                        if (iWeaknessChoice < 1 || iWeaknessChoice > 2) {
                            System.out.printf("No existe un pokemon con %d tipos %n%n", iWeaknessChoice);
                        }
                    } while (iWeaknessChoice < 1  || iWeaknessChoice > 2);

                    switch (iWeaknessChoice) {
                        case 1:
                            calcularDebilidadesSingle(sc, Constantes.tiposPokemon, Constantes.efectividadesPokemon);

                            break;
                        case 2:
                            calcularDebilidadesDouble(sc, Constantes.tiposPokemon, Constantes.efectividadesPokemon);

                            break;
                    }
                    break;
                case 2:
                    calcularSuperEficaz(sc, Constantes.tiposPokemon, Constantes.efectividadesPokemon);

                    break;
                case 3:
                    mostrarTabla(sc, Constantes.tiposPokemon, Constantes.efectividadesPokemon,
                            Constantes.MENSAJES_EFICACIAS);

                    break;
                case 4:
                    do {
                        System.out.println("¿El pokemon atacado tiene 1 o 2 tipos?");
                        iWeaknessChoice = sc.nextInt();

                        if (iWeaknessChoice < 1 || iWeaknessChoice > 2) {
                            System.out.printf("No existe un pokemon con %d tipos %n%n", iWeaknessChoice);
                        }
                    } while (iWeaknessChoice < 1  || iWeaknessChoice > 2);

                    switch (iWeaknessChoice) {
                        case 1:
                            calcularAtacadoSingle(sc, Constantes.tiposPokemon, Constantes.efectividadesPokemon,
                                    Constantes.MENSAJES_EFICACIAS);

                            break;
                        case 2:
                            calcularAtacadoDouble(sc, Constantes.tiposPokemon, Constantes.efectividadesPokemon,
                                    Constantes.MENSAJES_EFICACIAS);

                            break;
                    }

                    break;
                case 5:
                    System.out.println("Apagando programa");

                    break;

            }
        } while (iChoice != 5);
    }

    public static void calcularDebilidadesSingle(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon) {
        String strType;
        int iType = 0;

        do {
            System.out.println("¿Qué tipo quieres mirar? (Mayúsculas y con tildes)");
            strType = sc.next();

        } while (comprobarTipoExiste(strType));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType.equals(tiposPokemon[i])) {
                iType = i;
            }
        }

        System.out.println("Sus debilidades son:");
        for (int i = 0; i < efectividadesPokemon.length; i++) {
            if (efectividadesPokemon[i][iType] == 2) {
                System.out.printf("%s%n", tiposPokemon[i]);
            }
        }

        System.out.println();
    }

    public static void calcularDebilidadesDouble(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon) {
        String strType1;
        String strType2;
        int iType1 = 0;
        int iType2 = 0;

        do {
            System.out.println("Introduce el primer tipo (Mayúsculas y con tildes)");
            strType1 = sc.next();

        } while (comprobarTipoExiste(strType1));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType1.equals(tiposPokemon[i])) {
                iType1 = i;
            }
        }

        do {
            System.out.println("Introduce el segundo tipo (Mayúsculas y con tildes)");
            strType2 = sc.next();

        } while (comprobarTipoExiste(strType2));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType2.equals(tiposPokemon[i])) {
                iType2 = i;
            }
        }

        System.out.println("Sus debilidades son:");
        for (int i = 0; i < efectividadesPokemon.length; i++) {
            if (efectividadesPokemon[i][iType1] == 2) {
                if (efectividadesPokemon[i][iType2] * efectividadesPokemon[i][iType1] > 1) {
                    double efectividadesPokemonCalc = efectividadesPokemon[i][iType2] * efectividadesPokemon[i][iType1];

                    System.out.printf("%s: x%d%n", tiposPokemon[i], (int) efectividadesPokemonCalc);
                }
            }

            if (efectividadesPokemon[i][iType2] == 2) {
                if ((efectividadesPokemon[i][iType2] != efectividadesPokemon[i][iType1])
                        && efectividadesPokemon[i][iType2] * efectividadesPokemon[i][iType1] > 1) {
                    double efectividadesPokemonCalc2 = efectividadesPokemon[i][iType2] * efectividadesPokemon[i][iType1];

                    System.out.printf("%s: x%d%n", tiposPokemon[i], (int) efectividadesPokemonCalc2);
                }
            }
        }

        System.out.println();
    }

    public static void calcularSuperEficaz(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon) {
        String strType;
        int iType = 0;

        do {
            System.out.println("Qué tipo quieres mirar? (Mayúsculas y con tildes)");
            strType = sc.next();

        } while (comprobarTipoExiste(strType));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType.equals(tiposPokemon[i])) {
                iType = i;
            }
        }

        System.out.println("Es super eficaz contra:");
        for (int i = 0; i < efectividadesPokemon.length; i++) {
            if (efectividadesPokemon[iType][i] == 2) {
                System.out.printf("%s%n", tiposPokemon[i]);
            }
        }

        System.out.println();
    }

    public static void mostrarTabla(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon,
                                    String[] MENSAJES_EFICACIAS) {
        String strType;
        int iType = 0;
        double dEficacia;

        do {
            System.out.println("¿Qué tipo quieres mirar? (Mayúsculas y con tildes)");
            strType = sc.next();

        } while (comprobarTipoExiste(strType));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType.equals(tiposPokemon[i])) {
                iType = i;
            }
        }

        System.out.println("Su tabla de efectividades es:");
        for (int i = 0; i < efectividadesPokemon.length; i++) {
            dEficacia = efectividadesPokemon[iType][i];

            if (dEficacia == Constantes.EFICACIA_NA) {
                dEficacia = Constantes.INDICE_NA;
            }
            if (dEficacia == Constantes.EFICACIA_NME) {
                dEficacia = Constantes.INDICE_NME;
            }
            if (dEficacia == Constantes.EFICACIA_NEUTRO) {
                dEficacia = Constantes.INDICE_NEUTRO;
            }
            if (dEficacia == Constantes.EFICACIA_EME) {
                dEficacia = Constantes.INDICE_EME;
            }

            System.out.printf("%s: %s%n", tiposPokemon[i], MENSAJES_EFICACIAS[(int) dEficacia]);
        }

        System.out.println();
    }

    public static void calcularAtacadoSingle(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon,
                                             String[] MENSAJES_EFICACIAS) {
        String strTypeMove;
        String strType;
        int iTypeMove = 0;
        int iType = 0;
        double dEficacia;

        do {
            System.out.println("¿De qué tipo es el movimiento atacante? (Mayúsculas y con tildes)");
            strTypeMove = sc.next();

        } while (comprobarTipoExiste(strTypeMove));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strTypeMove.equals(tiposPokemon[i])) {
                iTypeMove = i;
            }
        }

        do {
            System.out.println("¿De qué tipo es tu pokemon? (Mayúsculas y con tildes)");
            strType = sc.next();

        } while (comprobarTipoExiste(strType));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType.equals(tiposPokemon[i])) {
                iType = i;
            }
        }

        dEficacia = efectividadesPokemon[iTypeMove][iType];

        if (dEficacia == Constantes.EFICACIA_NA) {
            dEficacia = Constantes.INDICE_NA;
        }
        if (dEficacia == Constantes.EFICACIA_NME) {
            dEficacia = Constantes.INDICE_NME;
        }
        if (dEficacia == Constantes.EFICACIA_NEUTRO) {
            dEficacia = Constantes.INDICE_NEUTRO;
        }
        if (dEficacia == Constantes.EFICACIA_EME) {
            dEficacia = Constantes.INDICE_EME;
        }

        System.out.printf("El ataque %s %s contra el pokemon de tipo %s%n", strTypeMove,
                MENSAJES_EFICACIAS[(int) dEficacia], strType);

        System.out.println();
    }

    public static void calcularAtacadoDouble(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon,
                                             String[] MENSAJES_EFICACIAS) {
        String strTypeMove;
        String strType1;
        String strType2;
        int iTypeMove = 0;
        int iType1 = 0;
        int iType2 = 0;
        double dEficacia;

        do {
            System.out.println("¿De qué tipo es el movimiento atacante? (Mayúsculas y con tildes)");
            strTypeMove = sc.next();

        } while (comprobarTipoExiste(strTypeMove));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strTypeMove.equals(tiposPokemon[i])) {
                iTypeMove = i;
            }
        }

        do {
            System.out.println("¿Cual es el primer tipo de tu pokemon? (Mayúsculas y con tildes)");
            strType1 = sc.next();

        } while (comprobarTipoExiste(strType1));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType1.equals(tiposPokemon[i])) {
                iType1 = i;
            }
        }

        do {
            System.out.println("¿Cual es el segundo tipo de tu pokemon? (Mayúsculas y con tildes)");
            strType2 = sc.next();

        } while (comprobarTipoExiste(strType2));

        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType2.equals(tiposPokemon[i])) {
                iType2 = i;
            }
        }

        dEficacia = efectividadesPokemon[iTypeMove][iType1] * efectividadesPokemon[iTypeMove][iType2];

        if (dEficacia == Constantes.EFICACIA_NA) {
            dEficacia = Constantes.INDICE_NA;
        }
        if (dEficacia == Constantes.EFICACIA_DNE) {
            dEficacia = Constantes.INDICE_DNE;
        }
        if (dEficacia == Constantes.EFICACIA_NME) {
            dEficacia = Constantes.INDICE_NME;
        }
        if (dEficacia == Constantes.EFICACIA_NEUTRO) {
            dEficacia = Constantes.INDICE_NEUTRO;
        }
        if (dEficacia == Constantes.EFICACIA_EME) {
            dEficacia = Constantes.INDICE_EME;
        }
        if (dEficacia == Constantes.EFICACIA_DE) {
            dEficacia = Constantes.INDICE_DE;
        }

        System.out.printf("El ataque %s %s contra el pokemon de tipo %s %s%n", strTypeMove,
                MENSAJES_EFICACIAS[(int) dEficacia], strType1, strType2);

        System.out.println();
    }

    public static boolean comprobarTipoExiste(String strType) {
        return !strType.equals("AGUA") && !strType.equals("ACERO") && !strType.equals("BICHO") &&
                !strType.equals("DRAGÓN") && !strType.equals("ELÉCTRICO") && !strType.equals("FANTASMA") &&
                !strType.equals("FUEGO") && !strType.equals("HADA") && !strType.equals("HIELO") &&
                !strType.equals("LUCHA") && !strType.equals("NORMAL") && !strType.equals("PLANTA") &&
                !strType.equals("PSÍQUICO") && !strType.equals("ROCA") && !strType.equals("SINIESTRO") &&
                !strType.equals("TIERRA") && !strType.equals("VENENO") && !strType.equals("VOLADOR");
    }
}
