package uni1a.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import uni1a.MuestraContenidos;

class ContenidoAudiovisualTest {

    static List<ContenidoAudiovisual> contenidos() {
        return MuestraContenidos.todos();
    }

    /** LSP: cualquier subtipo funciona donde se espera un ContenidoAudiovisual. */
    @ParameterizedTest
    @MethodSource("contenidos")
    void cadaSubtipoDescribeSusDatosComunes(ContenidoAudiovisual contenido) {
        List<String> detalles = contenido.getDetalles();

        assertTrue(detalles.get(0).contains(contenido.getTipo()));
        assertTrue(detalles.contains("Título: " + contenido.getTitulo()));
        assertTrue(detalles.contains("Duración en minutos: " + contenido.getDuracionEnMinutos()));
        assertTrue(detalles.contains("Género: " + contenido.getGenero()));
    }

    @Test
    void cadaContenidoRecibeUnIdDistinto() {
        assertNotEquals(MuestraContenidos.pelicula().getId(), MuestraContenidos.pelicula().getId());
    }

    @Test
    void peliculaIncluyeEstudioYActores() {
        List<String> detalles = MuestraContenidos.pelicula().getDetalles();

        assertTrue(detalles.contains("Estudio: 20th Century Studios"));
        assertTrue(detalles.contains("- Sam Worthington - Edad: 50 - Nacionalidad: Australiano"));
    }

    @Test
    void serieIncluyeTemporadas() {
        List<String> detalles = MuestraContenidos.serie().getDetalles();

        assertTrue(detalles.contains("Cantidad de temporadas: 8"));
        assertTrue(detalles.stream().anyMatch(l -> l.startsWith("- Temporada 2")));
    }

    @Test
    void documentalIncluyeInvestigadores() {
        List<String> detalles = MuestraContenidos.documental().getDetalles();

        assertTrue(detalles.contains("Tema: Astronomy"));
        assertTrue(detalles.stream().anyMatch(l -> l.contains("Carl Sagan")));
    }

    @Test
    void rechazaTituloVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pelicula("  ", 90, "Drama", "Estudio"));
    }

    @Test
    void rechazaDuracionNoPositiva() {
        assertThrows(IllegalArgumentException.class,
                () -> new Videojuego("Juego", 0, "Aventura", "Dev", "PC", "Solo"));
    }

    @Test
    void laListaDeActoresNoSePuedeModificarDesdeFuera() {
        Pelicula pelicula = MuestraContenidos.pelicula();

        assertThrows(UnsupportedOperationException.class,
                () -> pelicula.getActores().add(new Actor("A", "B", 1, "C")));
        assertEquals(2, pelicula.getActores().size());
        assertFalse(pelicula.getActores().isEmpty());
    }
}
