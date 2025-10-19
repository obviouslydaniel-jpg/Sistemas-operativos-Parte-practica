package modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MLQ {
    private List<Cola> colas;
    private int tiempo;

    public MLQ(List<Cola> colas) {
        this.colas = colas;
        this.tiempo = 0;
    }

    public void ejecutar() {
        int totalProcesos = contarProcesos();
        int completados = 0;
        Proceso procesoActual = null;
        int quantumRestante = 0;

        while (completados < totalProcesos) {
            int idxCola = -1;
            for (int i = 0; i < colas.size(); i++) {
                Cola c = colas.get(i);
                boolean hay = c.getProcesosList().stream()
                        .anyMatch(p -> p.getRemainingTime() > 0 && p.getArrivalTime() <= tiempo);
                if (hay) { idxCola = i; break; }
            }

            if (idxCola == -1) { tiempo++; continue; }

            Cola colaElegida = colas.get(idxCola);
            String poli = colaElegida.getPolitica();
            Proceso seleccionado = seleccionarProcesoParaCola(colaElegida, poli, tiempo, procesoActual);

            if (seleccionado == null) { tiempo++; continue; }

            if (procesoActual != seleccionado) {
                procesoActual = seleccionado;
                if ("RR".equalsIgnoreCase(poli)) quantumRestante = colaElegida.getQuantum();
                else quantumRestante = Integer.MAX_VALUE;
            }

            if (procesoActual.getResponseTime() == -1) {
                procesoActual.setResponseTime(tiempo - procesoActual.getArrivalTime());
            }

            procesoActual.setRemainingTime(procesoActual.getRemainingTime() - 1);
            tiempo++;

            if (procesoActual.getRemainingTime() == 0) {
                procesoActual.setCompletionTime(tiempo);
                procesoActual.setTurnaroundTime(procesoActual.getCompletionTime() - procesoActual.getArrivalTime());
                procesoActual.setWaitingTime(procesoActual.getTurnaroundTime() - procesoActual.getBurstTime());
                completados++;
                procesoActual = null;
                quantumRestante = 0;
                continue;
            }

            if ("RR".equalsIgnoreCase(poli)) {
                quantumRestante--;
                if (quantumRestante <= 0) {
                    colaElegida.requeue(procesoActual);
                    procesoActual = null;
                    quantumRestante = 0;
                }
            }
        }
    }

    private Proceso seleccionarProcesoParaCola(Cola cola, String poli, int ahora, Proceso actual) {
        List<Proceso> ready = new ArrayList<>();
        for (Proceso p : cola.getProcesosList()) {
            if (p.getRemainingTime() > 0 && p.getArrivalTime() <= ahora) ready.add(p);
        }
        if (ready.isEmpty()) return null;

        switch (poli) {
            case "FCFS" -> ready.sort(Comparator.comparingInt(Proceso::getArrivalTime));
            case "SJF" -> ready.sort(Comparator.comparingInt(Proceso::getRemainingTime)
                    .thenComparingInt(Proceso::getArrivalTime));
            case "RR" -> {
                for (Proceso p : cola.getProcesos()) if (p.getRemainingTime() > 0 && p.getArrivalTime() <= ahora) return p;
            }
            case "STCF" -> ready.sort(Comparator.comparingInt(Proceso::getRemainingTime)
                    .thenComparingInt(Proceso::getArrivalTime));
        }
        return ready.get(0);
    }

    private int contarProcesos() {
        int c = 0;
        for (Cola col : colas) c += col.getProcesosList().size();
        return c;
    }

    public void mostrarResultados() {
        System.out.println("\nRESULTADOS FINALES");
        for (Cola cola : colas) {
            System.out.println("\nCola " + cola.getNivel() + " (" + cola.getPolitica() + ")");
            for (Proceso p : cola.getProcesosList()) {
                System.out.println(String.format("%s | AT=%d | BT=%d | CT=%d | RT=%d | WT=%d | TAT=%d",
                        p.getEtiqueta(),
                        p.getArrivalTime(),
                        p.getBurstTime(),
                        p.getCompletionTime(),
                        p.getResponseTime(),
                        p.getWaitingTime(),
                        p.getTurnaroundTime()
                ));
            }
        }
    }

    public List<Cola> getColas() { return colas; }
}