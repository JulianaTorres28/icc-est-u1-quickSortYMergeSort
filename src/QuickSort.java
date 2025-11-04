public class QuickSort {

    public void sort(int[] numeros, boolean pasos, View view) {
        int low = 0;
        int high = numeros.length - 1;

        if (pasos) {
            System.out.print("Arreglo original:\n");
            view.printArray(numeros);
        }

        while (high > low) {
            int i = low;
            int j = high;
            int pivote = numeros[low];

            while (i < j) {
                while (numeros[j] > pivote) {
                    j--;
                }

                numeros[i] = numeros[j];
                if (pasos) {
                    System.out.print("Paso: ");
                    view.printArray(numeros);
                }

                while (numeros[i] <= pivote && i < j) {
                    i++;
                }

                numeros[j] = numeros[i];
                if (pasos) {
                    System.out.print("Paso: ");
                    view.printArray(numeros);
                }
            }

            numeros[i] = pivote;
            if (pasos) {
                System.out.print("Paso: ");
                view.printArray(numeros);
            }

            // Parte izquierda
            int izqLow = low;
            int izqHigh = i - 1;
            while (izqHigh > izqLow) {
                i = izqLow;
                j = izqHigh;
                pivote = numeros[izqLow];

                while (i < j) {
                    while (numeros[j] > pivote) {
                        j--;
                    }

                    numeros[i] = numeros[j];
                    if (pasos) {
                        System.out.print("Paso: ");
                        view.printArray(numeros);
                    }

                    while (numeros[i] <= pivote && i < j) {
                        i++;
                    }

                    numeros[j] = numeros[i];
                    if (pasos) {
                        System.out.print("Paso: ");
                        view.printArray(numeros);
                    }
                }

                numeros[i] = pivote;
                if (pasos) {
                    System.out.print("Paso: ");
                    view.printArray(numeros);
                }

                izqHigh = i - 1;
            }

            low = i + 1;
        }

        if (pasos) {
            System.out.println("Resultado final:");
            view.printArray(numeros);
        }
    }
}
