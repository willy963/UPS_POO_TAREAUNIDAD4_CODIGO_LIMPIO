package uni1a.modelo;

public class Investigador extends Persona {

    private String especialidad;
    private String institucion;

    public Investigador(String nombre, String apellido, String especialidad, String institucion) {
        super(nombre, apellido);
        this.especialidad = especialidad;
        this.institucion = institucion;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " - Especialidad: " + especialidad
                + " - Institución: " + institucion;
    }
}
