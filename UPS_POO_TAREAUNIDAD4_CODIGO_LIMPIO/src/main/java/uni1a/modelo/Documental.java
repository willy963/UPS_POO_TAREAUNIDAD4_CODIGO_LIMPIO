package uni1a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Documental extends ContenidoAudiovisual {

    private String tema;
    private final List<Investigador> investigadores = new ArrayList<>();

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public List<Investigador> getInvestigadores() {
        return Collections.unmodifiableList(investigadores);
    }

    public void agregarInvestigador(Investigador investigador) {
        investigadores.add(investigador);
    }

    @Override
    public String getTipo() {
        return "documental";
    }

    @Override
    protected List<String> getDetallesEspecificos() {
        List<String> detalles = new ArrayList<>();
        detalles.add("Tema: " + tema);
        detalles.addAll(lineasDeLista("Investigadores participantes:", investigadores));
        return detalles;
    }
}
