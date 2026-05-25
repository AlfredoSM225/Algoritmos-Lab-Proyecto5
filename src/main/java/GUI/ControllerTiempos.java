package GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.util.Map;

public class ControllerTiempos {

    @FXML private Label quick, merge, shell, selecion, radix, sort, parallel, titulo;

    // Asigna y despliega en las etiquetas de la ventana los tiempos de ejecución formateados de cada algoritmo.
    public void setTiempos(Map<String, Long> tiempos) {
        quick.setText("QuickSort: " + formatTime(tiempos.get("QuickSort")));
        merge.setText("MergeSort: " + formatTime(tiempos.get("MergeSort")));
        shell.setText("ShellSort: " + formatTime(tiempos.get("Shell")));
        selecion.setText("Selección Directa: " + formatTime(tiempos.get("Selección")));
        radix.setText("RadixSort: " + formatTime(tiempos.get("Radix")));
        sort.setText("sort(): " + formatTime(tiempos.get("Java Sort")));
        parallel.setText("parallelSort(): " + formatTime(tiempos.get("Java Parallel")));
    }

    // Convierte el valor numérico de nanosegundos a milisegundos.
    private String formatTime(Long nano) {
        if (nano == null) return "0 ms";
        double ms = nano / 1_000_000.0;
        return String.format("%.4f ms", ms);
    }

    // Define el texto del encabezado principal de la ventana.
    public void setTitulo(String categoria) {
        titulo.setText("Tiempos para: " + categoria);
    }
}