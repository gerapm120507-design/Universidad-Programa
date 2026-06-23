import java.util.ArrayList;
import java.util.List;

public class Alumno {
    private String matricula;
    private String nombre;
    private String apellido;
    private String correo;
    private String sexo;
    private String telefono;

    private List<Materia> materias;

    public Alumno (String matricula, String nombre, String apellido, String correo, String sexo, String telefono){
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.sexo = sexo;
        this.telefono = telefono;
        this.materias = new ArrayList<>();
    }

    public void agegarMateria(Materia materia){
        materias.add(materia);
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public List<Materia> getMaterias() {
        return materias;
    }
}
