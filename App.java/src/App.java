import java.util.Scanner;
public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);




        Universidad Univ = new Universidad("Unvime", "Garcia Lorca");

        Carrera programacion = new Carrera("Programacion");

        Profesor prof1 = new Profesor("Juan", "Lopez", 35, "123453458", "Programación", 10);
        Profesor prof2 = new Profesor("Santi", "Gimenez", 35, "33445677", "Programacion", 10);


        Estudiante est1 = new Estudiante("Juan","Perez",22, "43567555","Programacion", "AB12");
        Estudiante est2 = new Estudiante("Santi","Merigo",18, "48333456","Programacion","CARP");
        Estudiante est3 = new Estudiante("Leo","Cotal",25, "40435656","Programacion", "CABJ");
        Estudiante est4 = new Estudiante("Lio","Ronaldo",33, "40434656","Programacion", "FCBA");
        Estudiante est5 = new Estudiante("Cristina","Martinez",21, "43698656","Programacion", "CARM");

        
        
        
        
        
        Materia mat1 = new Materia("Matematica", "KGB318", 4, 8.3f, prof1);
        Materia mat2 = new Materia("Diseño web", "rgb333", 5, 9.8f,prof1);
        Materia mat3 = new Materia("Algoritmos", "HHH332", 4, 4.5f,prof2);

        Personal per1 = new Personal("Laura", "Martinez", 35, "15672333", "Administración", "Secretaria", "2020");
        Personal per2 = new Personal("Miguel", "Ruiz", 45, "78599900", "Mantenimiento", "Encargado", "2015");

        
        est1.agregarMateria(mat1);
        est1.agregarMateria(mat2);
        est1.agregarMateria(mat3);

        est2.agregarMateria(mat1);
        est2.agregarMateria(mat2);
        est2.agregarMateria(mat3);

        est3.agregarMateria(mat1);
        est3.agregarMateria(mat2);
        est3.agregarMateria(mat3);

        est4.agregarMateria(mat1);
        est4.agregarMateria(mat2);
        est4.agregarMateria(mat3);

        est5.agregarMateria(mat1);
        est5.agregarMateria(mat2);
        est5.agregarMateria(mat3);


        est1.calcularPromedio();
        est2.calcularPromedio();
        est3.calcularPromedio();
        est4.calcularPromedio();
        est5.calcularPromedio();


        programacion.agregarEstudiante(est1);
        programacion.agregarEstudiante(est2);
        programacion.agregarEstudiante(est3);
        programacion.agregarEstudiante(est4);
        programacion.agregarEstudiante(est5);
        ///
        Univ.agregarEstudiante(est1);
        Univ.agregarEstudiante(est2);
        Univ.agregarEstudiante(est3);
        Univ.agregarEstudiante(est4);
        Univ.agregarEstudiante(est5);
        ////
        Univ.mostrarIndice();


        mat1.setProfesor(prof1);
        mat2.setProfesor(prof1);
        mat3.setProfesor(prof2);

        System.out.println("Estudiantes:     ");
        System.out.println("           ");
        programacion.listarEstudiantes();


         System.out.println("           ");
        System.out.println("PROFESORES:");
        System.out.println(prof1);
        System.out.println(prof2);

         System.out.println("           ");
        System.out.println("PERSONAL:");
        System.out.println(per1);
        System.out.println(per2);

        System.out.println("           ");
       System.out.println("Ingrese un legajo para buscar:");

String legajoBuscado = scanner.nextLine();

Univ.buscarPorLegajo(legajoBuscado);



    }
}