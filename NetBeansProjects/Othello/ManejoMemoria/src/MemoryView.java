import java.util.*;

public class MemoryView {

    public void mostrarProcesos(List<Proceso> procesos) {
        System.out.println("\n--- Lista de procesos ---");
        for (Proceso p : procesos) {
            System.out.println(p);
        }
    }

    public void mostrarBloques(int[] bloques) {
        System.out.println("\n--- Estado de bloques ---");
        for (int i = 0; i < bloques.length; i++) {
            System.out.println("Bloque " + (i+1) + " libre: " + bloques[i]);
        }
    }

    public void mostrarMenu() {
        System.out.println("\n--- Menú ---");
        System.out.println("1. Agregar proceso");
        System.out.println("2. Cambiar estado de proceso");
        System.out.println("3. Finalizar proceso");
        System.out.println("4. Compactar memoria");
        System.out.println("5. Ver procesos y bloques");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }
}
