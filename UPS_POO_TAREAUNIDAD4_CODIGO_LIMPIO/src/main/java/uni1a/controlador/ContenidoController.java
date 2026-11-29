package uni1a.controlador;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import uni1a.modelo.Actor;
import uni1a.modelo.CatalogoContenido;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Documental;
import uni1a.modelo.Investigador;
import uni1a.modelo.Pelicula;
import uni1a.modelo.SerieDeTV;
import uni1a.modelo.Temporada;
import uni1a.modelo.Videojuego;
import uni1a.modelo.Videopodcast;
import uni1a.persistencia.RepositorioContenido;
import uni1a.persistencia.RepositorioException;
import uni1a.vista.VistaContenido;

/** Coordina modelo, persistencia y vista. Todas sus dependencias se inyectan por constructor. */
public class ContenidoController {

    private static final int OPCION_SALIR = 0;

    private record DatosBase(String titulo, int duracionEnMinutos, String genero) {
    }

    private record Opcion(String descripcion, Runnable accion) {
    }

    private final CatalogoContenido catalogo;
    private final RepositorioContenido repositorio;
    private final VistaContenido vista;
    private final Map<Integer, Opcion> opciones = new LinkedHashMap<>();

    public ContenidoController(CatalogoContenido catalogo,
                               RepositorioContenido repositorio,
                               VistaContenido vista) {
        this.catalogo = catalogo;
        this.repositorio = repositorio;
        this.vista = vista;
        registrarOpciones();
    }

    public void iniciar() {
        cargarContenidos();
        while (true) {
            vista.mostrarMenu(descripcionesDelMenu());
            int seleccion = vista.pedirEntero("Seleccione una opción");
            if (seleccion == OPCION_SALIR) {
                salir();
                return;
            }
            ejecutar(seleccion);
        }
    }

    private void registrarOpciones() {
        opciones.put(1, new Opcion("Listar contenidos", this::listarContenidos));
        opciones.put(2, new Opcion("Buscar por título", this::buscarPorTitulo));
        opciones.put(3, new Opcion("Agregar película", this::agregarPelicula));
        opciones.put(4, new Opcion("Agregar serie de TV", this::agregarSerie));
        opciones.put(5, new Opcion("Agregar documental", this::agregarDocumental));
        opciones.put(6, new Opcion("Agregar videopodcast", this::agregarVideopodcast));
        opciones.put(7, new Opcion("Agregar videojuego", this::agregarVideojuego));
        opciones.put(8, new Opcion("Guardar en archivo", this::guardarContenidos));
        opciones.put(9, new Opcion("Recargar desde archivo", this::cargarContenidos));
    }

    private List<String> descripcionesDelMenu() {
        List<String> lineas = new ArrayList<>();
        opciones.forEach((numero, opcion) -> lineas.add(numero + ". " + opcion.descripcion()));
        lineas.add(OPCION_SALIR + ". Salir");
        return lineas;
    }

    private void ejecutar(int seleccion) {
        Opcion opcion = opciones.get(seleccion);
        if (opcion == null) {
            vista.mostrarMensaje("Opción inválida.");
            return;
        }
        try {
            opcion.accion().run();
        } catch (IllegalArgumentException | RepositorioException e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }

    private void salir() {
        if (vista.confirmar("¿Guardar cambios antes de salir?")) {
            ejecutar(8);
        }
        vista.mostrarMensaje("¡Hasta luego!");
    }

    // ---- acciones de consulta y persistencia ----

    private void listarContenidos() {
        vista.mostrarContenidos(catalogo.listar());
    }

    private void buscarPorTitulo() {
        String fragmento = vista.pedirTexto("Título a buscar");
        vista.mostrarContenidos(catalogo.buscarPorTitulo(fragmento));
    }

    private void cargarContenidos() {
        try {
            catalogo.reemplazarCon(repositorio.cargar());
            vista.mostrarMensaje("Contenidos cargados: " + catalogo.cantidad());
        } catch (RepositorioException e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }

    private void guardarContenidos() {
        repositorio.guardar(catalogo.listar());
        vista.mostrarMensaje("Contenidos guardados: " + catalogo.cantidad());
    }

    // ---- acciones de alta ----

    private void agregarPelicula() {
        DatosBase base = pedirDatosBase();
        Pelicula pelicula = new Pelicula(base.titulo(), base.duracionEnMinutos(),
                base.genero(), vista.pedirTexto("Estudio"));
        while (vista.confirmar("¿Agregar un actor?")) {
            pelicula.agregarActor(pedirActor());
        }
        registrar(pelicula);
    }

    private void agregarSerie() {
        DatosBase base = pedirDatosBase();
        SerieDeTV serie = new SerieDeTV(base.titulo(), base.duracionEnMinutos(),
                base.genero(), vista.pedirEntero("Cantidad de temporadas"));
        while (vista.confirmar("¿Agregar una temporada?")) {
            serie.agregarTemporada(pedirTemporada());
        }
        registrar(serie);
    }

    private void agregarDocumental() {
        DatosBase base = pedirDatosBase();
        Documental documental = new Documental(base.titulo(), base.duracionEnMinutos(),
                base.genero(), vista.pedirTexto("Tema"));
        while (vista.confirmar("¿Agregar un investigador?")) {
            documental.agregarInvestigador(pedirInvestigador());
        }
        registrar(documental);
    }

    private void agregarVideopodcast() {
        DatosBase base = pedirDatosBase();
        registrar(new Videopodcast(base.titulo(), base.duracionEnMinutos(), base.genero(),
                vista.pedirTexto("Presentador"),
                vista.pedirTexto("Plataforma"),
                vista.pedirEntero("Episodios")));
    }

    private void agregarVideojuego() {
        DatosBase base = pedirDatosBase();
        registrar(new Videojuego(base.titulo(), base.duracionEnMinutos(), base.genero(),
                vista.pedirTexto("Desarrollador"),
                vista.pedirTexto("Plataforma"),
                vista.pedirTexto("Modo de juego")));
    }

    private void registrar(ContenidoAudiovisual contenido) {
        catalogo.agregar(contenido);
        vista.mostrarMensaje("Agregado: " + contenido.getTitulo() + " (ID " + contenido.getId() + ")");
    }

    // ---- lectura de datos desde la vista ----

    private DatosBase pedirDatosBase() {
        return new DatosBase(vista.pedirTexto("Título"),
                vista.pedirEntero("Duración en minutos"),
                vista.pedirTexto("Género"));
    }

    private Actor pedirActor() {
        return new Actor(vista.pedirTexto("Nombre"), vista.pedirTexto("Apellido"),
                vista.pedirEntero("Edad"), vista.pedirTexto("Nacionalidad"));
    }

    private Temporada pedirTemporada() {
        return new Temporada(vista.pedirEntero("Número de temporada"),
                vista.pedirEntero("Cantidad de episodios"),
                vista.pedirEntero("Año de estreno"),
                vista.pedirTexto("Descripción"));
    }

    private Investigador pedirInvestigador() {
        return new Investigador(vista.pedirTexto("Nombre"), vista.pedirTexto("Apellido"),
                vista.pedirTexto("Especialidad"), vista.pedirTexto("Institución"));
    }
}
