public class Alumno {

    // Atributos
    private String nombre;
    private double[] calificaciones; // Arreglo de 5 calificaciones

    // Constructor
    public Alumno(String nombre, double[] calificaciones) {
        this.nombre = nombre;
        this.calificaciones = calificaciones;
    }

    // Método para calcular el promedio
    public double calcularPromedio(double[] calificaciones) {
        double suma = 0;
        for (double calificacion : calificaciones) {
            suma += calificacion;
        }
        return suma / calificaciones.length;
    }

    // Método para obtener la calificación final (A-F)
    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) return 'F';
        else if (promedio <= 60) return 'E';
        else if (promedio <= 70) return 'D';
        else if (promedio <= 80) return 'C';
        else if (promedio <= 90) return 'B';
        else return 'A';
    }

    // Método para imprimir resultados
    public void imprimirResultados(String nombre, double promedio, char calificacion) {
        System.out.println("Nombre del estudiante: " + nombre);
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Calificación " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    // Método main para probar el programa
    public static void main(String[] args) {
        double[] notas = {85, 90, 78, 88, 92};
        Alumno alumno = new Alumno("Juan Pérez", notas);

        double promedio = alumno.calcularPromedio(notas);
        char calificacionFinal = alumno.obtenerCalificacionFinal(promedio);

        alumno.imprimirResultados(alumno.nombre, promedio, calificacionFinal);
    }
}
