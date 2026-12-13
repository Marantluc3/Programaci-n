
//Simular el funcionamiento de un cajero automático. Debe permitir consultar el saldo, retirar dinero, ingresar dinero y consultar si una operación puede realizarse. El programa debe controlar que no se puedan retirar cantidades superiores al saldo disponible.

import java.util.Scanner;

//Esta es la clase principal del programa
public class CajeroAutomatico {

    public static void main(String[] args) { //Primero inicio la clase main 
        Scanner sc = new Scanner(System.in);

        // Escribo las constantes del menú
        final int consultar = 1;
        final int ingresar = 2;
        final int retirar = 3;
        final int comprobar = 4;
        final int verHistorial = 5;
        final int salir = 6;

        // Escribo las variables del programa
        String usuario;
        String contraseña;
        String confirmacion;
        double saldo;
        double importeOperacion;
        int tipoOperacion;
        boolean esRetiro;
        String[] historial = new String[0];
        int numMovimientos = 0;
        int opcion;

        //Pido el nombre de usuario y la contraseña y la guardo en sus variables
        System.out.println("Bienvenido a su cajero automático de confianza");
        System.out.print("Introduzca su usuario: ");
        usuario = sc.next();

        System.out.print("Introduzca su contraseña: ");
        contraseña = sc.next();

        //Hago un bucle do while para que escriba de nuevo la contraseña y si no coincide se la vuelve a pedir y hasta que no coincida, el programa no continua
        do {
            System.out.print("Confirme contraseña: ");
            confirmacion = sc.next(); //Guardo lo que escribe en la variable confirmacion
            if (!confirmacion.equals(contraseña)) {
                System.out.println("No coinciden las contraseñas, inténtelo de nuevo.");
            }
        } while (!confirmacion.equals(contraseña)); //se repite hasta que escriba la confirmación igual que contraseña

        //Hago un bucle do while para que escriba su saldo y si es negativo le dice que no puede ser negativo, se lo vuelve a pedir  y hasta que no sea positivo el programa no continua
        do {
            System.out.print("Introduzca su saldo: "); 
            saldo = sc.nextDouble(); //Guardo lo que escriba en la variable saldo
            if (saldo < 0) {
                System.out.println("El saldo no puede ser negativo.");
            }
        } while (saldo < 0);

        //Hago un bucle do while para que muestre el menú y pide al usuario qué quiere hacer, y si no es una opción válida se lo indica y repite hasta que elija salir
        do {
            mostrarMenu(consultar, ingresar, retirar, comprobar, verHistorial, salir);
            System.out.print("¿Qué quiere hacer? ");
            opcion = sc.nextInt(); //Guardo lo que escriba en la variable opcion

        //Hago un switch para que dependiendo de la opción que elija haga una cosa u otra
            switch (opcion) {
                //En el caso de que elija consultar se dirige al método consultarSaldo y le devuelve el saldo actual
                case consultar:
                    System.out.println("Su saldo actual es: " + consultarSaldo(saldo));
                    break;

                //En el caso de que elija ingresar se dirige al método ingresarDinero y le devuelve el saldo actual más lo que ha ingresado
                case ingresar:
                    System.out.print("Cuánto quiere ingresar: "); //Guarda el importe que quiere ingresar en la variable importeOperacion
                    importeOperacion = sc.nextDouble();
                    //Compruebo si se puede realizar la operación con el método puedeRealizarOperacion y si es así se realiza la operación y se guarda en el historial, si no le dice que no es válido
                    if (puedeRealizarOperacion(saldo, importeOperacion, false)) {
                        saldo = ingresarDinero(saldo, importeOperacion);
                        historial = agregarMovimiento(historial, numMovimientos,
                                "Ingresado: " + importeOperacion + " | Saldo: " + saldo);
                        numMovimientos++; //Suma uno al número de movimientos para que se guarde en el historial
                        System.out.println("Se ha realizado el ingreso, su nuevo saldo es: " + saldo);
                    } else {
                        System.out.println("Importe no válido (debe ser mayor que 0).");
                    }
                    break;

                //En el caso de que elija retirar se dirige al método retirarDinero y le devuelve el saldo actual menos lo que ha retirado
                case retirar:
                    System.out.print("Cuánto quiere retirar: "); //Guarda el importe que quiere retirar en la variable importeOperacion
                    importeOperacion = sc.nextDouble();
                    //Compruebo si se puede realizar la operación con el método puedeRealizarOperacion y si es así se realiza la operación y se guarda en el historial, si no le dice que no se puede
                    if (puedeRealizarOperacion(saldo, importeOperacion, true)) {
                        saldo = retirarDinero(saldo, importeOperacion);
                        historial = agregarMovimiento(historial, numMovimientos,
                                "Retirado: -" + importeOperacion + " | Saldo: " + saldo);
                        numMovimientos++; //Suma uno al número de movimientos para que se guarde en el historial
                        System.out.println("Se ha retirado correctamente, su nuevo saldo es: " + saldo);
                    } else {
                        System.out.println("No se puede retirar (importe <= 0 o supera el saldo).");
                    }
                    break;

                //En el caso de que elija comprobar se dirige al método puedeRealizarOperacion y le devuelve si se puede realizar la operación o no
                case comprobar:
                    System.out.print("Importe que quiere comprobar: "); //Guarda el importe que quiere comprobar en la variable importeOperacion
                    importeOperacion = sc.nextDouble();
                    System.out.print("¿Es un retiro? (1 = Sí, 2 = No): "); //Guarda el tipo de operación que quiere comprobar en la variable tipoOperacion y si es un retiro o no en la variable esRetiro
                    tipoOperacion = sc.nextInt();
                    esRetiro = (tipoOperacion == 1);

                    //Compruebo si se puede realizar la operación con el método puedeRealizarOperacion y si es así le dice que sí puede realizarse, si no le dice que no puede realizarse
                    if (puedeRealizarOperacion(saldo, importeOperacion, esRetiro)) {
                        System.out.println("La operación SÍ puede realizarse.");
                    } else {
                        System.out.println("La operación NO puede realizarse.");
                    }
                    break;

                //En el caso de que elija verHistorial se dirige al método mostrarHistorial y le devuelve el historial de movimientos que se han hecho
                case verHistorial:
                    mostrarHistorial(historial, numMovimientos);
                    break;

                //En el caso de que elija salir muestra un mensaje de despedida y termina el bucle del menú
                case salir:
                    System.out.println("Muchas gracias, vuelve pronto " + usuario + ".");
                    break;

                //Si se elige una opción que no aparece le dice que no es válida y vuelve a mostrar el menú
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != salir); //Se repite hasta que elija salir

        sc.close();
    }

    //Escribo el método void mostrarMenu que muestra el menú de opciones al usuario
    public static void mostrarMenu(int consultar, int ingresar, int retirar, int comprobar, int verHistorial, int salir) {
        System.out.println(" ¿Qué operación quiere realizar? ");
        System.out.println(consultar + ". Consultar saldo");
        System.out.println(ingresar + ". Ingresar dinero");
        System.out.println(retirar + ". Retirar dinero");
        System.out.println(comprobar + ". Comprobar si se puede realizar una operación ");
        System.out.println(verHistorial + ". Ver historial");
        System.out.println(salir + ". Salir");
    }

    //Escribo el método double consultarSaldo que devuelve el saldo actual del usuario
    public static double consultarSaldo(double saldo) {
        return saldo;
    }

    //Escribo el método boolean puedeRealizarOperacion que comprueba si se puede realizar la operación que el usuario quiere hacer y devuelve true o false
    public static boolean puedeRealizarOperacion(double saldo, double importe, boolean esRetiro) {
        //Si el importe es menor o igual que 0 devuelve false
        if (importe <= 0) {
            return false;
        }
        //Si es retiro e importe es mayor que saldo devuelve false
        if (esRetiro && importe > saldo) {
            return false;
        }
        //Si no es ninguna de esas opciones devuelve true
        return true;
    }

    //Escribo el método double ingresarDinero que hace la suma de las variables saldo e importe
    public static double ingresarDinero(double saldo, double importe) {
        return saldo + importe;
    }

    //Escribo el método double retirarDinero que hace la resta de las variables saldo e importe
    public static double retirarDinero(double saldo, double importe) {
        return saldo - importe;
    }

    //Escribo el método String[] agregarMovimiento que crea un array nuevo con una posición más, copia los movimientos anteriores y añade el nuevo
    public static String[] agregarMovimiento(String[] historial, int numMovimientos, String movimiento) {
        String[] nuevo = new String[numMovimientos + 1]; //Creo un array nuevo de tamaño numMovimientos + 1 para que quepa el movimiento nuevo
        for (int i = 0; i < numMovimientos; i++) { //Recorro el historial anterior para copiar cada movimiento al nuevo array
            nuevo[i] = historial[i];
        }
        nuevo[numMovimientos] = movimiento; //Guardo el nuevo movimiento en la última posición del array
        return nuevo; //Devuelve el nuevo array con el movimiento añadido
    }

    //Escribo el método void mostrarHistorial que muestra los movimientos guardados o indica que no se ha hecho ninguno
    public static void mostrarHistorial(String[] historial, int numMovimientos) {
        System.out.println("Historial de movimientos");
        if (numMovimientos == 0) { //Si no hay movimientos guardados muestra un aviso
            System.out.println("No se ha hecho ningún movimiento.");
        } else { //Si hay movimientos los muestra numerados
            for (int i = 0; i < numMovimientos; i++) {
                System.out.println((i + 1) + ". " + historial[i]);
            }
        }
    }
}