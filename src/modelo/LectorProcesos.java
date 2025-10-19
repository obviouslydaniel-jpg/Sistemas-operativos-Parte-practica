package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LectorProcesos {

    public static List<Proceso> leerArchivo(String ruta) {
        List<Proceso> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) continue;
                String[] campos = linea.split(";");
                if (campos.length < 5) continue;
                String etiqueta = campos[0].trim();
                int bt = Integer.parseInt(campos[1].trim());
                int at = Integer.parseInt(campos[2].trim());
                int q = Integer.parseInt(campos[3].trim());
                int pr = Integer.parseInt(campos[4].trim());
                lista.add(new Proceso(etiqueta, bt, at, q, pr));
            }
        } catch (IOException e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
        }
        return lista;
    }
}
