package uni1a;

public class MainVideoJuego {
    public static void main(String[] args) {

        VideoJuego juego = new VideoJuego(
            "CALL OF DUTY", 600, "CIENCIA FICCION",
            "PC Y MOBILE", "ACTIVISION", 10, true);

        juego.mostrarDetalles();
        juego.iniciarJuego();
    }
}