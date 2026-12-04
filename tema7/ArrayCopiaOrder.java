import java.util.Arrays;
import java.util.Scanner;
public class ArrayCopiaOrder {
    public static void main(String[] args) {
        
        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] array3 = new int[10];
    }

    public static void leerArray(int[] array1) {
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 5; i++) {
            System.out.print("Introduce un nº: ");
            array1[i] = sc.nextInt();
        }
        int[] porDos = multporDos(array1);
    }
    public static int[] multporDos(int[] array1) {
        int[] array2 = new int[5];
        for (int i =0; i < 5; i++) {
            array2[i] = array1[i] * 2;
            System.out.println(array2[i]);
        }
        return array2;
    }
    public static int[] juntarArrays(int[] array1, int[] array2) {
        int[] array3 = new int[array1.length + array2.length];
        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i];
            array3[i + array1.length] = array2[i];
        }
        return array3;
    }
    public static void ordArray(int[] array3) {
        Arrays.sort(array3);
        for (int i = 0; i < array3.length; i++) {
            System.out.println(array3[i]);
        }
    }
    public static void mostrarArray(int[] array3) {
        for (int i = 0; i < array3.length; i++) {
            System.out.println("El array ordenado es: " + array3[i]);
        }
    }
}