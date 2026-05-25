package Algoritmos;

import GestorVideojuegos.Videojuego;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Radix {

    public Radix() {
    }

    // Obtiene el valor numérico ASCII de un carácter en una posición específica, normalizado a minúsculas.
    private int getCharVal(String s, int d) {
        if (d < 0 || d >= s.length()) {
            return 0;
        }
        int val = (int) s.toLowerCase().charAt(d);
        if (val > 255) {
            return 255;
        }
        return val;
    }

    // Reubica los elementos desde las listas de las cubetas de regreso al arreglo original.
    private void vaciarCubetas(Videojuego[] A, List<Videojuego>[] cubetas, boolean asc) {
        int pos = 0;
        if (asc) {
            for (int j = 0; j < cubetas.length; j++) {
                for (Videojuego v : cubetas[j]) {
                    A[pos] = v;
                    pos++;
                }
            }
        } else {
            for (int j = cubetas.length - 1; j >= 0; j--) {
                for (Videojuego v : cubetas[j]) {
                    A[pos] = v;
                    pos++;
                }
            }
        }
    }

    // Métodos para ordenamiento
    public void ordenarIndex(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        int cantDigitos = 7;
        while (pasada <= cantDigitos) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].index / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarTitulo(Videojuego[] A, int n, boolean asc) {
        for (int d = 25; d >= 0; d--) {
            List<Videojuego>[] cubetas = new ArrayList[256];
            for (int k = 0; k < 256; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int valor = getCharVal(A[i].titulo, d);
                cubetas[valor].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
        }
    }

    public void ordenarRelease(Videojuego[] A, int n, boolean asc) {
        long exp = 1;
        int pasada = 1;
        while (pasada <= 8) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++) {
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                long numFecha = fechaANumero(A[i].getRelease());
                int digito = (int)((numFecha / exp) % 10);
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarTeam(Videojuego[] A, int n, boolean asc) {
        for (int d = 25; d >= 0; d--) {
            List<Videojuego>[] cubetas = new ArrayList[256];
            for (int k = 0; k < 256; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int valor = getCharVal(A[i].team, d);
                cubetas[valor].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
        }
    }

    public void ordenarRating(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 3) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = ((int)(A[i].rating * 10) / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarTimesListed(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 7) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].timesListed / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarNumReviews(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 7) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].numReviews / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarGenres(Videojuego[] A, int n, boolean asc) {
        for (int d = 30; d >= 0; d--) {
            List<Videojuego>[] cubetas = new ArrayList[256];
            for (int k = 0; k < 256; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int valor = getCharVal(A[i].genres, d);
                cubetas[valor].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
        }
    }

    public void ordenarSummary(Videojuego[] A, int n, boolean asc) {
        for (int d = 50; d >= 0; d--) {
            List<Videojuego>[] cubetas = new ArrayList[256];
            for (int k = 0; k < 256; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int valor = getCharVal(A[i].summary, d);
                cubetas[valor].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
        }
    }

    public void ordenarReviews(Videojuego[] A, int n, boolean asc) {
        for (int d = 50; d >= 0; d--) {
            List<Videojuego>[] cubetas = new ArrayList[256];
            for (int k = 0; k < 256; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int valor = getCharVal(A[i].reviewsTexto, d);
                cubetas[valor].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
        }
    }

    public void ordenarPlays(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 7) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].plays / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarPlaying(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 7) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].playing / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarBacklogs(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 7) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].backlogs / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    public void ordenarWishlist(Videojuego[] A, int n, boolean asc) {
        int exp = 1;
        int pasada = 1;
        while (pasada <= 7) {
            List<Videojuego>[] cubetas = new ArrayList[10];
            for (int k = 0; k < 10; k++){
                cubetas[k] = new ArrayList<>();
            }
            for (int i = 0; i < n; i++) {
                int digito = (A[i].wishlist / exp) % 10;
                cubetas[digito].add(A[i]);
            }
            vaciarCubetas(A, cubetas, asc);
            exp *= 10;
            pasada++;
        }
    }

    // Convierte una cadena de fecha con formato "MMM dd, yyyy" a un valor numérico largo de tipo "yyyyMMdd".
    private long fechaANumero(String fechaStr) {
        try {
            SimpleDateFormat sdfInput = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
            SimpleDateFormat sdfOutput = new SimpleDateFormat("yyyyMMdd");
            return Long.parseLong(sdfOutput.format(sdfInput.parse(fechaStr)));
        } catch (Exception e) {
            return 0;
        }
    }
}