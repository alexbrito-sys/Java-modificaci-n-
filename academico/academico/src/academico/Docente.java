package academico;

public class Docente extends Persona {
    private String materia;

    public Docente(String nombre, int edad, String materia) {
        super(nombre, edad);
        this.materia = materia;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Docente: " + nombre + " | Edad: " + edad + " | Materia: " + materia);
    }

    @Override
    public String getTipo() { return "Docente"; }
}