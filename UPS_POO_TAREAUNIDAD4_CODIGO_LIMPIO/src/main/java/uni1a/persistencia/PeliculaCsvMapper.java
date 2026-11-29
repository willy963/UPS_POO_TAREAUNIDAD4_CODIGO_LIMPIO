package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.Actor;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Pelicula;

public class PeliculaCsvMapper implements ContenidoCsvMapper {

    @Override
    public String tipo() {
        return "PELICULA";
    }

    @Override
    public boolean soporta(ContenidoAudiovisual contenido) {
        return contenido instanceof Pelicula;
    }

    @Override
    public int cantidadCamposEspecificos() {
        return 2;
    }

    @Override
    public List<String> camposEspecificos(ContenidoAudiovisual contenido) {
        Pelicula pelicula = (Pelicula) contenido;
        List<String> actores = pelicula.getActores().stream()
                .map(a -> CsvUtil.unirSubcampos(a.getNombre(), a.getApellido(),
                        String.valueOf(a.getEdad()), a.getNacionalidad()))
                .toList();
        return List.of(CsvUtil.limpiar(pelicula.getEstudio()), CsvUtil.unirItems(actores));
    }

    @Override
    public ContenidoAudiovisual crear(String titulo, int duracionEnMinutos, String genero, String[] campos) {
        Pelicula pelicula = new Pelicula(titulo, duracionEnMinutos, genero, campos[0]);
        for (String[] a : CsvUtil.dividirItems(campos[1])) {
            pelicula.agregarActor(new Actor(a[0], a[1], Integer.parseInt(a[2]), a[3]));
        }
        return pelicula;
    }
}
