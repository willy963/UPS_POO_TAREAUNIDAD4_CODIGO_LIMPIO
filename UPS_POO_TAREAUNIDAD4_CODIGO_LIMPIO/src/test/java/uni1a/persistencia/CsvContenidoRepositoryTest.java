package uni1a.persistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import uni1a.MuestraContenidos;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Documental;
import uni1a.modelo.Pelicula;
import uni1a.modelo.Videojuego;

class CsvContenidoRepositoryTest {

    @TempDir
    Path directorio;

    private Path archivo;
    private CsvContenidoRepository repositorio;

    @BeforeEach
    void preparar() {
        archivo = directorio.resolve("contenidos.csv");
        repositorio = new CsvContenidoRepository(archivo, List.of(
                new PeliculaCsvMapper(), new SerieCsvMapper(), new DocumentalCsvMapper(),
                new VideopodcastCsvMapper(), new VideojuegoCsvMapper()));
    }

    /** Los IDs se reasignan al crear objetos, por eso se ignoran al comparar. */
    private static List<String> detallesSinId(ContenidoAudiovisual contenido) {
        return contenido.getDetalles().stream().filter(l -> !l.startsWith("ID:")).toList();
    }

    @Test
    void guardarYCargarConservaTodosLosDatos() {
        List<ContenidoAudiovisual> originales = MuestraContenidos.todos();

        repositorio.guardar(originales);
        List<ContenidoAudiovisual> cargados = repositorio.cargar();

        assertEquals(originales.size(), cargados.size());
        for (int i = 0; i < originales.size(); i++) {
            assertEquals(detallesSinId(originales.get(i)), detallesSinId(cargados.get(i)));
        }
    }

    @Test
    void cargarInicializaActoresEInvestigadores() {
        repositorio.guardar(MuestraContenidos.todos());
        List<ContenidoAudiovisual> cargados = repositorio.cargar();

        assertEquals(2, ((Pelicula) cargados.get(0)).getActores().size());
        assertEquals(2, ((Documental) cargados.get(2)).getInvestigadores().size());
    }

    @Test
    void archivoInexistenteDevuelveListaVacia() {
        assertTrue(repositorio.cargar().isEmpty());
    }

    @Test
    void ignoraComentariosYLineasEnBlanco() throws IOException {
        Files.write(archivo, List.of("# comentario", "", "VIDEOJUEGO;Tetris;30;Puzzle;Alexey;PC;Solo"));

        List<ContenidoAudiovisual> cargados = repositorio.cargar();

        assertEquals(1, cargados.size());
        assertEquals("Tetris", cargados.get(0).getTitulo());
    }

    @Test
    void tipoDesconocidoLanzaExcepcionConNumeroDeLinea() throws IOException {
        Files.write(archivo, List.of("# encabezado", "COMIC;Batman;10;Accion;DC"));

        RepositorioException error = assertThrows(RepositorioException.class, repositorio::cargar);

        assertTrue(error.getMessage().contains("Línea 2"));
    }

    @Test
    void cantidadDeCamposIncorrectaLanzaExcepcion() throws IOException {
        Files.write(archivo, List.of("VIDEOJUEGO;Tetris;30;Puzzle;Alexey"));

        assertThrows(RepositorioException.class, repositorio::cargar);
    }

    @Test
    void numeroInvalidoLanzaExcepcion() throws IOException {
        Files.write(archivo, List.of("VIDEOJUEGO;Tetris;treinta;Puzzle;Alexey;PC;Solo"));

        assertThrows(RepositorioException.class, repositorio::cargar);
    }

    @Test
    void losSeparadoresDelFormatoSeNeutralizanAlGuardar() {
        repositorio.guardar(List.of(new Videojuego("Mario; Bros | Deluxe", 50, "Plataformas",
                "Nintendo", "Switch", "Solo")));

        List<ContenidoAudiovisual> cargados = repositorio.cargar();

        assertEquals(1, cargados.size());
        assertEquals("Mario  Bros   Deluxe", cargados.get(0).getTitulo());
    }

    @Test
    void guardarSinMapperParaElTipoLanzaExcepcion() {
        CsvContenidoRepository sinMappers = new CsvContenidoRepository(archivo, List.of());

        assertThrows(RepositorioException.class,
                () -> sinMappers.guardar(List.of(MuestraContenidos.videojuego())));
    }
}
