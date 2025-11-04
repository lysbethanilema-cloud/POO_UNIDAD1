
package uni1a;
import java.util.ArrayList;
import java.util.List;

// Subclase Documental que extiende de ContenidoAudiovisual
public class Documental extends ContenidoAudiovisual {
    private String tema;
    private final List<Investigador> investigadores = new ArrayList<>();

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
 // Relación: un documental puede tener varios investigadores
    public void agregarInvestigador(Investigador inv) {
        if (inv == null) return;
        if (!investigadores.contains(inv)) {
            investigadores.add(inv);
        }
        // Mantener bidireccionalidad sin duplicar
        if (!inv.getDocumentales().contains(this)) {
            inv.agregarDocumental(this);
        }
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + this.tema);
        System.out.println("Investigadores: " + investigadores.size());

        for (Investigador i : investigadores) {
            System.out.println("  - " + i.getNombre() + " (" + i.getEspecialidad() + ")");
        }

        System.out.println();
    }  

    }  