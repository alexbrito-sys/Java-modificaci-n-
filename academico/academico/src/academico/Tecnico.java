package academico;

public class Tecnico extends Persona {
    private String area;

    public Tecnico(String nombre, int edad, String area) {
        super(nombre, edad);
        this.area = area;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Técnico: " + nombre + " | Edad: " + edad + " | Área: " + area);
    }

    @Override
    public String getTipo() { return "Tecnico"; }
}