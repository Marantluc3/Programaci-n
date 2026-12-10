import java.util.Scanner;

public class BuscarNum20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[20];

        System.out.println("Introduce 20 números:");
        for (int i = 0; i < 20; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Introduce el nº que quieres buscar: ");
        int buscado = sc.nextInt();

        boolean encontrado = false;
        for (int i = 0; i < 20; i++) {
            if (numeros[i] == buscado) {
                System.out.println("El nº está en la posición " + (i + 1));
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("El número " + buscado + " no está en el array.");
        }

        sc.close();
    }
}