import java.util.Scanner;
import java.util.ArrayList;

public class Carrera {
    private String nombre;
    private ArrayList<Estudiante> estudiantes;
    Scanner scanner = new Scanner(System.in);

    public Carrera(String nombre) {
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void agregarEstudiante(Estudiante estd) {
        estudiantes.add(estd);
    }

    public void listarEstudiantes() {
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println(estudiantes.get(i)); 
        }
    }

    public void buscarEstudiante() {
        System.out.println("Ingrese el nombre del estudiante:");
        String nombreEst = scanner.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getNombre().equalsIgnoreCase(nombreEst)) {
                System.out.println("Encontrado: " + estudiantes.get(i));
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Estudiante no encontrado");
        }
    }
}