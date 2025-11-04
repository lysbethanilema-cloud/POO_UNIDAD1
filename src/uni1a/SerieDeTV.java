/**
 * Class SerieDeTV
 */
package uni1a;

import java.util.ArrayList;
import java.util.List;

// Subclase SerieDeTV que extiende de ContenidoAudiovisual
public class SerieDeTV extends ContenidoAudiovisual {
    private List<Temporada> temporadas; 

    // CONSTRUCTOR
    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>(); 
    }

    // AGREGAR TEMPORADAS
    public void agregarTemporada(Temporada temporada) {
        if (temporada != null) {
            temporadas.add(temporada);
        }
    }

    // GETTERS
    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    // MOSTRAR DETALLES DE LA SERIE
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la serie de TV:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración por episodio: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Temporadas: " + temporadas.size());
        System.out.println("");

        // MOSTRAR DETALLES DE TODAS LAS TEMPORADAS
        for (Temporada t : temporadas) {
            System.out.println("  - " + t);
        }

        System.out.println();
    }
}