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

    /**
     * Esta función introduce el número que usaremos posteriormente, asegurandónos de que esté entre
     * 0 y 65536 tal y como pide el enunciado
     * @param sc nos traemos el scanner para poder introducir un número por teclado
     * @param iNum introducimos el número, este será el que elevaremos al cuadrado
     * @return devolvemos el número que acabamos de sacar (iNum)
     */
    public static int introducirNumero(Scanner sc, int iNum) {
        do {
            System.out.println("Introduce un número entero");
            iNum = sc.nextInt();
        } while (iNum < 0 || iNum > 65536);

        return iNum;
    }

    /**
     * Esta función busca el número de kaprekar, la información de como funciona está dentro mediante varios
     * comentarios.
     * @param iSquare este es el número elevado al cuadrado (iNum * iNum)
     * @param iNum este es el número antes de ser elevado al cuadrado, lo comprobaremos con la sumas
     *             para ver si el número es un número de kaprekar
     * @param splitter este valor nos indica en que lugar del número separamos, aumenta en uno por cada vez que
     *                 el número separado en 2 no suma el número de Kaprekar. Es el segundo valor en nuestra
     *                 función strSquare.substring()
     * @return devolvemos un booleano, si el iNum es igual a la suma de los dos números, devolvemos true y el
     *         número es un número de Kaprekar. En caso contrario, volvemos a entrar en la función de forma
     *         recursiva. Si hemos llegado al final del número, salimos con un return false. El número no es
     *         un número de Kaprekar
     */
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
