package GestorVideojuegos;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Lector {

    private ArrayList<Videojuego> juegos;

    public Lector() {
        juegos = new ArrayList<>();
    }

    public void leer(String ruta) {
        try {
            File archivo = new File(ruta);
            Scanner lector = new Scanner(archivo, "UTF-8");

            lector.useDelimiter("\n(?=[0-9])");

            while (lector.hasNext()) {
                String linea = lector.next().trim();

                if (linea.startsWith("Index") || linea.startsWith(",Title") || linea.contains("Release Date")) {
                    continue;
                }

                String[] columnas = linea.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (columnas.length >= 14) {
                    for (int i = 0; i < columnas.length; i++) {
                        columnas[i] = limpiarCampo(columnas[i]);
                    }
                    juegos.add(new Videojuego(columnas));
                }
            }
            lector.close();

        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
        }
    }

    private String limpiarCampo(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        String resultado = s.trim();

        if (resultado.startsWith("\"") && resultado.endsWith("\"")) {
            resultado = resultado.substring(1, resultado.length() - 1);
        }

        resultado = resultado.replace("\"\"", "\"");

        return resultado;
    }

    public Videojuego[] getArregloVideojuegos() {
        Videojuego[] copia = new Videojuego[juegos.size()];
        for (int i = 0; i < juegos.size(); i++) {
            copia[i] = juegos.get(i);
        }
        return copia;
    }
}