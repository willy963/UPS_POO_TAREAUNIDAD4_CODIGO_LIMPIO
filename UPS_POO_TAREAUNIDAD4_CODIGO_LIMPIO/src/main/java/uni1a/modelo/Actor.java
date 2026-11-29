package uni1a.modelo;

public class Actor extends Persona {

    private int edad;
    private String nacionalidad;

    public Actor(String nombre, String apellido, int edad, String nacionalidad) {
        super(nombre, apellido);
        this.edad = edad;
        this.nacionalidad = nacionalidad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " - Edad: " + edad + " - Nacionalidad: " + nacionalidad;
    }
}
