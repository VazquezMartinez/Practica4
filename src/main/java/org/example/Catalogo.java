package org.example;
import java.util.ArrayList;

public class Catalogo {
    private ArrayList<Pelicula> peliculas;

    public Catalogo(){
        peliculas = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public String getPeliculas(){
        if (peliculas.isEmpty()){
            return "No hay peliculas en el catalogo \n";
        }
        String resultado = "";
        for (Pelicula p : peliculas){
            resultado += p.toString() + "\n======================\n";
        }
        return resultado;
    }

    public String buscarPeliculaPorTitulo(String titulo){
        for (Pelicula p : peliculas){
            if (p.getTitulo().equalsIgnoreCase(titulo)){
                return p.getInformacion();
            }
        }
        return "No se encontro la pelicula \n";
    }

    public String toString(){
        return getPeliculas();
    }

}
