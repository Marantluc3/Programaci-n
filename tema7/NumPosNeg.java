import java.util.Scanner;

public class NumPosNeg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[5];

        System.out.println("Introduzca números positivos y negativos");
        for (int i = 0; i < 5; i++) {
            System.out.println("Número " + (i + 1) + ": ");
            num[i] = sc.nextInt();
        }

        // Intercambio directo usando temp
        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (num[i] > num[j]) {
                    int temp = num[i];
                    num[i] = num[j];
                    num[j] = temp;
                }
            }
        }

        System.out.println("Los nº ordenados son:");
        for (int i = 0; i < 5; i++) {
            System.out.print(num[i] + " ");
        }
        sc.close();
    }
}