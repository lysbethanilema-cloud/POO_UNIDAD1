package uni1a;

public class MainSerie {
    public static void main(String[] args) {

        // CREAR SERIE
        SerieDeTV serie = new SerieDeTV("Juego de Tronos", 60, "Fantasía épica");

        // NOMBRE DE TEMPORADAS
        serie.agregarTemporada(new Temporada(1, "El Comienzo de la Guerra"));
        serie.agregarTemporada(new Temporada(2, "Choque de Reyes"));
        serie.agregarTemporada(new Temporada(3, "Tormenta de Espadas"));
        serie.agregarTemporada(new Temporada(4, "Festín de Cuervos"));
        serie.agregarTemporada(new Temporada(5, "Danza de Dragones"));
        serie.agregarTemporada(new Temporada(6, "Vientos de Invierno"));
        serie.agregarTemporada(new Temporada(7, "Sangre y Fuego"));
        serie.agregarTemporada(new Temporada(8, "El Trono Final"));

        // MOSTRAR DETALLES
        serie.mostrarDetalles();
    }
}