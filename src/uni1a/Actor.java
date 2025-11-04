package uni1a;
import java.util.ArrayList;
import java.util.List;

public class Actor {
	// ATRIBUTOS 
	private String nombre;
    private List<Pelicula> peliculas; 

    // CONSTRUCTOR
    public Actor(String nombre) {
        this.nombre = nombre;
        this.peliculas = new ArrayList<>(); 
    }

    // ASOCIACIÓN DE PELÍCULA CON ACTOR 
    public void agregarPelicula(Pelicula pelicula) {
        if (pelicula != null && !peliculas.contains(pelicula)) {
            peliculas.add(pelicula);
        }
    }

    // GETTERS Y SETTERS
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    // 🔹 toString
    @Override
    public String toString() {
        return "Actor: " + nombre + " | Películas: " + peliculas.size();
    }
}
	

