public class FrecVoc {
    public static void main(String[] args) {
        char[] vocales = {'a', 'e', 'i', 'o', 'u'};
        char[] vector = new char[100];
        int[] freq = new int[5];

        // Relleno el vector de 100 elementos con vocales aleatorias
        for (int i = 0; i < 100; i++) {
            int posAleatoria = (int) (Math.random() * 5);
            vector[i] = vocales[posAleatoria];
        }

        // Cuento la frecuencia de cada vocal
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 5; j++) {
                if (vector[i] == vocales[j]) {
                    freq[j]++;
                }
            }
        }

        // Muestro el número de veces que aparece cada vocal
        for (int j = 0; j < 5; j++) {
            System.out.println("Vocal '" + vocales[j] + "': " + freq[j] + " veces");
        }
    }
}