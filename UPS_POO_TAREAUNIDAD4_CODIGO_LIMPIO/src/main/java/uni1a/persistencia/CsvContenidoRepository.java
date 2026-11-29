package uni1a.persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;

/** Guarda y recupera el catálogo en un archivo CSV usando los mappers inyectados (DIP). */
public class CsvContenidoRepository implements RepositorioContenido {

    private static final int CAMPOS_COMUNES = 4;
    private static final String PREFIJO_COMENTARIO = "#";
    private static final String ENCABEZADO =
            "# tipo;titulo;duracion;genero;campos especificos del tipo";

    private final Path archivo;
    private final List<ContenidoCsvMapper> mappers;

    public CsvContenidoRepository(Path archivo, List<ContenidoCsvMapper> mappers) {
        this.archivo = archivo;
        this.mappers = List.copyOf(mappers);
    }

    @Override
    public List<ContenidoAudiovisual> cargar() {
        if (!Files.exists(archivo)) {
            return new ArrayList<>();
        }
        List<String> lineas = leerLineas();
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i).trim();
            if (!linea.isEmpty() && !linea.startsWith(PREFIJO_COMENTARIO)) {
                contenidos.add(parsearLinea(linea, i + 1));
            }
        }
        return contenidos;
    }

    @Override
    public void guardar(List<ContenidoAudiovisual> contenidos) {
        List<String> lineas = new ArrayList<>();
        lineas.add(ENCABEZADO);
        contenidos.forEach(c -> lineas.add(aLinea(c)));
        escribirLineas(lineas);
    }

    private ContenidoAudiovisual parsearLinea(String linea, int numeroLinea) {
        try {
            String[] campos = CsvUtil.dividirCampos(linea);
            ContenidoCsvMapper mapper = buscarMapperPorTipo(campos[0]);
            int esperados = CAMPOS_COMUNES + mapper.cantidadCamposEspecificos();
            if (campos.length != esperados) {
                throw new IllegalArgumentException(
                        "se esperaban " + esperados + " campos y hay " + campos.length);
            }
            return mapper.crear(campos[1], Integer.parseInt(campos[2]), campos[3],
                    Arrays.copyOfRange(campos, CAMPOS_COMUNES, campos.length));
        } catch (RuntimeException e) {
            throw new RepositorioException(
                    "Línea " + numeroLinea + " inválida (" + e.getMessage() + "): " + linea, e);
        }
    }

    private String aLinea(ContenidoAudiovisual contenido) {
        ContenidoCsvMapper mapper = buscarMapperPorContenido(contenido);
        List<String> campos = new ArrayList<>();
        campos.add(mapper.tipo());
        campos.add(CsvUtil.limpiar(contenido.getTitulo()));
        campos.add(String.valueOf(contenido.getDuracionEnMinutos()));
        campos.add(CsvUtil.limpiar(contenido.getGenero()));
        campos.addAll(mapper.camposEspecificos(contenido));
        return String.join(CsvUtil.SEPARADOR_CAMPOS, campos);
    }

    private ContenidoCsvMapper buscarMapperPorTipo(String tipo) {
        return mappers.stream()
                .filter(m -> m.tipo().equalsIgnoreCase(tipo.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("tipo desconocido '" + tipo + "'"));
    }

    private ContenidoCsvMapper buscarMapperPorContenido(ContenidoAudiovisual contenido) {
        return mappers.stream()
                .filter(m -> m.soporta(contenido))
                .findFirst()
                .orElseThrow(() -> new RepositorioException(
                        "No hay mapper para " + contenido.getClass().getSimpleName()));
    }

    private List<String> leerLineas() {
        try {
            return Files.readAllLines(archivo, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RepositorioException("No se pudo leer " + archivo, e);
        }
    }

    private void escribirLineas(List<String> lineas) {
        try {
            Path directorio = archivo.toAbsolutePath().getParent();
            if (directorio != null) {
                Files.createDirectories(directorio);
            }
            Files.write(archivo, lineas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RepositorioException("No se pudo escribir " + archivo, e);
        }
    }
}
