package uni1a.persistencia;

/** ISP: lectura y escritura son contratos separados; este los une para quien necesita ambos. */
public interface RepositorioContenido extends LectorContenido, EscritorContenido {
}
