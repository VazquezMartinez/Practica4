package org.example;
import java.util.Scanner;

public class Main {

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        Catalogo catalogo = new Catalogo();
        int opcion;

        do{
            System.out.println("=== Catalogo de peliculas ===");
            System.out.println("1. Agregar peliculas");
            System.out.println("2. Mostrar todas las peliculas");
            System.out.println("3. Buscar pelicula por titulo");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Titulo: ");
                    String titulo = scanner.nextLine();

                    System.out.println("Director: ");
                    String director = scanner.nextLine();

                    System.out.println("Anio de estreno: ");
                    int anioEstreno = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Genero: ");
                    String genero = scanner.nextLine();

                    System.out.println("Duracion: ");
                    int duracion = scanner.nextInt();
                    scanner.nextLine();

                    Pelicula pelicula = new Pelicula(titulo, director, anioEstreno, genero, duracion);

                    catalogo.agregarPelicula(pelicula);
                    System.out.println("Pelicula agregada al catalogo \n");
                    break;

                case 2:
                    System.out.println("=== Peliculas ===");
                    System.out.println(catalogo.getPeliculas());
                    break;

                case 3:
                    System.out.println("Ingrese el titulo para buscar: ");
                    String buscar = scanner.nextLine();
                    System.out.println(catalogo.buscarPeliculaPorTitulo(buscar));
                    break;

                case 4:
                    System.out.println("Saliendo.");
                    break;

                default:
                    System.out.println("Elige una opcion valida \n");
                    break;
            }

        } while(opcion != 4);

        scanner.close();
    }
}
