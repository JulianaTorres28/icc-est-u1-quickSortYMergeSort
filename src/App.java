public class App {
    public static void main(String[] args) throws Exception {
        View view = new View();
        QuickSort quickSort = new QuickSort();
        MergeSort mergeSort = new MergeSort();

        final int[] original = {5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1};

        while (true) {
            int[] numeros = original.clone();

            view.viewShowMenu(); // Menú principal
            int option = view.inputOption(3);

            if (option == 3) {
                System.out.println("Adiós");
                break;
            }

            System.out.println("=== ORDEN ORIGINAL ===");
            view.printArray(numeros);

            view.showPasosMenu(); // ¿Mostrar pasos?
            boolean mostrarPasos = view.inputOption(2) == 1;

            System.out.println();

            switch (option) {
                case 1:
                    if (mostrarPasos) {
                        System.out.println("--- MERGE SORT (con pasos) ---");
                    } else {
                        System.out.println("--- MERGE SORT (sin pasos) ---");
                    }

                    mergeSort.sort(numeros, mostrarPasos, view);

                    System.out.println("Resultado final:");
                    view.printArray(numeros);
                    break;

                case 2:
                    if (mostrarPasos) {
                        System.out.println("--- QUICK SORT (con pasos) ---");
                    } else {
                        System.out.println("--- QUICK SORT (sin pasos) ---");
                    }

                    quickSort.sort(numeros, mostrarPasos, view);


                    System.out.println("Resultado final:");
                    view.printArray(numeros);
                    break;
            }

            System.out.println(); // Espacio entre ejecuciones
        }
    }
}
