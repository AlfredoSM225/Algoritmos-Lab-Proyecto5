package GUI;

import Algoritmos.ControlAlgoritmos;
import GestorVideojuegos.Videojuego;
import GestorVideojuegos.Lector;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class Controller implements Initializable {

    @FXML private TableView<Videojuego> tablaJuegos;
    @FXML private TableColumn<Videojuego, Integer> colIndex;
    @FXML private TableColumn<Videojuego, String> colTitulo;
    @FXML private TableColumn<Videojuego, String> colRelease;
    @FXML private TableColumn<Videojuego, String> colTeam;
    @FXML private TableColumn<Videojuego, Double> colRating;
    @FXML private TableColumn<Videojuego, Integer> colTimesListed;
    @FXML private TableColumn<Videojuego, Integer> colNumReviews;
    @FXML private TableColumn<Videojuego, String> colGenres;
    @FXML private TableColumn<Videojuego, String> colSummary;
    @FXML private TableColumn<Videojuego, String> colReviewsTexto;
    @FXML private TableColumn<Videojuego, Integer> colPlays;
    @FXML private TableColumn<Videojuego, Integer> colPlaying;
    @FXML private TableColumn<Videojuego, Integer> colBacklogs;
    @FXML private TableColumn<Videojuego, Integer> colWishlist;

    @FXML private ComboBox<String> comboCategoria;
    @FXML private ComboBox<String> comboOrden;
    @FXML private ComboBox<String> comboAlgoritmo;

    private Lector lector;

    // Inicializa los componentes de la interfaz, enlaza las columnas de la tabla y carga los datos iniciales del archivo.
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        lector = new Lector();
        lector.leer("games.csv");

        colIndex.setCellValueFactory(new PropertyValueFactory<>("index"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colRelease.setCellValueFactory(new PropertyValueFactory<>("release"));
        colTeam.setCellValueFactory(new PropertyValueFactory<>("team"));
        colRating.setCellValueFactory(new PropertyValueFactory<>("rating"));
        colTimesListed.setCellValueFactory(new PropertyValueFactory<>("timesListed"));
        colNumReviews.setCellValueFactory(new PropertyValueFactory<>("numReviews"));
        colGenres.setCellValueFactory(new PropertyValueFactory<>("genres"));
        colSummary.setCellValueFactory(new PropertyValueFactory<>("summary"));
        colReviewsTexto.setCellValueFactory(new PropertyValueFactory<>("reviewsTexto"));
        colPlays.setCellValueFactory(new PropertyValueFactory<>("plays"));
        colPlaying.setCellValueFactory(new PropertyValueFactory<>("playing"));
        colBacklogs.setCellValueFactory(new PropertyValueFactory<>("backlogs"));
        colWishlist.setCellValueFactory(new PropertyValueFactory<>("wishlist"));

        comboCategoria.setItems(FXCollections.observableArrayList("Index", "Titulo","Release", "Team", "Rating", "Times Listed", "Num Reviews", "Genres", "Summary", "Reviews", "Plays", "Playing", "Backlogs", "Wishlist"));
        comboCategoria.getSelectionModel().select("Index");

        comboOrden.setItems(FXCollections.observableArrayList("Ascendente", "Descendente"));
        comboOrden.getSelectionModel().select("Descendente");

        comboAlgoritmo.setItems(FXCollections.observableArrayList("Selección", "QuickSort", "Shell", "MergeSort", "Radix", "Java Sort", "Java Parallel"));
        comboAlgoritmo.getSelectionModel().selectFirst();

        tablaJuegos.getItems().setAll(lector.getArregloVideojuegos());

        tablaJuegos.setFixedCellSize(30);
    }

    // Recupera las opciones de la interfaz, manda a ordenar el arreglo de datos y actualiza la vista de la tabla.
    @FXML
    private void ejecutarOrdenamiento() {
        Videojuego[] datos = lector.getArregloVideojuegos();
        if (datos.length == 0){
            return;
        }

        String categoria = comboCategoria.getValue();
        String algoritmo = comboAlgoritmo.getValue();
        boolean asc = comboOrden.getValue().equals("Ascendente");

        ControlAlgoritmos control = new ControlAlgoritmos();
        control.ordenar(algoritmo, categoria, asc, datos);

        tablaJuegos.getItems().setAll(datos);
    }

    // Carga el archivo FXML y despliega la ventana secundaria con el análisis de métricas y gráficos.
    @FXML
    private void abrirEstadisticas() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Estadisticas.fxml"));
            Parent root = loader.load();

            ControllerEstadisticas controller = loader.getController();

            controller.setDatos(lector.getArregloVideojuegos());

            Stage stage = new Stage();
            stage.setTitle("Panel de Análisis Estadístico");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Mide los tiempos de respuesta de todos los algoritmos de ordenamiento y abre la ventana comparativa con los resultados.
    @FXML
    private void mostrarVentanaTiempos() {
        try {
            Videojuego[] datosCopia = lector.getArregloVideojuegos().clone();
            String categoria = comboCategoria.getValue();
            boolean asc = comboOrden.getValue().equals("Ascendente");

            ControlAlgoritmos control = new ControlAlgoritmos();
            Map<String, Long> mapaTiempos = control.obtenerTiempos(categoria, asc, datosCopia);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Tiempos.fxml"));
            Parent root = loader.load();

            ControllerTiempos controllerTiempos = loader.getController();
            controllerTiempos.setTiempos(mapaTiempos);
            controllerTiempos.setTitulo(categoria);

            Stage stage = new Stage();
            stage.setTitle("Comparativa de Tiempos de Ejecución");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
