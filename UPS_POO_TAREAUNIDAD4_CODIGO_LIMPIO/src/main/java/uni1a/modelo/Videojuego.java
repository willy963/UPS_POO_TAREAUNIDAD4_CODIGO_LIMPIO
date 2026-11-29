package uni1a.modelo;

import java.util.List;

public class Videojuego extends ContenidoAudiovisual {

    private String desarrollador;
    private String plataforma;
    private String modoJuego;

    public Videojuego(String titulo, int duracionEnMinutos, String genero,
                      String desarrollador, String plataforma, String modoJuego) {
        super(titulo, duracionEnMinutos, genero);
        this.desarrollador = desarrollador;
        this.plataforma = plataforma;
        this.modoJuego = modoJuego;
    }

    public String getDesarrollador() {
        return desarrollador;
    }

    public void setDesarrollador(String desarrollador) {
        this.desarrollador = desarrollador;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getModoJuego() {
        return modoJuego;
    }

    public void setModoJuego(String modoJuego) {
        this.modoJuego = modoJuego;
    }

    @Override
    public String getTipo() {
        return "videojuego";
    }

    @Override
    protected List<String> getDetallesEspecificos() {
        return List.of("Desarrollador: " + desarrollador,
                "Plataforma: " + plataforma,
                "Modo de juego: " + modoJuego);
    }
}
