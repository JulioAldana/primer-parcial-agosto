import java.util.ArrayList;
import java.util.Scanner;

// Clase que guarda un estudiante
class Estudiante {
    String codigo;
    String nombre;
    String apellido;

    public Estudiante(String codigo, String nombre, String apellido) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String mostrar() {
        return "Estudiante: " + codigo + ", " + nombre + " " + apellido;
    }
}

// Clase que guarda un grado
class Grado {
    String codigoGrado;
    String descripcion;

    public Grado(String codigoGrado, String descripcion) {
        this.codigoGrado = codigoGrado;
        this.descripcion = descripcion;
    }

    public String mostrar() {
        return "Grado: " + codigoGrado + ", " + descripcion;
    }
}

// Clase que guarda una sección
class Seccion {
    String codigoSeccion;
    String descripcion;

    public Seccion(String codigoSeccion, String descripcion) {
        this.codigoSeccion = codigoSeccion;
        this.descripcion = descripcion;
    }

    public String mostrar() {
        return "Sección: " + codigoSeccion + ", " + descripcion;
    }
}

// Clase que guarda una inscripción (relaciona todo)
class Inscripcion {
    Estudiante estudiante;
    Grado grado;
    Seccion seccion;

    public Inscripcion(Estudiante estudiante, Grado grado, Seccion seccion) {
        this.estudiante = estudiante;
        this.grado = grado;
        this.seccion = seccion;
    }

    public String mostrar() {
        return "Inscripción: " + estudiante.mostrar() + " | " + grado.mostrar() + " | " + seccion.mostrar();
    }
}

public class SistemaSimpleColegio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Listas para guardar datos
        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        ArrayList<Grado> grados = new ArrayList<>();
        ArrayList<Seccion> secciones = new ArrayList<>();
        ArrayList<Inscripcion> inscripciones = new ArrayList<>();

        // Registrar un estudiante
        System.out.println("REGISTRO DE ESTUDIANTE");
        System.out.print("Escribe el código del estudiante: ");
        String codigoEstudiante = scanner.nextLine();
        System.out.print("Escribe el nombre del estudiante: ");
        String nombreEstudiante = scanner.nextLine();
        System.out.print("Escribe el apellido del estudiante: ");
        String apellidoEstudiante = scanner.nextLine();
        Estudiante estudiante = new Estudiante(codigoEstudiante, nombreEstudiante, apellidoEstudiante);
        estudiantes.add(estudiante);
        System.out.println("¡Estudiante guardado!");

        // Registrar un grado
        System.out.println("\nREGISTRO DE GRADO");
        System.out.print("Escribe el código del grado: ");
        String codigoGrado = scanner.nextLine();
        System.out.print("Escribe la descripción del grado: ");
        String descripcionGrado = scanner.nextLine();
        Grado grado = new Grado(codigoGrado, descripcionGrado);
        grados.add(grado);
        System.out.println("¡Grado guardado!");

        // Registrar una sección
        System.out.println("\nREGISTRO DE SECCIÓN");
        System.out.print("Escribe el código de la sección: ");
        String codigoSeccion = scanner.nextLine();
        System.out.print("Escribe la descripción de la sección: ");
        String descripcionSeccion = scanner.nextLine();
        Seccion seccion = new Seccion(codigoSeccion, descripcionSeccion);
        secciones.add(seccion);
        System.out.println("¡Sección guardada!");

        // Registrar una inscripción
        System.out.println("\nREGISTRO DE INSCRIPCIÓN");
        Inscripcion inscripcion = new Inscripcion(estudiante, grado, seccion);
        inscripciones.add(inscripcion);
        System.out.println("¡Inscripción guardada!");

        // Mostrar todo
        System.out.println("\n=== DATOS GUARDADOS ===");
        for (Estudiante e : estudiantes) {
            System.out.println(e.mostrar());
        }
        for (Grado g : grados) {
            System.out.println(g.mostrar());
        }
        for (Seccion s : secciones) {
            System.out.println(s.mostrar());
        }
        for (Inscripcion i : inscripciones) {
            System.out.println(i.mostrar());
        }

        scanner.close();
    }
}