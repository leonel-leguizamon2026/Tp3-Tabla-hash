import java.util.ArrayList;

public class Estudiante extends Persona {
    private String carrera;
    private float promedio;
    private ArrayList<Materia> materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.materias = new ArrayList<>();
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public float getPromedio() {
        return promedio;
    }

    // Métodos
    public void agregarMateria(Materia materia) {
        materias.add(materia); 
    }

    public void calcularPromedio() {
        float prom = 0;
        for (int i = 0; i < materias.size(); i++) {
            prom += materias.get(i).getCalificacion(); 
        }
        if (materias.size() > 0) {
            promedio = prom / materias.size();
        }
    }

    @Override
    public String toString() {
        return super.toString() +
               " Carrera: " + carrera +
               " Promedio: " + promedio;
    }
}