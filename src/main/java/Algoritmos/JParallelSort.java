package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.util.Arrays;
import java.util.Comparator;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class JParallelSort {

    public JParallelSort() {
    }

    public void ordenarIndex(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.index);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarTitulo(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparing(v -> v.titulo, String.CASE_INSENSITIVE_ORDER);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarRelease(Videojuego[] a, boolean asc) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
        Comparator<Videojuego> comp = (v1, v2) -> {
            try {
                return sdf.parse(v1.getRelease()).compareTo(sdf.parse(v2.getRelease()));
            } catch (Exception e) { return 0; }
        };
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarTeam(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparing(v -> v.team, String.CASE_INSENSITIVE_ORDER);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarRating(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingDouble(v -> v.rating);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarTimesListed(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.timesListed);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarNumReviews(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.numReviews);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarGenres(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparing(v -> v.genres, String.CASE_INSENSITIVE_ORDER);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarSummary(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparing(v -> v.summary, String.CASE_INSENSITIVE_ORDER);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarReviews(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparing(v -> v.reviewsTexto, String.CASE_INSENSITIVE_ORDER);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarPlays(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.plays);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarPlaying(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.playing);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarBacklogs(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.backlogs);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }

    public void ordenarWishlist(Videojuego[] a, boolean asc) {
        Comparator<Videojuego> comp = Comparator.comparingInt(v -> v.wishlist);
        if (!asc) comp = comp.reversed();
        Arrays.parallelSort(a, comp);
    }
}
