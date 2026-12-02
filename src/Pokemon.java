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

                    calcularDebilidades(Constantes.tiposPokemon, Constantes.efectividadesPokemon);

                    break;
                case 2:


                    break;
                case 3:


                    break;
                case 4:


                    break;
                case 5:
                    System.out.println("Apagando programa");

                    break;

            }
        } while (iChoice != 5);
    }

    public static void calcularDebilidades(String[] tiposPokemon, double[][] efectividadesPokemon) {
        for (int iPosFila = 0; iPosFila < efectividadesPokemon.length; iPosFila++) {
            for (int iPosColumna = 0; iPosColumna < efectividadesPokemon[iPosFila].length; iPosColumna++) {

            }
        }
    }
}
