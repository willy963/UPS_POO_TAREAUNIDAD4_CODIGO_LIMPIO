package uni1a.vista;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;
import uni1a.modelo.ContenidoAudiovisual;

public class VistaConsola implements VistaContenido {

    private final Scanner entrada;
    private final PrintStream salida;

    public VistaConsola(InputStream entrada, PrintStream salida) {
        this.entrada = new Scanner(entrada);
        this.salida = salida;
    }

    @Override
    public void mostrarMenu(List<String> opciones) {
        salida.println();
        salida.println("=== CONTENIDO AUDIOVISUAL ===");
        opciones.forEach(salida::println);
    }

    @Override
    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {
        if (contenidos.isEmpty()) {
            mostrarMensaje("No hay contenidos para mostrar.");
            return;
        }
        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.getDetalles().forEach(salida::println);
            salida.println();
        }
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        salida.println(mensaje);
    }

    @Override
    public String pedirTexto(String etiqueta) {
        salida.print(etiqueta + ": ");
        return entrada.nextLine().trim();
    }

    @Override
    public int pedirEntero(String etiqueta) {
        while (true) {
            try {
                return Integer.parseInt(pedirTexto(etiqueta));
            } catch (NumberFormatException e) {
                mostrarMensaje("Ingrese un número entero válido.");
            }
        }
    }

    @Override
    public boolean confirmar(String pregunta) {
        return pedirTexto(pregunta + " (s/n)").equalsIgnoreCase("s");
    }
}
