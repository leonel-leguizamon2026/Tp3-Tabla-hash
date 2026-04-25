import java.util.ArrayList;

public class Profesor extends Persona {
    private String especialidad;
    private int aniosDeExperiencia;
    private ArrayList<Materia> materiasAsignadas;

    public Profesor(String nombre, String apellido, int edad, String documento,
                    String especialidad, int aniosDeExperiencia) {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.aniosDeExperiencia = aniosDeExperiencia;
        this.materiasAsignadas = new ArrayList<>();
    }

    public int getAniosExperiencia() {
        return aniosDeExperiencia;
    }

    public void setAñosExperiencia(int aniosDeExperiencia) {
        this.aniosDeExperiencia = aniosDeExperiencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public ArrayList<Materia> getMateriasAsignadas() {
        return materiasAsignadas;
    }

    public void asignarMateria(Materia materia) {
        materiasAsignadas.add(materia);
    }

    @Override
    public String toString() {
        return super.toString() +
               " Especialidad: " + especialidad +
               " Años de experiencia: " + aniosDeExperiencia;
    }
}