package uni1a.vista;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;

/** Contrato de la vista: el controlador depende de esta abstracción, no de la consola. */
public interface VistaContenido {

    void mostrarMenu(List<String> opciones);

    void mostrarContenidos(List<ContenidoAudiovisual> contenidos);

    void mostrarMensaje(String mensaje);

    String pedirTexto(String etiqueta);

    int pedirEntero(String etiqueta);

    boolean confirmar(String pregunta);
}
