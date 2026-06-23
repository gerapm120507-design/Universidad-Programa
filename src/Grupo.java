import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private int grado;
    private String seccion;
    private String turno;

    private List<Alumno> alumnos;

    public Grupo(int grado, String seccion, String turno){
        this.grado = grado;
        this.seccion = seccion;
        this.turno = turno;
        this.alumnos = new ArrayList<>();
    }

    public void agregarAlumno(Alumno alumno){
        alumnos.add(alumno);
    }

    public int getGrado() {
        return grado;
    }

    public String getSeccion() {
        return seccion;
    }

    public String getTurno() {
        return turno;
    }

    public List<Alumno> getAlumnos() {
        return alumnos;
    }
}
