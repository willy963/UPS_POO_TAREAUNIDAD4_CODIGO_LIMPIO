package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Videojuego;

public class VideojuegoCsvMapper implements ContenidoCsvMapper {

    @Override
    public String tipo() {
        return "VIDEOJUEGO";
    }

    @Override
    public boolean soporta(ContenidoAudiovisual contenido) {
        return contenido instanceof Videojuego;
    }

    @Override
    public int cantidadCamposEspecificos() {
        return 3;
    }

    @Override
    public List<String> camposEspecificos(ContenidoAudiovisual contenido) {
        Videojuego juego = (Videojuego) contenido;
        return List.of(CsvUtil.limpiar(juego.getDesarrollador()),
                CsvUtil.limpiar(juego.getPlataforma()),
                CsvUtil.limpiar(juego.getModoJuego()));
    }

    @Override
    public ContenidoAudiovisual crear(String titulo, int duracionEnMinutos, String genero, String[] campos) {
        return new Videojuego(titulo, duracionEnMinutos, genero, campos[0], campos[1], campos[2]);
    }
}
