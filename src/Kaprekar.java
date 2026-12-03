import java.util.Scanner;

public class Kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int iNum = 0;
        double dSquare;

        do {
            iNum = introducirNumero(sc, iNum);
            if (iNum == 0) {
                System.out.println("Apagando programa");
            }
            else {
                System.out.printf("Tú numero es %d%n", iNum);
                dSquare = Math.pow(iNum, 2);
                System.out.printf("Tú numero al cuadrado es %d%n", (int) dSquare);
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
}
