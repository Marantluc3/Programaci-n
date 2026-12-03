import java.util.Scanner;
public class ArrayMultiplicado {
    public static int[] multiplicarPorDos(int[] array1) {
        int[] array2 = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            array2[i] = array1[i] * 2;
        }
        return array2;
    }
    public static void mostrarArray(int[] array2) {
        for(int i = 0; i < array2.length; i++) {
            System.out.println(array2[i] + " ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array1 = new int[5];
        for ( int i = 0; i < 5; i++) {
        System.out.println("Escribe 5 números enteros: ");
        array1[i] = sc.nextInt();
        }
        int[] array2 = multiplicarPorDos(array1);
        System.out.println("El array multiplicado por 2 es: ");
        mostrarArray(array2);

        sc.close();
    }
}
