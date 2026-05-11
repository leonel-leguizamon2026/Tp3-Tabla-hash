public class Materia {
    private String nombre;
    private String codigo;
    private int creditos;
    private float calificacion;
    private Profesor profesor;

    public Materia(String nombre, String codigo, int creditos, float calificacion,Profesor profesor) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.calificacion = calificacion;
    }

    public float getCalificacion() {
        return calificacion;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return "Materia: " + nombre +
               " Codigo: " + codigo +
               " Nota: " + calificacion +
               " Profesor: " + (profesor != null ? profesor.getNombre() : "Sin asignar");
    }
}