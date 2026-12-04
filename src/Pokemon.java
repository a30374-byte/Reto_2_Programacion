import Constantes.Constantes;

import java.util.Scanner;

public class Pokemon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int iChoice;
        int iWeaknessChoice;

        /*
            El primer do while comprueba que la opción sea distinta de 5, que es la condición para terminar el
            programa.
            El segundo do while comprueba que hayamos introducido una opción entre 1 y 5, ya que son las únicas
            opciones permitidas.
         */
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

            /*
                Este switch se encarga de llevarnos hacia la función que hayamos solicitado con el iChoice.
                Las opciones iChoice 1 y 4 tienen otro switch dentro que lleva a una función distinta según
                si el usuario desea comprobar un pokemon con 1 o 2 tipos.
             */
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

    /**
     * Esta función calcula las debilidades de un único tipo
     * @param sc pasamos el Scanner sc para poder insertar el tipo que el usuario nos ha pasado por teclado
     * @param tiposPokemon pasamos el string con todos los tipos de pokemon para poder correlar el tipo
     *                     introducido con su posición en el array, esto se usará con la siguiente matriz
     * @param efectividadesPokemon esta matriz contiene todos los tipos con la efectividad que tiene sobre
     *                             los demás (y el mismo) tipo(s). Es, básicamente, la tabla de tipos de
     *                             pokemon. La recorremos para sacar, con la posición que hemos sacado
     *                             anteriormente, la debilidad del tipo elegido.
     */
    public static void calcularDebilidadesSingle(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon) {
        String strType;
        int iType = 0;

        // Este do while se repite hasta que pongamos un tipo existente
        do {
            System.out.println("¿Qué tipo quieres mirar? (Mayúsculas y con tildes)");
            strType = sc.next();

        } while (comprobarTipoExiste(strType));

        // Guardamos el índice del tipo que el usuario ha introducido, recorriendo el array de tiposPokemon.
        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType.equals(tiposPokemon[i])) {
                iType = i;
            }
        }

        /* Ahora recorremos el array de efectividadesPokemon, situandonos en la fila de nuestro tipo y sacando el
           tipo al que es debil nuestro pokemon si la efectividad sobre nuestro pokemon es 2, es decir, super
           eficaz (es decir débil).
         */
        System.out.println("Sus debilidades son:");
        for (int i = 0; i < efectividadesPokemon.length; i++) {
            if (efectividadesPokemon[i][iType] == 2) {
                System.out.printf("%s%n", tiposPokemon[i]);
            }
        }

        System.out.println();
    }

    /**
     * Esta función calcula las debilidades de dos tipos
     * @param sc pasamos el Scanner sc para poder insertar el tipo que el usuario nos ha pasado por teclado
     * @param tiposPokemon pasamos el string con todos los tipos de pokemon para poder correlar el tipo
     *                     introducido con su posición en el array, esto se usará con la siguiente matriz
     * @param efectividadesPokemon esta matriz contiene todos los tipos con la efectividad que tiene sobre
     *                             los demás (y el mismo) tipo(s). Es, básicamente, la tabla de tipos de
     *                             pokemon. La recorremos para sacar, con la posición que hemos sacado
     *                             anteriormente, la debilidad del tipo elegido.
     */
    public static void calcularDebilidadesDouble(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon) {
        String strType1;
        String strType2;
        int iType1 = 0;
        int iType2 = 0;

        // Este do while se repite hasta que pongamos un tipo existente
        do {
            System.out.println("Introduce el primer tipo (Mayúsculas y con tildes)");
            strType1 = sc.next();

        } while (comprobarTipoExiste(strType1));

        // Recorremos tiposPokemon para guardar el primer tipo en su índice
        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType1.equals(tiposPokemon[i])) {
                iType1 = i;
            }
        }

        do {
            System.out.println("Introduce el segundo tipo (Mayúsculas y con tildes)");
            strType2 = sc.next();

        } while (comprobarTipoExiste(strType2));

        // Guardamos el segundo tipo en su indice
        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType2.equals(tiposPokemon[i])) {
                iType2 = i;
            }
        }

        /*
        Calculamos sus debilidades en base al primer tipo, si es igual a dos comprobamos que teniendo el segundo
        tipo en cuenta, siga siendo mayor que 1 (es decir, debil a ese tipo). Entonces, comprobamos qué tan eficaz
        es, y lo mencionamos.
        Con el segundo tipo usamos la misma lógica, pero también nos aseguramos de que no estemos repitiendo una
        debilidad que ya esté en el primer tipo.
         */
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

    /**
     *
     * @param sc pasamos el scanner para poder preguntar el tipo y guardarlo mediante lo que nos pase el usuario
     *           por teclado
     * @param tiposPokemon traemos el String de tiposPokemon para poder sacar el índice del tipo que nos han
     *                     preguntado, usando la siguiente matriz
     * @param efectividadesPokemon ponemos nuestro indice obtenido con tiposPokemon para encontrar la posición de
     *                             nuestro tipo en la matriz efectividadesPokemon
     */
    public static void calcularSuperEficaz(Scanner sc, String[] tiposPokemon, double[][] efectividadesPokemon) {
        String strType;
        int iType = 0;

        do {
            System.out.println("Qué tipo quieres mirar? (Mayúsculas y con tildes)");
            strType = sc.next();

        } while (comprobarTipoExiste(strType));

        // Guardamos el índice del tipo que el usuario ha introducido, recorriendo el array de tiposPokemon.
        for (int i = 0; i < tiposPokemon.length; i++) {
            if (strType.equals(tiposPokemon[i])) {
                iType = i;
            }
        }

        /* Ahora recorremos el array de efectividadesPokemon, situandonos en la fila de nuestro tipo y sacando
        los tipos contra los que somos super eficaces
         */
        System.out.println("Es super eficaz contra:");
        for (int i = 0; i < efectividadesPokemon.length; i++) {
            if (efectividadesPokemon[iType][i] == 2) {
                System.out.printf("%s%n", tiposPokemon[i]);
            }
        }

        System.out.println();
    }

    /**
     *
     * @param sc pasamos el scanner para poder preguntar el tipo y guardarlo mediante lo que nos pase el usuario
     *           por teclado
     * @param tiposPokemon pasamos el String tiposPokemon para sacar el indice de nuestro tipo
     * @param efectividadesPokemon usamos efectividadesPokemon para guardar la eficacia en nuestro indice
     *                             mientras recorremos el array
     * @param MENSAJES_EFICACIAS pasamos este string para sacar los mensajes asignados a cada eficacia
     */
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

    /**
     *
     * @param sc pasamos el scanner para poder preguntar el tipo y guardarlo mediante lo que nos pase el usuario
     *           por teclado
     * @param tiposPokemon pasamos los tipos para sacar los dos índices otra vez
     * @param efectividadesPokemon usamos efectividadesPokemon para guardar la eficacia en nuestro indice
     *                             que corresponda al ataque vs atacado.
     * @param MENSAJES_EFICACIAS pasamos este string para sacar los mensajes asignados a cada eficacia
     */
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

    /**
     *
     * @param sc pasamos el scanner para poder preguntar el tipo y guardarlo mediante lo que nos pase el usuario
     *           por teclado
     * @param tiposPokemon pasamos los tipos para sacar los dos índices otra vez
     * @param efectividadesPokemon usamos efectividadesPokemon para guardar la eficacia en nuestro indice
     *                             que corresponda al ataque vs atacado.
     * @param MENSAJES_EFICACIAS pasamos este string para sacar los mensajes asignados a cada eficacia
     */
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

    /**
     *
     * @param strType el tipo introducido por scanner, lo comparamos con todos los tipos para asegurarnos
     *                de que el tipo introducido es realmente un tipo que existe
     * @return  devolvemos un booleano, true si existe, false si no. Esto lo pasamos en un do while, así
     *          nos aseguramos de que se repita el bucle hasta que esta función devuelva true.
     */
    public static boolean comprobarTipoExiste(String strType) {
        return !strType.equals("AGUA") && !strType.equals("ACERO") && !strType.equals("BICHO") &&
                !strType.equals("DRAGÓN") && !strType.equals("ELÉCTRICO") && !strType.equals("FANTASMA") &&
                !strType.equals("FUEGO") && !strType.equals("HADA") && !strType.equals("HIELO") &&
                !strType.equals("LUCHA") && !strType.equals("NORMAL") && !strType.equals("PLANTA") &&
                !strType.equals("PSÍQUICO") && !strType.equals("ROCA") && !strType.equals("SINIESTRO") &&
                !strType.equals("TIERRA") && !strType.equals("VENENO") && !strType.equals("VOLADOR");
    }
}
