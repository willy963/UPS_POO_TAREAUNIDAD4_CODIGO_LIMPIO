package uni1a.controlador;

import java.util.ArrayList;
import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.persistencia.RepositorioContenido;

/** Doble de prueba que evita tocar el sistema de archivos. */
class RepositorioEnMemoria implements RepositorioContenido {

    List<ContenidoAudiovisual> almacenados = new ArrayList<>();
    int vecesGuardado = 0;

    @Override
    public List<ContenidoAudiovisual> cargar() {
        return new ArrayList<>(almacenados);
    }

    @Override
    public void guardar(List<ContenidoAudiovisual> contenidos) {
        almacenados = new ArrayList<>(contenidos);
        vecesGuardado++;
    }
}
