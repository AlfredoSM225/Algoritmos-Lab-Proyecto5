package GestorVideojuegos;

public class Videojuego {
    public int index;
    public String titulo;
    public String release;
    public String team;
    public double rating;
    public int timesListed;
    public int numReviews;
    public String genres;
    public String summary;
    public String reviewsTexto;
    public int plays;
    public int playing;
    public int backlogs;
    public int wishlist;

    public Videojuego(String[] categorias) {
        index = convertirInt(categorias[0]);
        titulo = categorias[1];
        release = categorias[2];
        team = categorias[3];
        rating = convertirDouble(categorias[4]);
        timesListed = convertirK(categorias[5]);
        numReviews = convertirK(categorias[6]);
        genres = categorias[7];
        summary = categorias[8];
        reviewsTexto = categorias[9];
        plays = convertirK(categorias[10]);
        playing = convertirK(categorias[11]);
        backlogs = convertirK(categorias[12]);
        wishlist = convertirK(categorias[13]);
    }

    // Convierte una cadena de texto a un valor numérico entero.
    private int convertirInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
    }

    // Transforma una cadena de texto a un valor numérico de punto flotante.
    private double convertirDouble(String s) {
        if (s == null || s.isEmpty() || s.equalsIgnoreCase("null")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }

    // Convierte valores de formato K a enteros.
    private int convertirK(String s) {
        if (s == null || s.isEmpty() || s.equalsIgnoreCase("null")) {
            return 0;
        }
        try {
            String val = s.toUpperCase().trim();
            if (val.contains("K")) {
                return (int) (Double.parseDouble(val.replace("K", "")) * 1000);
            }
            return (int) Double.parseDouble(val);
        } catch (Exception e) {
            return 0;
        }
    }

    public int getIndex() {
        return index;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getRelease() {
        return release;
    }

    public String getTeam() {
        return team;
    }

    public double getRating() {
        return rating;
    }

    public int getTimesListed() {
        return timesListed;
    }

    public int getNumReviews() {
        return numReviews;
    }

    public String getGenres() {
        return genres;
    }

    public String getSummary() {
        return summary;
    }

    public String getReviewsTexto() {
        return reviewsTexto;
    }

    public int getPlays() {
        return plays;
    }

    public int getPlaying() {
        return playing;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public int getWishlist() {
        return wishlist;
    }
}