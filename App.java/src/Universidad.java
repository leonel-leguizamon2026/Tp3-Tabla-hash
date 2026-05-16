import java.util.ArrayList;

public class Universidad {

    private String nombre;
    private String direccion;
    private ArrayList<Estudiante> estudiantes;
    private IndiceEstudiantes indice;

    public Universidad(String nombre, String direccion) {

        this.nombre = nombre;
        this.direccion = direccion;

        estudiantes = new ArrayList<>();

        indice = new IndiceEstudiantes(17, 0.7);
    }

    public void agregarEstudiante(Estudiante estudiante) {

        estudiantes.add(estudiante);

        indice.insertar(estudiante);
    }

    public void listarEstudiantes() {

        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println(estudiantes.get(i));
        }
    }

    public void buscarPorLegajo(String legajo) {

        Estudiante encontrado = indice.buscar(legajo);

        if (encontrado != null) {

            System.out.println("Legajo encontrado:");
            System.out.println(encontrado);

        } else {

            System.out.println("legajo no encontrado");
        }
    }

    public void mostrarIndice() {
        indice.mostrarTabla();
    }
}