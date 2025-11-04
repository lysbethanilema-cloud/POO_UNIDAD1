package uni1a;

public class Musica extends ContenidoAudiovisual {
    // ATRIBUTOS
    private String artista;
    private String album;
    private String formato; 
    private double duracionSegundos;

    // CONSTRUCTOR
    public Musica(String titulo, int duracionEnMinutos, String genero,
                  String artista, String album, String formato, double duracionSegundos) {
        super(titulo, duracionEnMinutos, genero);
        this.artista = artista;
        this.album = album;
        this.formato = formato;
        this.duracionSegundos = duracionSegundos;
    }

    // GETTERS
    public String getArtista() { return artista; }
    public String getAlbum() { return album; }
    public String getFormato() { return formato; }
    public double getDuracionSegundos() { return duracionSegundos; }

    // MÉTODO PERSONALIZADO
    public void reproducir() {
        System.out.println("Reproduciendo: " + getTitulo() + " de " + artista + "...");
    }

    // MÉTODO HEREDADO
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la música:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " min (" + duracionSegundos + " seg)");
        System.out.println("Género: " + getGenero());
        System.out.println("Artista: " + artista);
        System.out.println("Álbum: " + album);
        System.out.println("Formato: " + formato);
        System.out.println();
    }
}