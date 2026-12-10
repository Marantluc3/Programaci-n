import java.util.Scanner;

public class ContarVocales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una cadena: ");
        String cadena = sc.nextLine();

        char[] vocales = {'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};
        int contadorVocales = 0;

        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            for (int j = 0; j < 10; j++) {
                if (c == vocales[j]) {
                    contadorVocales++;
                    break;
                }
            }
        }

        System.out.println("El nº de vocales es: " + contadorVocales);
        sc.close();
    }
}