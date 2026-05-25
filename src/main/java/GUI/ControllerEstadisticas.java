package GUI;

import GestorVideojuegos.Videojuego;
import Algoritmos.AnalizadorEstadisticas;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import java.util.*;

public class ControllerEstadisticas {

    @FXML private ComboBox<String> ComboCategoria;
    @FXML private BarChart<String, Number> GraficoB;
    @FXML private Label Valido;
    @FXML private Label Faltante;
    @FXML private Label Unico;
    @FXML private Label Comun;
    @FXML private Label LabelEstadisticas;

    private Videojuego[] datos;
    private AnalizadorEstadisticas analizador = new AnalizadorEstadisticas();

    // Carga la lista inicial de categorías disponibles en el menú desplegable al abrir la ventana.
    @FXML
    public void initialize() {
        ComboCategoria.getItems().addAll("Titulo", "Release", "Team", "Rating", "Times Listed", "Num Reviews", "Genres");
    }

    // Recibe y asigna el arreglo original de videojuegos cargado en el sistema para su posterior análisis.
    public void setDatos(Videojuego[] datos) {
        this.datos = datos;
    }

    // Calcula frecuencias, extrae métricas de control y genera un gráfico de barras basado en la opción elegida.
    @FXML
    void seleccionarCategoria() {
        String col = ComboCategoria.getValue();
        if (col == null || datos == null) return;

        LabelEstadisticas.setText("Análisis de: " + col);
        GraficoB.getData().clear();

        Map<String, Integer> datosMapa;

        if (col.equals("Rating")) {
            datosMapa = analizador.obtenerDistribucionNumerica(datos, col);
        } else {
            datosMapa = analizador.obtenerFrecuencias(datos, col);
        }

        int totalValidos = 0;
        int totalFaltantes = 0;

        for (Map.Entry<String, Integer> entry : datosMapa.entrySet()) {
            if (entry.getKey().equals("Sin Datos")) {
                totalFaltantes += entry.getValue();
            } else {
                totalValidos += entry.getValue();
            }
        }

        Valido.setText(String.valueOf(totalValidos));
        Faltante.setText(String.valueOf(totalFaltantes));
        Unico.setText(String.valueOf(datosMapa.size()));

        List<Map.Entry<String, Integer>> lista = new ArrayList<>(datosMapa.entrySet());
        Collections.sort(lista, new Comparator<Map.Entry<String, Integer>>() {

            @Override
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                return e2.getValue().compareTo(e1.getValue());
            }
        });

        if (!lista.isEmpty()) {
            if (lista.get(0).getKey().equals("Sin Datos") && lista.size() > 1) {
                Comun.setText(lista.get(1).getKey());
            } else {
                Comun.setText(lista.get(0).getKey());
            }
        }

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName(col);

        int contador = 0;
        for (Map.Entry<String, Integer> entry : lista) {
            if (contador < 10 && !entry.getKey().equals("Sin Datos")) {
                series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
                contador++;
            }
        }

        GraficoB.getData().add(series);
    }
}