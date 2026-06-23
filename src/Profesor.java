import java.util.Objects;

public class Profesor {
    private String nombre;
    private int edad;
    private String especialidad;

    public Profesor(String nombre, int edad, String especialidad){
        this.nombre = nombre;
        this.edad = edad;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void mostrarProfesor() {
        System.out.println("Profesor: "+nombre);
        System.out.println("Edad: "+edad);
        System.out.println("Especialidad: "+especialidad);
    }

    @Override
    public boolean equals(Object obj) {


        if (obj == null || getClass()!=obj.getClass()){  //pregunta si es del mismo objeto o si esta vacio (no se puede)
            return false;
        }

        Profesor profesor = (Profesor) obj;

        return edad == profesor.edad && Objects.equals(nombre, profesor.nombre) && Objects.equals(especialidad, profesor.especialidad); //como es int edad se compara diferente
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, edad, especialidad); //genera un numero basado en los datos como una id o algo asi, asi el hashmap puede comparar
    }
}
