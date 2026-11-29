package uni1a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Colección en memoria de los contenidos del sistema. */
public class CatalogoContenido {

    private final List<ContenidoAudiovisual> contenidos = new ArrayList<>();

    public void agregar(ContenidoAudiovisual contenido) {
        contenidos.add(Objects.requireNonNull(contenido, "El contenido no puede ser nulo"));
    }

    public void reemplazarCon(List<ContenidoAudiovisual> nuevosContenidos) {
        contenidos.clear();
        nuevosContenidos.forEach(this::agregar);
    }

    public List<ContenidoAudiovisual> listar() {
        return Collections.unmodifiableList(contenidos);
    }

    public List<ContenidoAudiovisual> buscarPorTitulo(String fragmento) {
        String buscado = fragmento.trim().toLowerCase();
        return contenidos.stream()
                .filter(c -> c.getTitulo().toLowerCase().contains(buscado))
                .toList();
    }

    public int duracionTotalEnMinutos() {
        return contenidos.stream().mapToInt(ContenidoAudiovisual::getDuracionEnMinutos).sum();
    }

    public int cantidad() {
        return contenidos.size();
    }
}
