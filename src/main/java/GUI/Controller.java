package GUI;

import Algoritmos.ControlAlgoritmos;
import GestorVideojuegos.Videojuego;
import GestorVideojuegos.Lector;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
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
}
