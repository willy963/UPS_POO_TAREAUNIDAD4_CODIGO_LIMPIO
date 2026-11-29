package uni1a.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Base de todo contenido. El modelo solo describe sus datos: no imprime nada,
 * esa responsabilidad es de la vista.
 */
public abstract class ContenidoAudiovisual {

    private static final AtomicInteger GENERADOR_ID = new AtomicInteger();

    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = GENERADOR_ID.getAndIncrement();
        setTitulo(titulo);
        setDuracionEnMinutos(duracionEnMinutos);
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        if (duracionEnMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que cero");
        }
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    /** Nombre legible del tipo de contenido (por ejemplo, "película"). */
    public abstract String getTipo();

    /** Líneas de detalle propias de cada subtipo. */
    protected abstract List<String> getDetallesEspecificos();

    /** Template Method: detalles comunes seguidos de los específicos. */
    public final List<String> getDetalles() {
        List<String> detalles = new ArrayList<>();
        detalles.add("Detalles de " + getTipo() + ":");
        detalles.add("ID: " + id);
        detalles.add("Título: " + titulo);
        detalles.add("Duración en minutos: " + duracionEnMinutos);
        detalles.add("Género: " + genero);
        detalles.addAll(getDetallesEspecificos());
        return detalles;
    }

    protected static List<String> lineasDeLista(String encabezado, List<?> elementos) {
        List<String> lineas = new ArrayList<>();
        lineas.add(encabezado);
        for (Object elemento : elementos) {
            lineas.add("- " + elemento);
        }
        return lineas;
    }
}
