package uni1a.controlador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uni1a.MuestraContenidos;
import uni1a.modelo.CatalogoContenido;
import uni1a.modelo.Pelicula;

class ContenidoControllerTest {

    private CatalogoContenido catalogo;
    private RepositorioEnMemoria repositorio;

    @BeforeEach
    void preparar() {
        catalogo = new CatalogoContenido();
        repositorio = new RepositorioEnMemoria();
    }

    private void ejecutar(VistaFalsa vista) {
        new ContenidoController(catalogo, repositorio, vista).iniciar();
    }

    @Test
    void alIniciarCargaLosContenidosDelRepositorio() {
        repositorio.almacenados.add(MuestraContenidos.videojuego());
        VistaFalsa vista = new VistaFalsa("0", "n");

        ejecutar(vista);

        assertEquals(1, catalogo.cantidad());
        assertTrue(vista.mensajes.contains("Contenidos cargados: 1"));
    }

    @Test
    void agregaUnaPeliculaConActores() {
        VistaFalsa vista = new VistaFalsa(
                "3", "Titanic", "195", "Drama", "Paramount",
                "s", "Leonardo", "DiCaprio", "50", "Estadounidense",
                "n",
                "0", "n");

        ejecutar(vista);

        Pelicula pelicula = assertInstanceOf(Pelicula.class, catalogo.listar().get(0));
        assertEquals("Titanic", pelicula.getTitulo());
        assertEquals(1, pelicula.getActores().size());
    }

    @Test
    void agregaUnVideojuego() {
        VistaFalsa vista = new VistaFalsa(
                "7", "Zelda", "300", "Aventura", "Nintendo", "Switch", "Solo",
                "0", "n");

        ejecutar(vista);

        assertEquals(1, catalogo.cantidad());
        assertEquals("Zelda", catalogo.listar().get(0).getTitulo());
    }

    @Test
    void buscarMuestraSoloLasCoincidencias() {
        repositorio.almacenados.add(MuestraContenidos.pelicula());
        repositorio.almacenados.add(MuestraContenidos.documental());
        VistaFalsa vista = new VistaFalsa("2", "cosmos", "0", "n");

        ejecutar(vista);

        assertEquals(1, vista.mostrados.size());
        assertEquals("Cosmos", vista.mostrados.get(0).getTitulo());
    }

    @Test
    void datosInvalidosMuestranErrorYElProgramaContinua() {
        VistaFalsa vista = new VistaFalsa(
                "7", "Zelda", "-5", "Aventura", "Nintendo", "Switch", "Solo",
                "0", "n");

        ejecutar(vista);

        assertEquals(0, catalogo.cantidad());
        assertTrue(vista.mensajes.stream().anyMatch(m -> m.startsWith("Error:")));
    }

    @Test
    void opcionInexistenteMuestraMensaje() {
        VistaFalsa vista = new VistaFalsa("42", "0", "n");

        ejecutar(vista);

        assertTrue(vista.mensajes.contains("Opción inválida."));
    }

    @Test
    void guardarEscribeElCatalogoEnElRepositorio() {
        repositorio.almacenados.add(MuestraContenidos.serie());
        VistaFalsa vista = new VistaFalsa("8", "0", "n");

        ejecutar(vista);

        assertEquals(1, repositorio.vecesGuardado);
        assertEquals(1, repositorio.almacenados.size());
    }

    @Test
    void alSalirPuedeGuardarLosCambios() {
        repositorio.almacenados.add(MuestraContenidos.pelicula());
        VistaFalsa vista = new VistaFalsa("0", "s");

        ejecutar(vista);

        assertEquals(1, repositorio.vecesGuardado);
    }
}
