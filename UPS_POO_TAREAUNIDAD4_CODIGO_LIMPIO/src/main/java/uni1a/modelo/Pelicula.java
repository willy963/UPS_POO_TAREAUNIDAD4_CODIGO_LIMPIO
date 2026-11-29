package uni1a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {

    private String estudio;
    private final List<Actor> actores = new ArrayList<>();

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    public List<Actor> getActores() {
        return Collections.unmodifiableList(actores);
    }

    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

    @Override
    public String getTipo() {
        return "película";
    }

    @Override
    protected List<String> getDetallesEspecificos() {
        List<String> detalles = new ArrayList<>();
        detalles.add("Estudio: " + estudio);
        detalles.addAll(lineasDeLista("Actores participantes:", actores));
        return detalles;
    }
}
