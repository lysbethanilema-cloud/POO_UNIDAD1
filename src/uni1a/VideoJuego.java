package uni1a;

public class VideoJuego extends ContenidoAudiovisual {
    private String plataforma;
    private String desarrollador;
    private double calificacion;
    private boolean multijugador;
    // CONSTRUCTOR
    public VideoJuego(String titulo, int duracionEnMinutos, String genero,
            String plataforma, String desarrollador,
            double calificacion, boolean multijugador) {
super(titulo, duracionEnMinutos, genero);
this.plataforma = plataforma;
this.desarrollador = desarrollador;
this.calificacion = calificacion;
this.multijugador = multijugador;
}
    public void iniciarJuego() {
        System.out.println("Iniciando el videojuego " + getTitulo() + "...");
    }

    public void mostrarPlataforma() {
        System.out.println("Disponible en: " + plataforma);
    }
    

	public String getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}
	public String getDesarrollador() {
		return desarrollador;
	}
	public void setDesarrollador(String desarrollador) {
		this.desarrollador = desarrollador;
	}
	public double getCalificacion() {
		return calificacion;
	}
	public void setCalificacion(double calificacion) {
		this.calificacion = calificacion;
	}
	public boolean isMultijugador() {
		return multijugador;
	}
	public void setMultijugador(boolean multijugador) {
		this.multijugador = multijugador;
	}
	@Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Videojuego:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Desarrollador: " + desarrollador);
        System.out.println("Calificación: " + calificacion + "/10");
        System.out.println("Multijugador: " + (multijugador ? "Sí" : "No"));
        System.out.println();
    }
}
