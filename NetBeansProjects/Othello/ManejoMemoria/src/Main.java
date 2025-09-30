public class Main {
    public static void main(String[] args) {
        MemoryModel modelo = new MemoryModel();
        MemoryView vista = new MemoryView();
        MemoryController controlador = new MemoryController(modelo, vista);
        controlador.iniciar();
    }
}
