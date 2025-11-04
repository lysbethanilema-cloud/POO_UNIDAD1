package uni1a;

import java.util.ArrayList;
import java.util.List;

public class Investigador {
    private final String nombre;
    private final String especialidad;
    // MÉTODO DE ASOCIACIÓN
    private final List<Documental> documentales = new ArrayList<>();

    public Investigador(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }
    public void agregarDocumental(Documental doc) {
        if (doc == null) return;
        if (!documentales.contains(doc)) {
            documentales.add(doc);
      
        }
    }

    public String getNombre() {
        return nombre;
    }
    public String getEspecialidad() { return especialidad; }
    public List<Documental> getDocumentales() { return documentales; }

    @Override
    public String toString() {
        return "Investigador: " + nombre + " | Especialidad: " + especialidad +
               " | Documentales: " + documentales.size();
    }
}