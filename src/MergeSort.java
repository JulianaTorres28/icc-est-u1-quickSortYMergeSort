public class MergeSort {

    public void sort(int[] numeros, boolean pasos, View view) {
        int[] aux = new int[numeros.length];

        for (int width = 1; width < numeros.length; width *= 2) {
            for (int i = 0; i < numeros.length; i += 2 * width) {
                int inicio = i;
                int medio = Math.min(i + width, numeros.length);
                int fin = Math.min(i + 2 * width, numeros.length);

                int a = inicio;
                int b = medio;
                int k = inicio;

                while (a < medio && b < fin) {
                    if (numeros[a] <= numeros[b]) {
                        aux[k++] = numeros[a++];
                    } else {
                        aux[k++] = numeros[b++];
                    }
                }

                while (a < medio) {
                    aux[k++] = numeros[a++];
                }

                while (b < fin) {
                    aux[k++] = numeros[b++];
                }
            }

            for (int i = 0; i < numeros.length; i++) {
                numeros[i] = aux[i];
            }

            if (pasos) {
                System.out.print("Paso: ");
                view.printArray(numeros);
            }
        }
    }
}
