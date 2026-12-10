import java.util.Scanner;

public class CifradoCesar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una cadena: ");
        String texto = sc.nextLine();

        String encriptado = encriptar(texto);
        System.out.println("Encriptado: " + encriptado);

        String desencriptado = desencriptar(encriptado);
        System.out.println("Desencriptado: " + desencriptado);

        sc.close();
    }

    public static String encriptar(String texto) {
        String res = "";
        for (int i = 0; i < texto.length(); i++) {
            res = res + (char) (texto.charAt(i) + 3);
        }
        return res;
    }

    public static String desencriptar(String texto) {
        String res = "";
        for (int i = 0; i < texto.length(); i++) {
            res = res + (char) (texto.charAt(i) - 3);
        }
        return res;
    }
}