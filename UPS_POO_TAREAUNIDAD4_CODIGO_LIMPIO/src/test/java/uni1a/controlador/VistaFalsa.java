package uni1a.controlador;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.vista.VistaContenido;

/** Vista de prueba: responde con valores predefinidos y registra lo que se le muestra. */
class VistaFalsa implements VistaContenido {

    private final Deque<String> respuestas = new ArrayDeque<>();
    final List<String> mensajes = new ArrayList<>();
    final List<ContenidoAudiovisual> mostrados = new ArrayList<>();

    VistaFalsa(String... respuestas) {
        this.respuestas.addAll(List.of(respuestas));
    }

    @Override
    public void mostrarMenu(List<String> opciones) {
        // el menú no es relevante para las pruebas
    }

    @Override
    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {
        mostrados.addAll(contenidos);
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        mensajes.add(mensaje);
    }

    @Override
    public String pedirTexto(String etiqueta) {
        return respuestas.removeFirst();
    }

    @Override
    public int pedirEntero(String etiqueta) {
        return Integer.parseInt(respuestas.removeFirst());
    }

    @Override
    public boolean confirmar(String pregunta) {
        return respuestas.removeFirst().equalsIgnoreCase("s");
    }
}
