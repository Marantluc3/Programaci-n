//Que lea 10 números por teclado, los almacene en un array y los ordene de forma ascendente
import java.util.Scanner;
public class Array10Ascendente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];

        System.out.println("Introduzca 10 números: ");
        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextDouble();
        }
        java.util.Arrays.sort(numeros);

        System.out.println("Números ordenados de forma ascendente:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.print("\n");

        sc.close();
    }
}
