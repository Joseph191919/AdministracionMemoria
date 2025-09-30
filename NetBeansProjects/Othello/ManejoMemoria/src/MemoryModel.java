/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;

class Proceso {
    int id;
    int tamano;
    boolean activo;
    int bloqueAsignado;

    public Proceso(int id, int tamano) {
        this.id = id;
        this.tamano = tamano;
        this.activo = true;
        this.bloqueAsignado = -1;
    }

    @Override
    public String toString() {
        return "P" + id + " | Tamaño: " + tamano +
               " | Estado: " + (activo ? "Activo" : "Inactivo") +
               " | Bloque: " + (bloqueAsignado == -1 ? "No asignado" : (bloqueAsignado+1));
    }
}

public class MemoryModel {
    private int[] bloques = {100, 500, 200, 300, 600}; // Bloques iniciales
    private List<Proceso> procesos = new ArrayList<>();
    private int contadorProcesos = 1;

    public void agregarProceso(int tamano) {
        Proceso p = new Proceso(contadorProcesos++, tamano);

        for (int i = 0; i < bloques.length; i++) {
            if (bloques[i] >= tamano) {
                p.bloqueAsignado = i;
                bloques[i] -= tamano;
                procesos.add(p);
                return;
            }
        }
        procesos.add(p); // Queda sin asignar
    }

    public void cambiarEstado(int id, boolean activo) {
        for (Proceso p : procesos) {
            if (p.id == id) {
                p.activo = activo;
                return;
            }
        }
    }

    public void finalizarProceso(int id) {
        Iterator<Proceso> it = procesos.iterator();
        while (it.hasNext()) {
            Proceso p = it.next();
            if (p.id == id) {
                if (p.bloqueAsignado != -1) {
                    bloques[p.bloqueAsignado] += p.tamano;
                }
                it.remove();
                return;
            }
        }
    }

    public void compactar() {
        int memoriaTotal = Arrays.stream(bloques).sum();
        int memoriaOcupada = 0;

        for (Proceso p : procesos) {
            if (p.bloqueAsignado != -1) {
                memoriaOcupada += p.tamano;
            }
        }

        Arrays.fill(bloques, 0);
        bloques[0] = memoriaTotal - memoriaOcupada; // espacio libre al final
    }

    public List<Proceso> getProcesos() {
        return procesos;
    }

    public int[] getBloques() {
        return bloques;
    }
}
