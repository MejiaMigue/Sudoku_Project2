package Client;

import Interface.SudokuService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class SudokuClient {
    
    // Método para imprimir el sudoku con líneas
    private static void imprimirSudoku(int[][] matriz) {
        int size = matriz.length;
        int blockSize = (int)Math.sqrt(size);

        for (int i = 0; i < size; i++) {
            if (i % blockSize == 0 && i != 0) {
                System.out.println("-".repeat(size * 2 + blockSize - 1));
            }
            for (int j = 0; j < size; j++) {
                if (j % blockSize == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            SudokuService service = (SudokuService) registry.lookup("SudokuService");

            Scanner sc = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n=== GENERADOR SUDOKU ===");
                System.out.println("1. Matriz 4x4");
                System.out.println("2. Matriz 9x9");
                System.out.println("3. Matriz 16x16");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();

                int[][] matriz = null;
                switch (opcion) {
                    case 1: matriz = service.generarSudoku4x4(); break;
                    case 2: matriz = service.generarSudoku9x9(); break;
                    case 3: matriz = service.generarSudoku16x16(); break;
                    case 4: System.out.println("Saliendo..."); break;
                    default: System.out.println("Opción inválida"); break;
                }

                if (matriz != null) {
                    imprimirSudoku(matriz);
                }

            } while (opcion != 4);

            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
