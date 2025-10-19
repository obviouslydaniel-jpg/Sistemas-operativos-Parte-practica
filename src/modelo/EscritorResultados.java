package modelo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class EscritorResultados {

    public static void escribir(String rutaSalida, List<Cola> colas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {
            bw.write("# etiqueta; BT; AT; Q; Pr; WT; CT; RT; TAT\n");

            double sumaWT = 0, sumaCT = 0, sumaRT = 0, sumaTAT = 0;
            int contador = 0;

            for (Cola cola : colas) {
                for (Proceso p : cola.getProcesosList()) {
                    bw.write(String.format("%s;%d;%d;%d;%d;%d;%d;%d;%d\n",
                            p.getEtiqueta(),
                            p.getBurstTime(),
                            p.getArrivalTime(),
                            p.getQueue(),
                            p.getPriority(),
                            p.getWaitingTime(),
                            p.getCompletionTime(),
                            p.getResponseTime(),
                            p.getTurnaroundTime()
                    ));
                    sumaWT += p.getWaitingTime();
                    sumaCT += p.getCompletionTime();
                    sumaRT += p.getResponseTime();
                    sumaTAT += p.getTurnaroundTime();
                    contador++;
                }
            }

            if (contador > 0) {
                bw.write(String.format("WT=%.2f; CT=%.2f; RT=%.2f; TAT=%.2f;\n",
                        sumaWT / contador,
                        sumaCT / contador,
                        sumaRT / contador,
                        sumaTAT / contador));
            }
        } catch (IOException e) {
            System.out.println("Error escribiendo archivo: " + e.getMessage());
        }
    }
}