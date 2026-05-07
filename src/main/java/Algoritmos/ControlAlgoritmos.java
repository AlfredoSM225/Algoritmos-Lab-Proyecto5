package Algoritmos;


import GestorVideojuegos.Videojuego;

public class ControlAlgoritmos {

    public void ordenar(String algoritmo, String categoria, boolean asc, Videojuego[] datos) {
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
        }

        //Agregar los demás algoritmos


    }
}
