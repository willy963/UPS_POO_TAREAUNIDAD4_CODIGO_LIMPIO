package uni1a.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {

    private int cantidadTemporadas;
    private final List<Temporada> temporadas = new ArrayList<>();

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int cantidadTemporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.cantidadTemporadas = cantidadTemporadas;
    }

    public int getCantidadTemporadas() {
        return cantidadTemporadas;
    }

    public void setCantidadTemporadas(int cantidadTemporadas) {
        this.cantidadTemporadas = cantidadTemporadas;
    }

    public List<Temporada> getTemporadas() {
        return Collections.unmodifiableList(temporadas);
    }

    public void agregarTemporada(Temporada temporada) {
        temporadas.add(temporada);
    }

    @Override
    public String getTipo() {
        return "serie de TV";
    }

    @Override
    protected List<String> getDetallesEspecificos() {
        List<String> detalles = new ArrayList<>();
        detalles.add("Cantidad de temporadas: " + cantidadTemporadas);
        detalles.addAll(lineasDeLista("Detalle de temporadas:", temporadas));
        return detalles;
    }
}
