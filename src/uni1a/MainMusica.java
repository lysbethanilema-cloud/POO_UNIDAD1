package uni1a;

public class MainMusica {
    public static void main(String[] args) {

        Musica cancion1 = new Musica(
            "Yo no quería engañarte", 4, "Salsa",
            "Victor Manuelle", "Que suenen los tambores", "MP3", 354);

        Musica cancion2 = new Musica(
            "Ella es mi todo", 4, "Salsa",
            "Khaled Morales", "Mujer,Eres mi todo", "CD", 233);

        // MOSTRAR DETALLES DE LAS CANCIONES
        cancion1.mostrarDetalles();
        cancion1.reproducir();

        cancion2.mostrarDetalles();
        cancion2.reproducir();
    }
}