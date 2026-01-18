package academico;
import java.util.ArrayList;

public class SistemaPersonas {
    public static void main(String[] args) {
        // Ejercicio 1 y 2: Colección genérica y añadir Técnico
        ArrayList<Persona> personas = new ArrayList<>();
        
        personas.add(new Estudiante("Belén", 22, "Desarrollo de Software"));
        personas.add(new Docente("Rubén", 35, "POO"));
        personas.add(new Estudiante("David", 23, "Mecánica"));
        personas.add(new Tecnico("Marcos", 40, "Soporte IT")); // Punto 2

        // Ejercicio 3: Filtrar e imprimir solo docentes
        System.out.println("=== LISTADO DE DOCENTES ===");
        for (Persona p : personas) {
            if (p instanceof Docente) {
                p.mostrarInfo();
            }
        }

      
    }
}