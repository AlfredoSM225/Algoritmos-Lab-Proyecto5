package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Seleccion {

    public Seleccion() {
    }

    // Métodos para ordenamiento
    public void ordenarIndex(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].index < a[k].index : a[j].index > a[k].index){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarTitulo(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                int c = a[j].titulo.compareToIgnoreCase(a[k].titulo);
                if (asc ? c < 0 : c > 0){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarRelease(Videojuego[] a, int n, boolean asc) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);

        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                try {
                    Date fechaJ = sdf.parse(a[j].getRelease());
                    Date fechaK = sdf.parse(a[k].getRelease());

                    if (asc) {
                        if (fechaJ.before(fechaK)) {
                            k = j;
                        }
                    } else {
                        if (fechaJ.after(fechaK)) {
                            k = j;
                        }
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarTeam(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                int c = a[j].team.compareToIgnoreCase(a[k].team);
                if (asc ? c < 0 : c > 0){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarRating(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].rating < a[k].rating : a[j].rating > a[k].rating){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarTimesListed(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].timesListed < a[k].timesListed : a[j].timesListed > a[k].timesListed){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarNumReviews(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].numReviews < a[k].numReviews : a[j].numReviews > a[k].numReviews){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarGenres(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                int c = a[j].genres.compareToIgnoreCase(a[k].genres);
                if (asc ? c < 0 : c > 0){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarSummary(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                int c = a[j].summary.compareToIgnoreCase(a[k].summary);
                if (asc ? c < 0 : c > 0){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarReviews(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                int c = a[j].reviewsTexto.compareToIgnoreCase(a[k].reviewsTexto);
                if (asc ? c < 0 : c > 0){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarPlays(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].plays < a[k].plays : a[j].plays > a[k].plays){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarPlaying(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].playing < a[k].playing : a[j].playing > a[k].playing){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarBacklogs(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].backlogs < a[k].backlogs : a[j].backlogs > a[k].backlogs){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }

    public void ordenarWishlist(Videojuego[] a, int n, boolean asc) {
        for (int i = 0; i < n - 1; i++) {
            int k = i;
            for (int j = i + 1; j < n; j++) {
                if (asc ? a[j].wishlist < a[k].wishlist : a[j].wishlist > a[k].wishlist){
                    k = j;
                }
            }
            Videojuego temp = a[i];
            a[i] = a[k];
            a[k] = temp;
        }
    }
}