package uni1a.persistencia;

import java.util.List;
import uni1a.modelo.ContenidoAudiovisual;
import uni1a.modelo.Documental;
import uni1a.modelo.Investigador;

public class DocumentalCsvMapper implements ContenidoCsvMapper {

    @Override
    public String tipo() {
        return "DOCUMENTAL";
    }

    @Override
    public boolean soporta(ContenidoAudiovisual contenido) {
        return contenido instanceof Documental;
    }

    @Override
    public int cantidadCamposEspecificos() {
        return 2;
    }

    @Override
    public List<String> camposEspecificos(ContenidoAudiovisual contenido) {
        Documental documental = (Documental) contenido;
        List<String> investigadores = documental.getInvestigadores().stream()
                .map(i -> CsvUtil.unirSubcampos(i.getNombre(), i.getApellido(),
                        i.getEspecialidad(), i.getInstitucion()))
                .toList();
        return List.of(CsvUtil.limpiar(documental.getTema()), CsvUtil.unirItems(investigadores));
    }

    @Override
    public ContenidoAudiovisual crear(String titulo, int duracionEnMinutos, String genero, String[] campos) {
        Documental documental = new Documental(titulo, duracionEnMinutos, genero, campos[0]);
        for (String[] i : CsvUtil.dividirItems(campos[1])) {
            documental.agregarInvestigador(new Investigador(i[0], i[1], i[2], i[3]));
        }
        return documental;
    }
}
