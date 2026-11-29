package uni1a.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uni1a.MuestraContenidos;

class CatalogoContenidoTest {

    private CatalogoContenido catalogo;

    @BeforeEach
    void preparar() {
        catalogo = new CatalogoContenido();
        MuestraContenidos.todos().forEach(catalogo::agregar);
    }

    @Test
    void agregaYListaContenidos() {
        assertEquals(5, catalogo.cantidad());
        assertEquals(5, catalogo.listar().size());
    }

    @Test
    void buscaPorTituloSinDistinguirMayusculas() {
        assertEquals(1, catalogo.buscarPorTitulo("avATar").size());
        assertEquals("Cosmos", catalogo.buscarPorTitulo("cos").get(0).getTitulo());
    }

    @Test
    void busquedaSinCoincidenciasDevuelveListaVacia() {
        assertTrue(catalogo.buscarPorTitulo("inexistente").isEmpty());
    }

    @Test
    void sumaLaDuracionTotal() {
        assertEquals(125 + 60 + 45 + 40 + 120, catalogo.duracionTotalEnMinutos());
    }

    @Test
    void reemplazarDescartaLosContenidosAnteriores() {
        catalogo.reemplazarCon(java.util.List.of(MuestraContenidos.videojuego()));

        assertEquals(1, catalogo.cantidad());
    }

    @Test
    void noAceptaContenidoNulo() {
        assertThrows(NullPointerException.class, () -> catalogo.agregar(null));
    }
}
