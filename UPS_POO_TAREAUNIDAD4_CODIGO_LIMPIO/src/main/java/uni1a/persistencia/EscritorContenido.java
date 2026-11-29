package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;

public interface EscritorContenido {
    void guardar(List<ContenidoAudiovisual> contenidos);
}
