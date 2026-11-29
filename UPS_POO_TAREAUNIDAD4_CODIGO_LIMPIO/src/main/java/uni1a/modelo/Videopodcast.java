package uni1a.modelo;

import java.util.List;

public class Videopodcast extends ContenidoAudiovisual {

    private String presentador;
    private String plataforma;
    private int episodios;

    public Videopodcast(String titulo, int duracionEnMinutos, String genero,
                        String presentador, String plataforma, int episodios) {
        super(titulo, duracionEnMinutos, genero);
        this.presentador = presentador;
        this.plataforma = plataforma;
        this.episodios = episodios;
    }

    public String getPresentador() {
        return presentador;
    }

    public void setPresentador(String presentador) {
        this.presentador = presentador;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public String getTipo() {
        return "videopodcast";
    }

    @Override
    protected List<String> getDetallesEspecificos() {
        return List.of("Presentador: " + presentador,
                "Plataforma: " + plataforma,
                "Episodios: " + episodios);
    }
}
