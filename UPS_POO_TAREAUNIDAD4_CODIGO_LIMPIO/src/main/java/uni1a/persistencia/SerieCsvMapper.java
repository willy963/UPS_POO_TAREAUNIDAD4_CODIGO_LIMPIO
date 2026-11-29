package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.SerieDeTV;
import uni1a.modelo.Temporada;

public class SerieCsvMapper implements ContenidoCsvMapper {

    @Override
    public String tipo() {
        return "SERIE";
    }

    @Override
    public boolean soporta(ContenidoAudiovisual contenido) {
        return contenido instanceof SerieDeTV;
    }

    @Override
    public int cantidadCamposEspecificos() {
        return 2;
    }

    @Override
    public List<String> camposEspecificos(ContenidoAudiovisual contenido) {
        SerieDeTV serie = (SerieDeTV) contenido;
        List<String> temporadas = serie.getTemporadas().stream()
                .map(t -> CsvUtil.unirSubcampos(String.valueOf(t.getNumeroTemporada()),
                        String.valueOf(t.getCantidadEpisodios()),
                        String.valueOf(t.getAnioEstreno()), t.getDescripcion()))
                .toList();
        return List.of(String.valueOf(serie.getCantidadTemporadas()), CsvUtil.unirItems(temporadas));
    }

    @Override
    public ContenidoAudiovisual crear(String titulo, int duracionEnMinutos, String genero, String[] campos) {
        SerieDeTV serie = new SerieDeTV(titulo, duracionEnMinutos, genero, Integer.parseInt(campos[0]));
        for (String[] t : CsvUtil.dividirItems(campos[1])) {
            serie.agregarTemporada(new Temporada(Integer.parseInt(t[0]), Integer.parseInt(t[1]),
                    Integer.parseInt(t[2]), t[3]));
        }
        return serie;
    }
}
