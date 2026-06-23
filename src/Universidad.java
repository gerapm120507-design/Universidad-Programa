import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Universidad {
    private String nomrbe;
    private String direccion;

    private List<Grupo>grupos;

    public Universidad(String nomrbe, String direccion){
        this.nomrbe = nomrbe;
        this.direccion = direccion;
        this.grupos = new ArrayList<>();
    }

    public void agregarGrupo(Grupo grupo){
        grupos.add(grupo);
    }

    public String getNomrbe() {
        return nomrbe;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<Grupo> getGrupos() {
        return grupos;
    }

    public void mostrarAlumnosPorGrupo(){
        for (Grupo grupo : grupos){
            System.out.println("\nGrupo: "+grupo.getGrado()+" "+grupo.getSeccion()+" "+grupo.getTurno());

            for (Alumno alumno : grupo.getAlumnos()){
                System.out.println(alumno.getMatricula()+" - "+alumno.getNombre()+" "+alumno.getApellido());
            }
        }
    }

    public Grupo grupoConMasAlumnos(){
        Grupo mayor = grupos.get(0);

        for (Grupo grupo : grupos){
            if (grupo.getAlumnos().size()>mayor.getAlumnos().size()){
                mayor = grupo;
            }
        }
        return mayor;
    }

    public Profesor profesorConMasMaterias(){
        Map<Profesor, Integer>contador = new HashMap<>();

        for (Grupo grupo : grupos){
            for (Alumno alumno : grupo.getAlumnos()){
                for (Materia materia : alumno.getMaterias()){
                    Profesor profesor = materia.getProfesor();

                    contador.put(profesor, contador.getOrDefault(profesor, 0)+1);
                }
            }
        }
        Profesor mayor = null;
        int cantidad = 0;

        for (Map.Entry<Profesor,Integer>entry: contador.entrySet()){ //entryset es para que se pueda recorrer el mapa de datos
            if (entry.getValue()>cantidad){
                cantidad = entry.getValue();
                mayor = entry.getKey();
            }
        }
        return mayor;
    }

    public void mostrarUniversidad() {
        System.out.println("Universidad: ");
        System.out.println("Nombre: "+nomrbe);
        System.out.println("Direccion: "+direccion);
        for (Grupo grupo : grupos){
            System.out.println("Grupo: "+grupo.getGrado()+" "+grupo.getSeccion()+" "+grupo.getTurno());
            for (Alumno alumno : grupo.getAlumnos()){
                System.out.println("Alumno: "+alumno.getNombre()+" "+alumno.getApellido());
                System.out.println("Matricula: "+alumno.getMatricula());
                for (Materia materia : alumno.getMaterias()){
                    System.out.println("Materia: "+materia.getNombreMateria());
                    System.out.println("Calificacion: "+materia.getCalificacion());
                    System.out.println("Profesor: "+materia.getProfesor().getNombre());
                }
            }
        }
    }

}
