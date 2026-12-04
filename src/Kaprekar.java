import java.util.Scanner;

public class Kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int iNum = 0;
        int iSquare;
        int splitter = 1;

        do {
            iNum = introducirNumero(sc, iNum);
            if (iNum == 0) {
                System.out.println("Apagando programa");
            }
            else {
                System.out.printf("Tú numero es %d%n", iNum);
                iSquare = iNum * iNum;
                System.out.printf("Tú numero al cuadrado es %d%n", iSquare);

                if (buscarKaprekar(iSquare, iNum, splitter)) {
                    System.out.println("SI");
                }
                else {
                    System.out.println("NO");
                }
            }
        } while (iNum != 0);
    }

    public static int introducirNumero(Scanner sc, int iNum) {
        do {
            System.out.println("Introduce un número entero");
            iNum = sc.nextInt();
        } while (iNum < 0 || iNum > 65536);

        return iNum;
    }

    public static boolean buscarKaprekar(int iSquare, int iNum, int splitter) {
        /* Transformamos los dos números en strings para poder usar el metodo substring,
         que nos permite dividir strings
                */
        String strSquare = String.valueOf(iSquare);

        // Esta variable nos permite dividir el número en dos, para poder sumar las dos partes

        int iTotal;

        // Pasamos strSquare a array para poder sacar la longitud
        char[] charArray = strSquare.toCharArray();

        if (splitter >= charArray.length - 1) {
            return false;
        }
        else {
            /* Separamos el string del número en dos partes, derecha e izquierda, con 0 siendo el carácter
                en el que empieza y splitter el caracter en el que termina. Luego, transformamos esos 2
                Strings divididos en 2 enteros, para poder sumarlos. Ya que si sumas dos strings lo que haces
                es concatenar sus valores, no sumarlos!
            */
            String strIzquierda = strSquare.substring(0, splitter);
            int iIzquierda = Integer.parseInt(strIzquierda);

            String strDerecha = strSquare.substring(splitter);
            int iDerecha = Integer.parseInt(strDerecha);

            iTotal = iIzquierda + iDerecha;
            /* Debugging
            System.out.printf("Izquierda: %d%n", iIzquierda);
            System.out.printf("Derecha: %d%n", iDerecha);
            System.out.printf("Total: %d%n", iTotal);
            */

            if (iTotal == iNum && !strDerecha.startsWith("00")) {
                return true;
            }
            else {
                return buscarKaprekar(iSquare, iNum, splitter + 1);
            }
        }
    }

}
