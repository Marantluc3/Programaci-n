public class SueldoMayMen {
    public static void main(String[] args) {
        String[] nombres = {
            "Ana", "Luis", "Marta", "Carlos", "Elena", "Javier", "Lucía", "Diego", "Sofía", "Pablo",
            "Carmen", "Raúl", "Isabel", "David", "Paula", "Alejandro", "Laura", "Sergio", "Andrea", "Daniel",
            "Nuria", "Rubén", "Beatriz", "Marcos", "Clara", "Víctor", "Patricia", "Óscar", "Cristina", "Jorge"
        };
        int[] horas = {
            40, 35, 20, 42, 30, 25, 40, 15, 38, 28,
            40, 32, 22, 36, 40, 18, 30, 24, 40, 35,
            20, 26, 38, 40, 16, 30, 34, 25, 40, 20
        };
        int precioHora = 20;

        int posMayor = 0;
        int posMenor = 0;

        for (int i = 1; i < 30; i++) {
            if (horas[i] > horas[posMayor]) {
                posMayor = i;
            }
            if (horas[i] < horas[posMenor]) {
                posMenor = i;
            }
        }

        int sueldoMayor = horas[posMayor] * precioHora;
        int sueldoMenor = horas[posMenor] * precioHora;

        System.out.println("Empleado que más gana es " + nombres[posMayor] + " y gana " + sueldoMayor + " euros");
        System.out.println("Empleado que menos gana es " + nombres[posMenor] + " y gana " + sueldoMenor + " euros");
    }
}