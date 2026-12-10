public class ContarVocales {
    public static void main(String[] args) {
        char[] vocales = {'A', 'E', 'I', 'O', 'U'};
        char[] vector = new char[100];
        int[] freq = new int[5];

        for (int i = 0; i < vector.length; i++) {
            int posAleatoria = (int) (Math.random() * 5);
            vector[i] = vocales[posAleatoria];
        }

        for (int i = 0; i < vector.length; i++) {
            for (int j = 0; j < vocales.length; j++) {
                if (vector[i] == vocales[j]) {
                    freq[j]++;
                }
            }
        }

        for (int j = 0; j < vocales.length; j++) {
            System.out.println("Vocal " + vocales[j] + ": " + freq[j]);
        }
    }
}