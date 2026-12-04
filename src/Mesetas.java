import java.util.Random;
import java.util.Scanner;
public class mesetas {
    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();
    public static void main (String[] args){
        System.out.print("Introduce el tamaño de la matriz (amplitud del terreno): ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];

        rellenarMatriz(matriz);
        mostrarMatriz(matriz);
        System.out.println("Si la casilla seleccionada es la mayor de sus vecinos (las que tiene en contacto), se considera un pico, " +
                "si es la menor se considera valle y si 3 de sus vecinos comparten su mismo valor, se considera meseta");
        System.out.print("Introduce la coordenada X (horizontal): ");
        int x = (sc.nextInt()-1);

        System.out.print("Introduce la coordenada Y (vertical): ");
        int y = (sc.nextInt()-1);

        if (y < 0 || y >= n || x < 0 || x >= n) {
            System.out.println("Coordenadas fuera de la matriz.");
        } else {
            comprobarPosicion(matriz, x, y);
        }

        sc.close();
    }

    //Rellena la matriz con valores aleatorios entre 0 y 9.
    public static void rellenarMatriz(int[][] matriz) {//Rellena la matriz con valores aleatorios entre 0 y 9.

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = random.nextInt(10);
            }
        }
    }
    public static void mostrarMatriz(int[][] matriz){//muestra los valores de la matriz
        for (int[] ints : matriz) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(ints[j]);
            }
            System.out.println();
        }
    }
    public static void comprobarPosicion(int[][] matriz, int x, int y) {//comprueba la posicion introducida
        int valor = matriz[y][x];
        int maximo = Integer.MIN_VALUE;
        int minimo = Integer.MAX_VALUE;
        int suma = 0;
        int iguales = 0;
        int cantidad = 0;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i == x && j == y) {
                    continue;
                }
                if (i >= 0 && i < matriz.length && j >= 0 && j < matriz[i].length) {
                    int vecino = matriz[i][j];

                    suma += vecino;
                    cantidad++;

                    if (vecino == valor) {//comprueba el numero de vecinos iguales
                        iguales++;
                    }
                    if (vecino < minimo) {//comprueba si alguno de los vecinos es mayor que el anterior maximo registrado
                        minimo = vecino;
                    }
                    if (vecino > maximo) {//comprueba si alguno de los vecinos es menor que el anterior minimo registrado
                        maximo = vecino;
                    }
                }
            }
        }

        if (cantidad == 0) {//indica que no tiene vecinos, normalmente solo ocurre con matrices de tamaño 1
            System.out.println("No hay elementos adyacentes");
            return;
        }

        boolean pico = valor >= maximo;//comprueba si el valor seleccionado sigue siendo el maximo entre sus vecinos
        boolean valle = valor <= minimo;//comprueba si el valor seleccionado sigue siendo el menor entre sus vecinos
        boolean meseta = valor == Math.round((float) suma / cantidad) || iguales >= 3;//comprueba si al menos 3 vecinos comparten su mismo valor

        System.out.println("Valor seleccionado: " + valor);
        if (pico) {
            System.out.println("Es un pico");
        }
        if (valle) {
            System.out.println("Es un valle");
        }
        if (meseta) {
            System.out.println("Es una meseta");
        }
        if (!pico && !valle && !meseta) {
            System.out.println("No es ni pico ni valle ni meseta");
        }
    }

}
