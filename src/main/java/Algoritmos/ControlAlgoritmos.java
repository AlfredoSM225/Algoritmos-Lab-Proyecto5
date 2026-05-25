package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.util.LinkedHashMap;
import java.util.Map;

public class ControlAlgoritmos {

    public ControlAlgoritmos() {
    }

    // Ejecuta el algoritmo seleccionado sobre la categoría indicada y retorna el tiempo invertido en nanosegundos.
    public long ordenar(String algoritmo, String categoria, boolean asc, Videojuego[] datos) {
        long tiempoInicio = System.nanoTime();
        if (algoritmo.equals("Selección")) {
            Seleccion alg = new Seleccion();

            switch (categoria) {
                case "Index": alg.ordenarIndex(datos, datos.length, asc); break;
                case "Titulo": alg.ordenarTitulo(datos, datos.length, asc); break;
                case "Release": alg.ordenarRelease(datos, datos.length, asc); break;
                case "Team": alg.ordenarTeam(datos, datos.length, asc); break;
                case "Rating": alg.ordenarRating(datos, datos.length, asc); break;
                case "Times Listed": alg.ordenarTimesListed(datos, datos.length, asc); break;
                case "Num Reviews": alg.ordenarNumReviews(datos, datos.length, asc); break;
                case "Genres": alg.ordenarGenres(datos, datos.length, asc); break;
                case "Summary": alg.ordenarSummary(datos, datos.length, asc); break;
                case "Reviews": alg.ordenarReviews(datos, datos.length, asc); break;
                case "Plays": alg.ordenarPlays(datos, datos.length, asc); break;
                case "Playing": alg.ordenarPlaying(datos, datos.length, asc); break;
                case "Backlogs": alg.ordenarBacklogs(datos, datos.length, asc); break;
                case "Wishlist": alg.ordenarWishlist(datos, datos.length, asc); break;
            }
        } else if (algoritmo.equals("QuickSort")) {
            QuickSort qks = new QuickSort();
            int n = datos.length - 1;

            switch (categoria) {
                case "Index": qks.ordenarIndex(datos, 0, n, asc); break;
                case "Titulo": qks.ordenarTitulo(datos, 0, n, asc); break;
                case "Release": qks.ordenarRelease(datos, 0, n, asc); break;
                case "Team": qks.ordenarTeam(datos, 0, n, asc); break;
                case "Rating": qks.ordenarRating(datos, 0, n, asc); break;
                case "Times Listed": qks.ordenarTimesListed(datos, 0, n, asc); break;
                case "Num Reviews": qks.ordenarNumReviews(datos, 0, n, asc); break;
                case "Genres": qks.ordenarGenres(datos, 0, n, asc); break;
                case "Summary": qks.ordenarSummary(datos, 0, n, asc); break;
                case "Reviews": qks.ordenarReviews(datos, 0, n, asc); break;
                case "Plays": qks.ordenarPlays(datos, 0, n, asc); break;
                case "Playing": qks.ordenarPlaying(datos, 0, n, asc); break;
                case "Backlogs": qks.ordenarBacklogs(datos, 0, n, asc); break;
                case "Wishlist": qks.ordenarWishlist(datos, 0, n, asc); break;
            }
        } else if (algoritmo.equals("Shell")) {
            Shell alg = new Shell();

            switch (categoria) {
                case "Index": alg.ordenarIndex(datos, datos.length, asc); break;
                case "Titulo": alg.ordenarTitulo(datos, datos.length, asc); break;
                case "Release": alg.ordenarRelease(datos, datos.length, asc); break;
                case "Team": alg.ordenarTeam(datos, datos.length, asc); break;
                case "Rating": alg.ordenarRating(datos, datos.length, asc); break;
                case "Times Listed": alg.ordenarTimesListed(datos, datos.length, asc); break;
                case "Num Reviews": alg.ordenarNumReviews(datos, datos.length, asc); break;
                case "Genres": alg.ordenarGenres(datos, datos.length, asc); break;
                case "Summary": alg.ordenarSummary(datos, datos.length, asc); break;
                case "Reviews": alg.ordenarReviews(datos, datos.length, asc); break;
                case "Plays": alg.ordenarPlays(datos, datos.length, asc); break;
                case "Playing": alg.ordenarPlaying(datos, datos.length, asc); break;
                case "Backlogs": alg.ordenarBacklogs(datos, datos.length, asc); break;
                case "Wishlist": alg.ordenarWishlist(datos, datos.length, asc); break;
            }
        } else if (algoritmo.equals("MergeSort")) {
            MergeSort alg = new MergeSort();

            switch (categoria) {
                case "Index": alg.ordenarIndex(datos, datos.length, asc); break;
                case "Titulo": alg.ordenarTitulo(datos, datos.length, asc); break;
                case "Release": alg.ordenarRelease(datos, datos.length, asc); break;
                case "Team": alg.ordenarTeam(datos, datos.length, asc); break;
                case "Rating": alg.ordenarRating(datos, datos.length, asc); break;
                case "Times Listed": alg.ordenarTimesListed(datos, datos.length, asc); break;
                case "Num Reviews": alg.ordenarNumReviews(datos, datos.length, asc); break;
                case "Genres": alg.ordenarGenres(datos, datos.length, asc); break;
                case "Summary": alg.ordenarSummary(datos, datos.length, asc); break;
                case "Reviews": alg.ordenarReviews(datos, datos.length, asc); break;
                case "Plays": alg.ordenarPlays(datos, datos.length, asc); break;
                case "Playing": alg.ordenarPlaying(datos, datos.length, asc); break;
                case "Backlogs": alg.ordenarBacklogs(datos, datos.length, asc); break;
                case "Wishlist": alg.ordenarWishlist(datos, datos.length, asc); break;
            }
        } else if (algoritmo.equals("Radix")) {
            Radix alg = new Radix();

            switch (categoria) {
                case "Index": alg.ordenarIndex(datos, datos.length, asc); break;
                case "Titulo": alg.ordenarTitulo(datos, datos.length, asc); break;
                case "Release": alg.ordenarRelease(datos, datos.length, asc); break;
                case "Team": alg.ordenarTeam(datos, datos.length, asc); break;
                case "Rating": alg.ordenarRating(datos, datos.length, asc); break;
                case "Times Listed": alg.ordenarTimesListed(datos, datos.length, asc); break;
                case "Num Reviews": alg.ordenarNumReviews(datos, datos.length, asc); break;
                case "Genres": alg.ordenarGenres(datos, datos.length, asc); break;
                case "Summary": alg.ordenarSummary(datos, datos.length, asc); break;
                case "Reviews": alg.ordenarReviews(datos, datos.length, asc); break;
                case "Plays": alg.ordenarPlays(datos, datos.length, asc); break;
                case "Playing": alg.ordenarPlaying(datos, datos.length, asc); break;
                case "Backlogs": alg.ordenarBacklogs(datos, datos.length, asc); break;
                case "Wishlist": alg.ordenarWishlist(datos, datos.length, asc); break;
            }
        } else if (algoritmo.equals("Java Sort")) {
            JSort alg = new JSort();
            switch (categoria) {
                case "Index": alg.ordenarIndex(datos, asc); break;
                case "Titulo": alg.ordenarTitulo(datos, asc); break;
                case "Release": alg.ordenarRelease(datos, asc); break;
                case "Team": alg.ordenarTeam(datos, asc); break;
                case "Rating": alg.ordenarRating(datos, asc); break;
                case "Times Listed": alg.ordenarTimesListed(datos, asc); break;
                case "Num Reviews": alg.ordenarNumReviews(datos, asc); break;
                case "Genres": alg.ordenarGenres(datos, asc); break;
                case "Summary": alg.ordenarSummary(datos, asc); break;
                case "Reviews": alg.ordenarReviews(datos, asc); break;
                case "Plays": alg.ordenarPlays(datos, asc); break;
                case "Playing": alg.ordenarPlaying(datos, asc); break;
                case "Backlogs": alg.ordenarBacklogs(datos, asc); break;
                case "Wishlist": alg.ordenarWishlist(datos, asc); break;
            }
        } else if (algoritmo.equals("Java Parallel")) {
            JParallelSort alg = new JParallelSort();
            switch (categoria) {
                case "Index": alg.ordenarIndex(datos, asc); break;
                case "Titulo": alg.ordenarTitulo(datos, asc); break;
                case "Release": alg.ordenarRelease(datos, asc); break;
                case "Team": alg.ordenarTeam(datos, asc); break;
                case "Rating": alg.ordenarRating(datos, asc); break;
                case "Times Listed": alg.ordenarTimesListed(datos, asc); break;
                case "Num Reviews": alg.ordenarNumReviews(datos, asc); break;
                case "Genres": alg.ordenarGenres(datos, asc); break;
                case "Summary": alg.ordenarSummary(datos, asc); break;
                case "Reviews": alg.ordenarReviews(datos, asc); break;
                case "Plays": alg.ordenarPlays(datos, asc); break;
                case "Playing": alg.ordenarPlaying(datos, asc); break;
                case "Backlogs": alg.ordenarBacklogs(datos, asc); break;
                case "Wishlist": alg.ordenarWishlist(datos, asc); break;
            }
        }
        long tiempoFinal = System.nanoTime();
        return (tiempoFinal - tiempoInicio);
    }

    // Evalúa consecutivamente todos los algoritmos disponibles con una copia de los datos y recopila los tiempos resultantes.
    public Map<String, Long> obtenerTiempos(String categoria, boolean asc, Videojuego[] datosOriginales) {
        Map<String, Long> resultados = new LinkedHashMap<>();

        String[] algoritmos = {"Selección", "QuickSort", "Shell", "MergeSort", "Radix", "Java Sort", "Java Parallel"};

        for (String nombre : algoritmos) {
            Videojuego[] copia = datosOriginales.clone();
            long tiempo = ordenar(nombre, categoria, asc, copia);
            resultados.put(nombre, tiempo);
        }

        return resultados;
    }
}