public class SueldoEmpleados {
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

        System.out.println("Sueldo de cada empleado según sus horas trabajadas:");
        for (int i = 0; i < 30; i++) {
            int cobrar = horas[i] * precioHora;
            System.out.println(nombres[i] + " ha trabajado " + horas[i] + " horas y cobrará: " + cobrar + " euros");
        }
    }
}