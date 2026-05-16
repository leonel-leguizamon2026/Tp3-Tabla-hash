public class IndiceEstudiantes {

    private Estudiante[] tabla;
    private int tamaño;
    private double factorCargaMax;
    private int cantidadActual;

    public IndiceEstudiantes(int tamaño, double factorCargaMax) {

        this.tamaño = tamaño;
        this.factorCargaMax = factorCargaMax;
        this.cantidadActual = 0;

        tabla = new Estudiante[tamaño];
    }

    // FUNCION HASH
    private int hash(String clave) {

        int suma = 0;

        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }

        return suma % tamaño;
    }


    public void insertar(Estudiante e) {

        
        double factorActual = (double) cantidadActual / tamaño;

        if (factorActual >= factorCargaMax) {
            System.out.println("Factor de carga maximo alcanzado");
            return;
        }

        String legajo = e.getLegajo();

        int posicionBase = hash(legajo);

        int posicion = posicionBase;

        int i = 0;

        while (tabla[posicion] != null) {

            i++;

            posicion = (posicionBase + (i * i)) % tamaño;

            System.out.println("Colision en posicion "
                    + posicionBase +
                    " -> intento " + i +
                    " nueva posicion: " + posicion);
        }

        tabla[posicion] = e;

        cantidadActual++;

        System.out.println("Estudiante insertado en posicion: " + posicion);
    }

    



    public Estudiante buscar(String legajo) {

        int posicionBase = hash(legajo);

        int posicion = posicionBase;

        int i = 0;

        while (tabla[posicion] != null) {

            if (tabla[posicion].getLegajo().equalsIgnoreCase(legajo)) {
                return tabla[posicion];
            }

            i++;

            posicion = (posicionBase + (i * i)) % tamaño;

            if (i >= tamaño) {
                return null;
            }
        }

        return null;
    }

    // MOSTRAR TABLA
    public void mostrarTabla() {

        System.out.println("\nTABLA HASH:");

        for (int i = 0; i < tabla.length; i++) {

            System.out.print(i + ": ");

            if (tabla[i] != null) {
                System.out.println(tabla[i].getLegajo());
            } else {
                System.out.println("null");
            }
        }
    }
}