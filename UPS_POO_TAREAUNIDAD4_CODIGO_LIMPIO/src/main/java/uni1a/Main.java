package uni1a;

import java.nio.file.Path;
import java.util.List;
import uni1a.controlador.ContenidoController;
import uni1a.modelo.CatalogoContenido;
import uni1a.persistencia.ContenidoCsvMapper;
import uni1a.persistencia.CsvContenidoRepository;
import uni1a.persistencia.DocumentalCsvMapper;
import uni1a.persistencia.PeliculaCsvMapper;
import uni1a.persistencia.RepositorioContenido;
import uni1a.persistencia.SerieCsvMapper;
import uni1a.persistencia.VideojuegoCsvMapper;
import uni1a.persistencia.VideopodcastCsvMapper;
import uni1a.vista.VistaConsola;
import uni1a.vista.VistaContenido;

/** Punto de entrada: arma las dependencias y delega todo en el controlador. */
public class Main {

    private static final String ARCHIVO_POR_DEFECTO = "datos/contenidos.csv";

    public static void main(String[] args) {
        Path archivo = Path.of(args.length > 0 ? args[0] : ARCHIVO_POR_DEFECTO);

        List<ContenidoCsvMapper> mappers = List.of(
                new PeliculaCsvMapper(), new SerieCsvMapper(), new DocumentalCsvMapper(),
                new VideopodcastCsvMapper(), new VideojuegoCsvMapper());

        RepositorioContenido repositorio = new CsvContenidoRepository(archivo, mappers);
        VistaContenido vista = new VistaConsola(System.in, System.out);

        new ContenidoController(new CatalogoContenido(), repositorio, vista).iniciar();
    }
}
