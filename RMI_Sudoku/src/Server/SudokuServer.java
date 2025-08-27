package Server;

import Implement.SudokuServiceImpl;
import Interface.SudokuService;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class SudokuServer {
    public static void main(String[] args) {
        try {
            SudokuService service = new SudokuServiceImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("SudokuService", service);
            System.out.println("Servidor RMI de Sudoku listo...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
