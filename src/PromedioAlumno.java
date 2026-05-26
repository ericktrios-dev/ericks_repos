public class PromedioAlumno {

    public String nombre;
    public double[] calificaciones;

    public PromedioAlumno(String nombreAlumno, double[] notas) {
        nombre = nombreAlumno;
        calificaciones = notas;
    }

    public double calcularPromedio(double[] notas) {
        double suma = 0;
        for (int i = 0; i < 5; i++) {
            suma = suma + notas[i];
        }
        return suma / 5;
    }

    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) return 'F';
        else if (promedio <= 60) return 'E';
        else if (promedio <= 70) return 'D';
        else if (promedio <= 80) return 'C';
        else if (promedio <= 90) return 'B';
        else return 'A';
    }

    public void imprimirResultados(String nombreEstudiante, double promedioFinal, char letraCalificacion) {
        System.out.println("Nombre del estudiante: " + nombreEstudiante);
        System.out.println("Calificación 1: " + calificaciones[0]);
        System.out.println("Calificación 2: " + calificaciones[1]);
        System.out.println("Calificación 3: " + calificaciones[2]);
        System.out.println("Calificación 4: " + calificaciones[3]);
        System.out.println("Calificación 5: " + calificaciones[4]);
        System.out.println("Promedio: " + promedioFinal);
        System.out.println("Calificación: " + letraCalificacion);
    }

    public static void main(String[] args) {
        double[] notasAlumno = {85.0, 92.0, 78.0, 88.0, 95.0};
        PromedioAlumno estudiante = new PromedioAlumno("Luis Fernando", notasAlumno);

        double prom = estudiante.calcularPromedio(estudiante.calificaciones);
        char letra = estudiante.obtenerCalificacionFinal(prom);
        estudiante.imprimirResultados(estudiante.nombre, prom, letra);
    }
}



