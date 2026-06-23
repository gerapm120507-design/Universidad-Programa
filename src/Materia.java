public class Materia {
    private double calificacion;
    private String nombreMateria;

    private Profesor profesor;

    public Materia(String nombre, double calificacion, Profesor profesor) {
        this.nombreMateria = nombre;
        this.calificacion = calificacion;
        this.profesor = profesor;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public Profesor getProfesor() {
        return profesor;
    }
}
