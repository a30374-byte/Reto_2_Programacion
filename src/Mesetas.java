import java.util.Random;
import java.util.Scanner;

public class Mesetas {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int x;
        int y;
        int N;

        System.out.print("Introduce el tamaño de la matriz (amplitud del terreno): ");
        N = sc.nextInt();

        int[][] matTerreno = new int[N][N];

        rellenarMatriz(matTerreno, rand);
        mostrarMatriz(matTerreno);

        System.out.println("Si la casilla seleccionada es la mayor de sus vecinos (las que tiene en contacto), " +
                "se considera un pico, si es la menor se considera valle y si 3 de sus vecinos comparten su mismo" +
                        "valor, se considera meseta");



        do {
            System.out.print("Introduce la coordenada X (horizontal): ");
            x = (sc.nextInt()-1);
            System.out.print("Introduce la coordenada Y (vertical): ");
            y = (sc.nextInt()-1);

            if (y < 0 || y >= N || x < 0 || x >= N) {
                System.out.println("Coordenadas fuera de la matriz.");
            }
        } while (y < 0 || y >= N || x < 0 || x >= N);

        comprobarPosicion(matTerreno, x, y);
    }

    /**
     *
     * @param matriz rellenamos esta matriz con valores
     * @param rand los valores son generados al azar entre el 0 y el 9 con la función rand.nextInt(10)
     */
    public static void rellenarMatriz(int[][] matriz, Random rand) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = rand.nextInt(10);
            }
        }
    }

    /**
     *
     * @param matriz recorremos esta matriz y la mostramos
     */
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }

    /**
     *
     * @param matriz esta es la matriz que recorremos para comprobar la posición
     * @param x esta es la coordenada x en nuestra matriz
     * @param y esta es la coordenada y en nuestra matriz
     */
    public static void comprobarPosicion(int[][] matriz, int x, int y) {
        int iValor = matriz[y][x];
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iSuma = 0;
        int iIguales = 0;
        int iCantidad = 0;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                /* Comprobamos las posiciones de las variables vecinas y al mismo tiempo nos aseguramos de que
                    i y j sean correctamente x e y
                 */
                if ((i >= 0 && i < matriz.length && j >= 0 && j < matriz[i].length) && (i == x && j == y)) {
                    int iVecino = matriz[i][j];

                    iSuma += iVecino;
                    iCantidad++;

                    // Comprobamos los vecinos iguales, máximos y mínimos
                    if (iVecino == iValor) {
                        iIguales++;
                    }
                    if (iVecino < iMin) {
                        iMin = iVecino;
                    }
                    if (iVecino > iMax) {
                        iMax = iVecino;
                    }
                }
            }
        }

        // Indica que no tiene vecinos, normalmente solo ocurre con matrices de tamaño 1
        if (iCantidad == 0) {
            System.out.println("No hay elementos adyacentes");
            return;
        }

        // Comprobamos que los valores sigan siendo los correctos
        boolean bPico = iValor >= iMax;
        boolean bValle = iValor <= iMin;
        boolean bMeseta = iValor == Math.round((float) iSuma / iCantidad) || iIguales >= 3;

        System.out.printf("Valor seleccionado: %d", iValor);
        if (bPico) {
            System.out.println("Es un pico");
        }
        if (bValle) {
            System.out.println("Es un valle");
        }
        if (bMeseta) {
            System.out.println("Es una meseta");
        }
        if (!bPico && !bValle && !bMeseta) {
            System.out.println("No es ni pico ni valle ni meseta");
        }
    }

}
