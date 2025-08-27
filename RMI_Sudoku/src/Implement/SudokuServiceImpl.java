package Implement;

import Interface.SudokuService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;

public class SudokuServiceImpl extends UnicastRemoteObject implements SudokuService {

    public SudokuServiceImpl() throws RemoteException {
        super();
    }

    // Método para generar una matriz sudoku llena (random para simplificar)
    private int[][] generarSudoku(int size) {
        int[][] matriz = new int[size][size];
        Random random = new Random();

        // Llenamos la matriz con números válidos (simplificado, no es un sudoku resuelto real)
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matriz[i][j] = random.nextInt(size) + 1; 
            }
        }
        return matriz;
    }

    @Override
    public int[][] generarSudoku4x4() throws RemoteException {
        return generarSudoku(4);
    }

    @Override
    public int[][] generarSudoku9x9() throws RemoteException {
        return generarSudoku(9);
    }

    @Override
    public int[][] generarSudoku16x16() throws RemoteException {
        return generarSudoku(16);
    }
}
