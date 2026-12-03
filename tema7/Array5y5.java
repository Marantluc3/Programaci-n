import java.util.Scanner;
public class Array5y5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array1 = new int[5];
        int[] array2 = new int[5];
        System.out.println("Introduce 5 nº para el primer array: ");
        for (int i = 0; i < 5; i++) {
            array1[i] = sc.nextInt();
        }
        System.out.println("Introduce 5 nº para el segundo array: ");
        for (int i = 0; i < 5; i++) {
            array2[i] = sc.nextInt();
        }
        int[] array3 = new int[10];
        for (int i = 0; i < 5; i++) {
            array3[i] = array1[i];
        }
        for ( int i = 0; i < 5; i++) {
            array3[i + 5] = array2[i];
        }
        System.out.println("Los nº del array3 son: ");
        for (int n : array3) {
            System.out.print(n + " ");
        }
    }
}