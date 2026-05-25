package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MergeSort {

    public MergeSort() {
    }

    // Métodos para ordenamiento
    public void ordenarIndex(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarIndex(izq, m, asc);
        ordenarIndex(der, n - m, asc);
        mergeIndex(a, izq, der, m, n - m, asc);
    }

    public void ordenarTitulo(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarTitulo(izq, m, asc);
        ordenarTitulo(der, n - m, asc);
        mergeTitulo(a, izq, der, m, n - m, asc);
    }

    public void ordenarRelease(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarRelease(izq, m, asc);
        ordenarRelease(der, n - m, asc);
        mergeRelease(a, izq, der, m, n - m, asc);
    }

    public void ordenarTeam(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarTeam(izq, m, asc);
        ordenarTeam(der, n - m, asc);
        mergeTeam(a, izq, der, m, n - m, asc);
    }

    public void ordenarRating(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarRating(izq, m, asc);
        ordenarRating(der, n - m, asc);
        mergeRating(a, izq, der, m, n - m, asc);
    }

    public void ordenarTimesListed(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarTimesListed(izq, m, asc);
        ordenarTimesListed(der, n - m, asc);
        mergeTimesListed(a, izq, der, m, n - m, asc);
    }

    public void ordenarNumReviews(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarNumReviews(izq, m, asc);
        ordenarNumReviews(der, n - m, asc);
        mergeNumReviews(a, izq, der, m, n - m, asc);
    }

    public void ordenarGenres(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarGenres(izq, m, asc);
        ordenarGenres(der, n - m, asc);
        mergeGenres(a, izq, der, m, n - m, asc);
    }

    public void ordenarSummary(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarSummary(izq, m, asc);
        ordenarSummary(der, n - m, asc);
        mergeSummary(a, izq, der, m, n - m, asc);
    }

    public void ordenarReviews(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarReviews(izq, m, asc);
        ordenarReviews(der, n - m, asc);
        mergeReviews(a, izq, der, m, n - m, asc);
    }

    public void ordenarPlays(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarPlays(izq, m, asc);
        ordenarPlays(der, n - m, asc);
        mergePlays(a, izq, der, m, n - m, asc);
    }

    public void ordenarPlaying(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarPlaying(izq, m, asc);
        ordenarPlaying(der, n - m, asc);
        mergePlaying(a, izq, der, m, n - m, asc);
    }

    public void ordenarBacklogs(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarBacklogs(izq, m, asc);
        ordenarBacklogs(der, n - m, asc);
        mergeBacklogs(a, izq, der, m, n - m, asc);
    }

    public void ordenarWishlist(Videojuego[] a, int n, boolean asc) {
        if (n <= 1) {
            return;
        }
        int m = n / 2;
        Videojuego[] izq = new Videojuego[m];
        Videojuego[] der = new Videojuego[n - m];
        for (int i = 0; i < m; i++) {
            izq[i] = a[i];
        }
        for (int i = m; i < n; i++) {
            der[i - m] = a[i];
        }
        ordenarWishlist(izq, m, asc);
        ordenarWishlist(der, n - m, asc);
        mergeWishlist(a, izq, der, m, n - m, asc);
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo index.
    private void mergeIndex(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].index <= r[j].index : l[i].index >= r[j].index) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose alfabéticamente en el atributo titulo.
    private void mergeTitulo(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            int c = l[i].titulo.compareToIgnoreCase(r[j].titulo);
            if (asc ? c <= 0 : c >= 0) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose cronológicamente en la fecha de lanzamiento (release).
    private void mergeRelease(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            try {
                Date fL = sdf.parse(l[i].getRelease());
                Date fR = sdf.parse(r[j].getRelease());
                if (asc ? (fL.before(fR) || fL.equals(fR)) : (fL.after(fR) || fL.equals(fR))) {
                    a[k++] = l[i++];
                } else {
                    a[k++] = r[j++];
                }
            } catch (Exception e) {
                a[k++] = l[i++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose alfabéticamente en el atributo team.
    private void mergeTeam(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            int c = l[i].team.compareToIgnoreCase(r[j].team);
            if (asc ? c <= 0 : c >= 0) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo rating.
    private void mergeRating(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].rating <= r[j].rating : l[i].rating >= r[j].rating) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo timesListed.
    private void mergeTimesListed(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].timesListed <= r[j].timesListed : l[i].timesListed >= r[j].timesListed) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo numReviews.
    private void mergeNumReviews(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].numReviews <= r[j].numReviews : l[i].numReviews >= r[j].numReviews) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose alfabéticamente en el atributo genres.
    private void mergeGenres(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            int c = l[i].genres.compareToIgnoreCase(r[j].genres);
            if (asc ? c <= 0 : c >= 0) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose alfabéticamente en el atributo summary.
    private void mergeSummary(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            int c = l[i].summary.compareToIgnoreCase(r[j].summary);
            if (asc ? c <= 0 : c >= 0) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose alfabéticamente en el atributo reviewsTexto.
    private void mergeReviews(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            int c = l[i].reviewsTexto.compareToIgnoreCase(r[j].reviewsTexto);
            if (asc ? c <= 0 : c >= 0) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo plays.
    private void mergePlays(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].plays <= r[j].plays : l[i].plays >= r[j].plays) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo playing.
    private void mergePlaying(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].playing <= r[j].playing : l[i].playing >= r[j].playing) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo backlogs.
    private void mergeBacklogs(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].backlogs <= r[j].backlogs : l[i].backlogs >= r[j].backlogs) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    // Fusiona de forma ordenada dos subarreglos basándose en el atributo wishlist.
    private void mergeWishlist(Videojuego[] a, Videojuego[] l, Videojuego[] r, int left, int right, boolean asc) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (asc ? l[i].wishlist <= r[j].wishlist : l[i].wishlist >= r[j].wishlist) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }
}