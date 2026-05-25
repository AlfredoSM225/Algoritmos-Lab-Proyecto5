package Algoritmos;

import GestorVideojuegos.Videojuego;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

public class JParallelSort {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH);

    public JParallelSort() {
    }

    // Convierte de forma segura una cadena de texto en un objeto de tipo fecha LocalDate.
    private LocalDate safeParse(String dateStr) {
        try {
            if (dateStr == null || dateStr.isEmpty() || dateStr.equals("TBD")) {
                return LocalDate.MIN;
            }
            return LocalDate.parse(dateStr, FORMATTER);
        } catch (Exception e) {
            return LocalDate.MIN;
        }
    }

    // Métodos para ordenamiento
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
        Comparator<Videojuego> comp = (v1, v2) -> {
            LocalDate d1 = safeParse(v1.getRelease());
            LocalDate d2 = safeParse(v2.getRelease());
            return d1.compareTo(d2);
        };
        if (!asc) { comp = comp.reversed(); }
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