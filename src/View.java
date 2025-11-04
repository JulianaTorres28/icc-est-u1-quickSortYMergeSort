import java.util.Scanner;

public class View {

    private final Scanner scanner;

    public View(){
        System.out.println("=== ORDEN ORIGINAL ===");
        scanner = new Scanner(System.in);

    }

    public void viewShowMenu(){
        System.out.println("\n--Menú métodos--");
        System.out.println("1. MergeSort");
        System.out.println("2. QuickSort");
        System.out.println("3. Salir");
        System.err.print("Seleccione la opcion: ");
    }

    public void showPasosMenu(){
        System.out.println("-Quiere ver los pasos-");
        System.out.println("1. Si");
        System.out.println("2. No");
        System.err.print("Seleccione la opcion: ");
    }

    public int inputOption(int max ){
        int option = -1;
        while (true) {
            if (scanner.hasNextInt()) {
                //si ingreso un numero
                option = scanner.nextInt();
                if (option >= 1 && option <= max) 
                    break;
            } else {
                scanner.next();
            }
            System.out.print("Opción inválida, ingrese otra vez: ");
        }
        return option;
    }
    
    public void printArray(int[] numeros){
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            if (i == numeros.length-1) {
                System.out.print(numeros[i]);
            } else {
                System.out.print(numeros[i] +  ", ");
            }
        }
        System.out.println("]");
    }
}
