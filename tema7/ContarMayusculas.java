import java.util.Scanner;

public class ContarMayusculas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();

        int contadorMayusculas = 0;

        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            if (Character.isUpperCase(c)) {
                contadorMayusculas++;
            }
        }

        System.out.println("El nº de mayúsculas es: " + contadorMayusculas);
        sc.close();
    }
}