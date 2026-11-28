import java.util.Scanner;
public class Array10media {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double[] numeros= new double[10];

        System.out.println("Introduce 10 números: ");
        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextDouble();
        }
        double suma = 0;
        for (int i = 0; i < 10; i++) {
            suma += numeros[i];
        }
        double media = suma/10;
        System.out.println("La media es: " + media);
         
        sc.close();
    }
}