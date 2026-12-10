import java.util.Scanner;

public class StockTienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[10];
        double[] precios = new double[10];
        int[] stock = new int[10];
        int total = 0;
        int opcion;

        do {
            System.out.println("1. Dar de alta un producto");
            System.out.println("2. Buscar un producto por nombre");
            System.out.println("3. Modificar precio y stock");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    total = alta(sc, nombres, precios, stock, total);
                    break;
                case 2:
                    buscar(sc, nombres, precios, stock, total);
                    break;
                case 3:
                    modificar(sc, nombres, precios, stock, total);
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

    public static int buscarPosicion(String[] nombres, int total, String buscado) {
        for (int i = 0; i < total; i++) {
            if (nombres[i].equalsIgnoreCase(buscado)) {
                return i;
            }
        }
        return -1;
    }

    public static int alta(Scanner sc, String[] nombres, double[] precios, int[] stock, int total) {
        if (total == 10) {
            System.out.println("No hay espacio para mas productos.");
            return total;
        }
        System.out.print("Nombre del producto: ");
        nombres[total] = sc.nextLine();
        System.out.print("Precio: ");
        precios[total] = sc.nextDouble();
        System.out.print("Stock: ");
        stock[total] = sc.nextInt();
        sc.nextLine();
        System.out.println("Producto dado de alta.");
        return total + 1;
    }

    public static void buscar(Scanner sc, String[] nombres, double[] precios, int[] stock, int total) {
        System.out.print("Nombre a buscar: ");
        String buscado = sc.nextLine();
        int pos = buscarPosicion(nombres, total, buscado);

        if (pos == -1) {
            System.out.println("Producto no encontrado.");
        } else {
            System.out.println("Producto: " + nombres[pos]);
            System.out.println("Precio: " + precios[pos]);
            System.out.println("Stock: " + stock[pos]);
        }
    }

    public static void modificar(Scanner sc, String[] nombres, double[] precios, int[] stock, int total) {
        System.out.print("Nombre a modificar: ");
        String buscado = sc.nextLine();
        int pos = buscarPosicion(nombres, total, buscado);

        if (pos == -1) {
            System.out.println("Producto no encontrado.");
            return;
        }
        System.out.print("Nuevo precio: ");
        precios[pos] = sc.nextDouble();
        System.out.print("Nuevo stock: ");
        stock[pos] = sc.nextInt();
        sc.nextLine();
        System.out.println("Producto modificado.");
    }
}