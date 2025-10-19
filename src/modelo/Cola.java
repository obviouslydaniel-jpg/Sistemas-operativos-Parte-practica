package modelo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Cola {
    private int nivel;
    private String politica;
    private int quantum;
    private Queue<Proceso> procesosQueue;
    private List<Proceso> procesosList;

    public Cola(int nivel, String politica, int quantum) {
        this.nivel = nivel;
        this.politica = politica;
        this.quantum = quantum;
        this.procesosQueue = new LinkedList<>();
        this.procesosList = new ArrayList<>();
    }

    public int getNivel() { return nivel; }
    public String getPolitica() { return politica; }
    public int getQuantum() { return quantum; }

    public Queue<Proceso> getProcesos() { return procesosQueue; }
    public List<Proceso> getProcesosList() { return procesosList; }

    public boolean estaVacia() {
        for (Proceso p : procesosList) {
            if (p.getRemainingTime() > 0) return false;
        }
        return true;
    }

    public void agregarProceso(Proceso p) {
        procesosQueue.add(p);
        procesosList.add(p);
    }

    public void requeue(Proceso p) {
        Queue<Proceso> tmp = new LinkedList<>();
        boolean moved = false;
        while (!procesosQueue.isEmpty()) {
            Proceso cur = procesosQueue.poll();
            if (!moved && cur == p) { moved = true; continue; }
            tmp.add(cur);
        }
        if (p.getRemainingTime() > 0) tmp.add(p);
        procesosQueue = tmp;
    }
}