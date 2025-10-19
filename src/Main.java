import modelo.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Cambia aquí el archivo que sen quiere ejecutar
        String ruta = "archivos/mlq002.txt"; // prueba con mlq001, mlq002, mlq003, mlq010, mlq025...

        //Leer procesos del archivo elegido
        List<Proceso> procesos = LectorProcesos.leerArchivo(ruta);

        //Crear las colas con el esquema que elegi RR(1), RR(3), SJF
        Cola cola1 = new Cola(1, "RR", 1);
        Cola cola2 = new Cola(2, "RR", 3);
        Cola cola3 = new Cola(3, "SJF", 0);

        //Asignar procesos a sus colas
        for (Proceso p : procesos) {
            switch (p.getQueue()) {
                case 1 -> cola1.agregarProceso(p);
                case 2 -> cola2.agregarProceso(p);
                case 3 -> cola3.agregarProceso(p);
                default -> System.out.println("Cola inválida para proceso: " + p.getEtiqueta());
            }
        }

        //Crear simulador
        MLQ simulador = new MLQ(Arrays.asList(cola1, cola2, cola3));

        //Ejecutar simulación
        simulador.ejecutar();

        //Mostrar resultados por consola
        simulador.mostrarResultados();

        //Escribir archivo de resultados
        EscritorResultados.escribir("archivos/salida_" + ruta.substring(ruta.lastIndexOf('/') + 1), simulador.getColas());
        System.out.println("Archivo de salida generado en: archivos/salida_" + ruta.substring(ruta.lastIndexOf('/') + 1));
    }
}