import java.util.*;

public class MemoryController {
    private MemoryModel modelo;
    private MemoryView vista;
    private Scanner sc;

    public MemoryController(MemoryModel modelo, MemoryView vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Tamaño del proceso: ");
                    int tamano = sc.nextInt();
                    modelo.agregarProceso(tamano);
                }
                case 2 -> {
                    System.out.print("ID del proceso: ");
                    int id = sc.nextInt();
                    System.out.print("Estado (1=Activo, 0=Inactivo): ");
                    boolean activo = sc.nextInt() == 1;
                    modelo.cambiarEstado(id, activo);
                }
                case 3 -> {
                    System.out.print("ID del proceso a finalizar: ");
                    int id = sc.nextInt();
                    modelo.finalizarProceso(id);
                }
                case 4 -> modelo.compactar();
                case 5 -> {
                    vista.mostrarProcesos(modelo.getProcesos());
                    vista.mostrarBloques(modelo.getBloques());
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
