package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class QuickSort {

    public QuickSort() {
    }

    private void intercambiar(Videojuego[] a, int i, int j) {
        Videojuego temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    // Métodos para ordenamiento
    public void ordenarIndex(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].index <= a[der].index : a[pos].index >= a[der].index)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].index >= a[izq].index : a[pos].index <= a[izq].index)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarIndex(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarIndex(a, pos + 1, fin, asc);
    }

    public void ordenarTitulo(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der) {
                int c = a[pos].titulo.compareToIgnoreCase(a[der].titulo);
                if (asc ? c <= 0 : c >= 0) der--; else break;
            }
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq) {
                    int c = a[pos].titulo.compareToIgnoreCase(a[izq].titulo);
                    if (asc ? c >= 0 : c <= 0) izq++; else break;
                }
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarTitulo(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarTitulo(a, pos + 1, fin, asc);
    }

    public void ordenarRelease(Videojuego[] a, int ini, int fin, boolean asc) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der) {
                try {
                    Date fP = sdf.parse(a[pos].getRelease());
                    Date fD = sdf.parse(a[der].getRelease());
                    if (asc ? (fP.before(fD) || fP.equals(fD)) : (fP.after(fD) || fP.equals(fD))) der--; else break;
                } catch (Exception e) { der--; }
            }
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq) {
                    try {
                        Date fP = sdf.parse(a[pos].getRelease());
                        Date fI = sdf.parse(a[izq].getRelease());
                        if (asc ? (fP.after(fI) || fP.equals(fI)) : (fP.before(fI) || fP.equals(fI))) izq++; else break;
                    } catch (Exception e) { izq++; }
                }
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarRelease(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarRelease(a, pos + 1, fin, asc);
    }

    public void ordenarTeam(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der) {
                int c = a[pos].team.compareToIgnoreCase(a[der].team);
                if (asc ? c <= 0 : c >= 0) der--; else break;
            }
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq) {
                    int c = a[pos].team.compareToIgnoreCase(a[izq].team);
                    if (asc ? c >= 0 : c <= 0) izq++; else break;
                }
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarTeam(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarTeam(a, pos + 1, fin, asc);
    }

    public void ordenarRating(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].rating <= a[der].rating : a[pos].rating >= a[der].rating)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].rating >= a[izq].rating : a[pos].rating <= a[izq].rating)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarRating(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarRating(a, pos + 1, fin, asc);
    }

    public void ordenarTimesListed(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].timesListed <= a[der].timesListed : a[pos].timesListed >= a[der].timesListed)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].timesListed >= a[izq].timesListed : a[pos].timesListed <= a[izq].timesListed)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarTimesListed(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarTimesListed(a, pos + 1, fin, asc);
    }

    public void ordenarNumReviews(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].numReviews <= a[der].numReviews : a[pos].numReviews >= a[der].numReviews)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].numReviews >= a[izq].numReviews : a[pos].numReviews <= a[izq].numReviews)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarNumReviews(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarNumReviews(a, pos + 1, fin, asc);
    }

    public void ordenarGenres(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der) {
                int c = a[pos].genres.compareToIgnoreCase(a[der].genres);
                if (asc ? c <= 0 : c >= 0) der--; else break;
            }
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq) {
                    int c = a[pos].genres.compareToIgnoreCase(a[izq].genres);
                    if (asc ? c >= 0 : c <= 0) izq++; else break;
                }
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarGenres(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarGenres(a, pos + 1, fin, asc);
    }

    public void ordenarSummary(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der) {
                int c = a[pos].summary.compareToIgnoreCase(a[der].summary);
                if (asc ? c <= 0 : c >= 0) der--; else break;
            }
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq) {
                    int c = a[pos].summary.compareToIgnoreCase(a[izq].summary);
                    if (asc ? c >= 0 : c <= 0) izq++; else break;
                }
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarSummary(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarSummary(a, pos + 1, fin, asc);
    }

    public void ordenarReviews(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der) {
                int c = a[pos].reviewsTexto.compareToIgnoreCase(a[der].reviewsTexto);
                if (asc ? c <= 0 : c >= 0) der--; else break;
            }
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq) {
                    int c = a[pos].reviewsTexto.compareToIgnoreCase(a[izq].reviewsTexto);
                    if (asc ? c >= 0 : c <= 0) izq++; else break;
                }
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarReviews(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarReviews(a, pos + 1, fin, asc);
    }

    public void ordenarPlays(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].plays <= a[der].plays : a[pos].plays >= a[der].plays)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].plays >= a[izq].plays : a[pos].plays <= a[izq].plays)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarPlays(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarPlays(a, pos + 1, fin, asc);
    }

    public void ordenarPlaying(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].playing <= a[der].playing : a[pos].playing >= a[der].playing)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].playing >= a[izq].playing : a[pos].playing <= a[izq].playing)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarPlaying(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarPlaying(a, pos + 1, fin, asc);
    }

    public void ordenarBacklogs(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].backlogs <= a[der].backlogs : a[pos].backlogs >= a[der].backlogs)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].backlogs >= a[izq].backlogs : a[pos].backlogs <= a[izq].backlogs)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarBacklogs(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarBacklogs(a, pos + 1, fin, asc);
    }

    public void ordenarWishlist(Videojuego[] a, int ini, int fin, boolean asc) {
        int izq = ini, der = fin, pos = ini;
        boolean band = true;
        while (band) {
            band = false;
            while (pos != der && (asc ? a[pos].wishlist <= a[der].wishlist : a[pos].wishlist >= a[der].wishlist)) der--;
            if (pos != der) {
                intercambiar(a, pos, der);
                pos = der;
                while (pos != izq && (asc ? a[pos].wishlist >= a[izq].wishlist : a[pos].wishlist <= a[izq].wishlist)) izq++;
                if (pos != izq) { band = true; intercambiar(a, pos, izq); pos = izq; }
            }
        }
        if ((pos - 1) > ini) ordenarWishlist(a, ini, pos - 1, asc);
        if (fin > (pos + 1)) ordenarWishlist(a, pos + 1, fin, asc);
    }
}