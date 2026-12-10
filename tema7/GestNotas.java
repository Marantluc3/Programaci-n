import java.util.Scanner;

public class GestNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = {
            "Alejandro", "María", "Daniel", "Laura", "Pablo", "Carmen", "Javier", "Lucía",
            "Antonio", "Elena", "David", "Sara", "Miguel", "Paula", "Carlos", "Andrea", "Francisco", "Marta",
            "Sergio", "Natalia"
        };
        double[] notas = {
            7.5, 4.0, 9.0, 3.5, 6.0, 8.25, 5.0, 2.5, 6.75, 9.5, 4.5, 7.0, 5.5, 3.0, 8.0, 6.5,
            4.75, 10.0, 1.5, 7.25
        };

        int opcion;
        do {
            System.out.println("1. Buscar un alumno");
            System.out.println("2. Modificar su nota");
            System.out.println("3. Media de todas las notas");
            System.out.println("4. Media de las notas menores de 5");
            System.out.println("5. Alumno con mejor nota");
            System.out.println("6. Alumno con peor nota");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    buscarAlumno(sc, nombres, notas);
                    break;
                case 2:
                    modificarNota(sc, nombres, notas);
                    break;
                case 3:
                    mediaTotal(notas);
                    break;
                case 4:
                    mediaSuspensos(notas);
                    break;
                case 5:
                    mejorAlumno(nombres, notas);
                    break;
                case 6:
                    peorAlumno(nombres, notas);
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    public static int buscarPosicion(String[] nombres, String buscado) {
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscado)) {
                return i;
            }
        }
        return -1;
    }

    public static void buscarAlumno(Scanner sc, String[] nombres, double[] notas) {
        System.out.print("Nombre del alumno: ");
        String buscado = sc.nextLine();
        int pos = buscarPosicion(nombres, buscado);

        if (pos == -1) {
            System.out.println("Alumno no encontrado.");
        } else {
            System.out.println("Alumno: " + nombres[pos]);
            System.out.println("Nota: " + notas[pos]);
        }
    }

    public static void modificarNota(Scanner sc, String[] nombres, double[] notas) {
        System.out.print("Nombre del alumno: ");
        String buscado = sc.nextLine();
        int pos = buscarPosicion(nombres, buscado);

        if (pos == -1) {
            System.out.println("Alumno no encontrado.");
            return;
        }

        System.out.println("Nota actual de " + nombres[pos] + ": " + notas[pos]);
        double nueva;
        do {
            System.out.print("Nueva nota entre 0 y 10: ");
            nueva = Double.parseDouble(sc.nextLine().replace(',', '.'));
        } while (nueva < 0 || nueva > 10);

        notas[pos] = nueva;
    }

    public static void mediaTotal(double[] notas) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        double media = suma / notas.length;
        System.out.println("Media de todas las notas: " + media);
    }

    public static void mediaSuspensos(double[] notas) {
        double suma = 0;
        int cont = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < 5) {
                suma += notas[i];
                cont++;
            }
        }
        if (cont == 0) {
            System.out.println("No hay notas menores de 5.");
        } else {
            double media = suma / cont;
            System.out.println("Media de notas menores de 5: " + media);
        }
    }

    public static void mejorAlumno(String[] nombres, double[] notas) {
        int pos = 0;
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > notas[pos]) {
                pos = i;
            }
        }
        System.out.println("La mejor nota es " + nombres[pos] + " con un " + notas[pos]);
    }

    public static void peorAlumno(String[] nombres, double[] notas) {
        int pos = 0;
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < notas[pos]) {
                pos = i;
            }
        }
        System.out.println("La peor nota es " + nombres[pos] + " con un " + notas[pos]);
    }
}