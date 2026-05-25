package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.util.*;

public class AnalizadorEstadisticas {

    public AnalizadorEstadisticas() {
    }

    // Calcula la cantidad de ocurrencias de cada valor de texto en una columna específica.
    public Map<String, Integer> obtenerFrecuencias(Videojuego[] datos, String columna) {
        Map<String, Integer> frecuencias = new HashMap<>();
        for (Videojuego v : datos) {
            String valor = extraerTexto(v, columna);
            if (valor == null || valor.isEmpty() || valor.equals("TBD")) {
                valor = "Sin Datos";
            } else {
                valor = valor.replace("[", "").replace("]", "").replace("'", "").trim();
            }
            frecuencias.put(valor, frecuencias.getOrDefault(valor, 0) + 1);
        }
        return frecuencias;
    }

    // Cuenta cuántos registros numéricos son válidos y cuántos están ausentes o vacíos.
    public Map<String, Double> obtenerMetricas(Videojuego[] datos, String columna) {
        Map<String, Double> resultados = new HashMap<>();
        int validos = 0;
        for (Videojuego v : datos) {
            double val = extraerNumero(v, columna);
            if (val != -1.0) {
                validos++;
            }
        }
        resultados.put("Valid", (double) validos);
        resultados.put("Missing", (double) (datos.length - validos));
        return resultados;
    }

    // Agrupa y cuenta los valores numéricos (como el Rating) en rangos para construir un histograma ordenado.
    public Map<String, Integer> obtenerDistribucionNumerica(Videojuego[] datos, String columna) {
        Map<String, Integer> histograma = new TreeMap<>();
        for (Videojuego v : datos) {
            double val = extraerNumero(v, columna);
            if (val != -1.0) {
                if (columna.equals("Rating")) {
                    double bloque = Math.floor(val * 2) / 2.0;
                    String etiqueta = String.format("%.1f", bloque);
                    histograma.put(etiqueta, histograma.getOrDefault(etiqueta, 0) + 1);
                }
            }
        }
        return histograma;
    }

    // Recupera como cadena de texto el valor del atributo solicitado del videojuego.
    private String extraerTexto(Videojuego v, String columna) {
        switch (columna) {
            case "Titulo": return v.titulo;
            case "Release": return v.getRelease();
            case "Team": return v.team;
            case "Genres": return v.genres;
            case "Times Listed": return String.valueOf(v.timesListed);
            case "Num Reviews": return String.valueOf(v.numReviews);
            default: return "";
        }
    }

    // Recupera como valor numérico de punto flotante el atributo solicitado del videojuego.
    private double extraerNumero(Videojuego v, String columna) {
        switch (columna) {
            case "Rating": return v.rating;
            case "Times Listed": return (double) v.timesListed;
            case "Num Reviews": return (double) v.numReviews;
            default: return -1.0;
        }
    }
}