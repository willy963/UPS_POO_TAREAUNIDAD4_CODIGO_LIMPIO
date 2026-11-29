package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Videopodcast;

public class VideopodcastCsvMapper implements ContenidoCsvMapper {

    @Override
    public String tipo() {
        return "VIDEOPODCAST";
    }

    @Override
    public boolean soporta(ContenidoAudiovisual contenido) {
        return contenido instanceof Videopodcast;
    }

    @Override
    public int cantidadCamposEspecificos() {
        return 3;
    }

    @Override
    public List<String> camposEspecificos(ContenidoAudiovisual contenido) {
        Videopodcast podcast = (Videopodcast) contenido;
        return List.of(CsvUtil.limpiar(podcast.getPresentador()),
                CsvUtil.limpiar(podcast.getPlataforma()),
                String.valueOf(podcast.getEpisodios()));
    }

    @Override
    public ContenidoAudiovisual crear(String titulo, int duracionEnMinutos, String genero, String[] campos) {
        return new Videopodcast(titulo, duracionEnMinutos, genero,
                campos[0], campos[1], Integer.parseInt(campos[2]));
    }
}
