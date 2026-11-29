package uni1a;

import java.util.List;
import uni1a.modelo.Actor;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Documental;
import uni1a.modelo.Investigador;
import uni1a.modelo.Pelicula;
import uni1a.modelo.SerieDeTV;
import uni1a.modelo.Temporada;
import uni1a.modelo.Videojuego;
import uni1a.modelo.Videopodcast;

/** Datos de ejemplo compartidos por las pruebas. */
public final class MuestraContenidos {

    private MuestraContenidos() {
    }

    public static Pelicula pelicula() {
        Pelicula pelicula = new Pelicula("Avatar", 125, "Accion", "20th Century Studios");
        pelicula.agregarActor(new Actor("Sam", "Worthington", 50, "Australiano"));
        pelicula.agregarActor(new Actor("Zoe", "Saldana", 48, "Estadounidense"));
        return pelicula;
    }

    public static SerieDeTV serie() {
        SerieDeTV serie = new SerieDeTV("Game of Thrones", 60, "Fantasy", 8);
        serie.agregarTemporada(new Temporada(1, 10, 2011, "Primera temporada"));
        serie.agregarTemporada(new Temporada(2, 10, 2012, "Segunda temporada"));
        return serie;
    }

    public static Documental documental() {
        Documental documental = new Documental("Cosmos", 45, "Science", "Astronomy");
        documental.agregarInvestigador(new Investigador("Carl", "Sagan", "Astronomia", "Cornell University"));
        documental.agregarInvestigador(new Investigador("Neil", "Tyson", "Astrofisica", "American Museum"));
        return documental;
    }

    public static Videopodcast videopodcast() {
        return new Videopodcast("Charlas de Tecnologia", 40, "Tecnologia", "Carlos Perez", "YouTube", 25);
    }

    public static Videojuego videojuego() {
        return new Videojuego("Minecraft", 120, "Aventura", "Mojang", "PC", "Multijugador");
    }

    public static List<ContenidoAudiovisual> todos() {
        return List.of(pelicula(), serie(), documental(), videopodcast(), videojuego());
    }
}
