package academico;

public class Estudiante extends Persona {
    private String carrera;

    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad);
        this.carrera = carrera;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " | Edad: " + edad + " | Carrera: " + carrera);
    }

    @Override
    public String getTipo() { return "Estudiante"; }
}