package Algoritmos;

import GestorVideojuegos.Videojuego;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Shell {

    public Shell() {
    }

    private void intercambiar(Videojuego[] a, int i, int j) {
        Videojuego temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    // Métodos para ordenamiento
    public void ordenarIndex(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].index > a[i + inter].index : a[i].index < a[i + inter].index) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarTitulo(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    int c = a[i].titulo.compareToIgnoreCase(a[i + inter].titulo);
                    if (asc ? c > 0 : c < 0) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarRelease(Videojuego[] a, int n, boolean asc) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    try {
                        Date f1 = sdf.parse(a[i].getRelease());
                        Date f2 = sdf.parse(a[i + inter].getRelease());
                        if (asc ? f1.after(f2) : f1.before(f2)) {
                            intercambiar(a, i, i + inter);
                            band = 1;
                        }
                    } catch (Exception e) {}
                    i++;
                }
            }
        }
    }

    public void ordenarTeam(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    int c = a[i].team.compareToIgnoreCase(a[i + inter].team);
                    if (asc ? c > 0 : c < 0) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarRating(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].rating > a[i + inter].rating : a[i].rating < a[i + inter].rating) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarTimesListed(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].timesListed > a[i + inter].timesListed : a[i].timesListed < a[i + inter].timesListed) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarNumReviews(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].numReviews > a[i + inter].numReviews : a[i].numReviews < a[i + inter].numReviews) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarGenres(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    int c = a[i].genres.compareToIgnoreCase(a[i + inter].genres);
                    if (asc ? c > 0 : c < 0) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarSummary(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    int c = a[i].summary.compareToIgnoreCase(a[i + inter].summary);
                    if (asc ? c > 0 : c < 0) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarReviews(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    int c = a[i].reviewsTexto.compareToIgnoreCase(a[i + inter].reviewsTexto);
                    if (asc ? c > 0 : c < 0) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarPlays(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].plays > a[i + inter].plays : a[i].plays < a[i + inter].plays) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarPlaying(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].playing > a[i + inter].playing : a[i].playing < a[i + inter].playing) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarBacklogs(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].backlogs > a[i + inter].backlogs : a[i].backlogs < a[i + inter].backlogs) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }

    public void ordenarWishlist(Videojuego[] a, int n, boolean asc) {
        int inter = n, band;
        while (inter > 1) {
            inter /= 2;
            band = 1;
            while (band == 1) {
                band = 0;
                int i = 0;
                while ((i + inter) < n) {
                    if (asc ? a[i].wishlist > a[i + inter].wishlist : a[i].wishlist < a[i + inter].wishlist) {
                        intercambiar(a, i, i + inter);
                        band = 1;
                    }
                    i++;
                }
            }
        }
    }
}