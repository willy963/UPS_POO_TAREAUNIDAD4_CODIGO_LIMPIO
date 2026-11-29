package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;

/**
 * Convierte un tipo concreto de contenido desde/hacia CSV.
 * OCP: un nuevo tipo de contenido se soporta agregando un mapper, sin tocar el repositorio.
 */
public interface ContenidoCsvMapper {

    /** Etiqueta que identifica el tipo en la primera columna del archivo. */
    String tipo();

    boolean soporta(ContenidoAudiovisual contenido);

    int cantidadCamposEspecificos();

    List<String> camposEspecificos(ContenidoAudiovisual contenido);

    ContenidoAudiovisual crear(String titulo, int duracionEnMinutos, String genero, String[] campos);
}
