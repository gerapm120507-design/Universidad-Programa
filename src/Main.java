import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] holaaaa) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        Universidad universidad = new Universidad("Universidad Tecnologica de Torreon", "Carretera Torreon-Matamoros km. 10");

        //Listas para guardarlos antes de agregarlos
        List<Alumno>alumnos = new ArrayList<>();
        List<Materia>materias = new ArrayList<>();

        Grupo grupo1 = new Grupo(3, "C", "Matutino");
        universidad.agregarGrupo(grupo1);
        Grupo grupo2 = new Grupo(2, "E", "Matutino");
        universidad.agregarGrupo(grupo2);
        Grupo grupo3 = new Grupo(5, "A", "Matutino");
        universidad.agregarGrupo(grupo3);

        Materia materia1 = new Materia("Programación", 10, new Profesor("Fulanito", 30, "programación"));
        materias.add(materia1);
        Materia materia2 = new Materia("Matemáticas", 9, new Profesor("Carlos", 20, "matemáticas"));
        materias.add(materia2);
        Materia materia3 = new Materia("Español", 10, new Profesor("Fulanito", 30, "programación"));

        Alumno alumno1= new Alumno("25420004", "Gerardo", "Puentes", "gerapm120507@gmail.com", "Hombre", "8717565788");
        alumnos.add(alumno1);
        Alumno alumno2= new Alumno("25420005", "Leonardo", "Puentes", "Leopm110811@gmail.com", "Hombre", "8717565789");
        alumnos.add(alumno2);
        Alumno alumno3= new Alumno("25420004", "Paola", "Martinez", "karlapaola@gmail.com", "Mujer", "8714120885");
        alumnos.add(alumno3);
        Alumno alumno4= new Alumno("25420014", "Eduardo", "Dagoberto", "5551ddylyly@gmail.com", "Hombre", "8172987");
        grupo3.agregarAlumno(alumno4);
        alumno4.agegarMateria(materia3);

        do {
            try {
                System.out.println("\n----------------------Universidad----------------------");
                System.out.println("1 Agregar grupo");
                System.out.println("2.Agregar alumno");
                System.out.println("3.Agregar materia (contiene profesor)");
                System.out.println("5.Agregar alumno a un grupo");
                System.out.println("6.Agregar materia a un alumno");
                System.out.println("7.Mostrar alumnos por grupo");
                System.out.println("8.Mostrar profesor con mas materias");
                System.out.println("9.Mostrar grupo con mas alumnos");
                System.out.println("10.Mostrar toda la universidad");
                System.out.println("11.salir");
                System.out.println("Selecione una opción: ");

                opcion = teclado.nextInt();

                switch (opcion) {
                    case 1: {

                        System.out.println("Nuevo grupo");
                        System.out.println("Grado: ");
                        int grado = teclado.nextInt();
                        System.out.println("Seccion: ");
                        String seccion = teclado.next();
                        System.out.println("Turno: ");
                        String turno = teclado.next();

                        Grupo grupo = new Grupo(grado, seccion, turno);

                        universidad.agregarGrupo(grupo);

                        System.out.println("Grupo agregado");

                    }break;

                    case 2: {

                        System.out.println("Nuevo alumno");
                        System.out.println("Maticula: ");
                        String matricula = teclado.next();
                        System.out.println("Nombre: ");
                        String nombre = teclado.next();
                        System.out.println("Apellido: ");
                        String apellido = teclado.next();
                        System.out.println("Correo: ");
                        String correo = teclado.next();
                        System.out.println("Sexo: ");
                        String sexo = teclado.next();
                        System.out.println("Telefono: ");
                        String telefono = teclado.next();

                        Alumno alumno = new Alumno(matricula, nombre, apellido, correo, sexo, telefono);

                        alumnos.add(alumno);

                        System.out.println("Alumno agregado");

                    }break;

                    case 3: {

                        System.out.println("Nueva materia");
                        System.out.println("Nombre de la materia: ");
                        String nombreMateria = teclado.next();
                        System.out.println("Calficacion final: ");
                        double calificacion = teclado.nextInt();
                        System.out.println("Datos del profesor...");
                        System.out.println("Nombre: ");
                        String nombreProfesor = teclado.next();
                        System.out.println("Edad: ");
                        int edadProfesor = teclado.nextInt();
                        System.out.println("Especialidad: ");
                        String especialidad = teclado.next();

                        Profesor profesor = new Profesor(nombreProfesor, edadProfesor, especialidad);
                        Materia materia = new Materia(nombreMateria, calificacion, profesor);

                        materias.add(materia);

                        System.out.println("Materia agregada");
                    }break;

                    case 4:{
                        //Agregar metodo para agregar grupo a una univerdidad
                    break;}

                    case 5:{
                        if (universidad.getGrupos().isEmpty()){
                            System.out.println("No hay grupos");
                            break;
                        }

                        if(alumnos.isEmpty()){
                            System.out.println("No hay alumnos");
                            break;
                        }

                        System.out.println("Selecione un grupo: ");
                        for (int i = 0; i<universidad.getGrupos().size(); i++){
                            Grupo g = universidad.getGrupos().get(i);
                            System.out.println((i+1)+". "+g.getGrado()+" "+g.getSeccion());
                        }

                        int indiceGrupo = teclado.nextInt()-1;

                        System.out.println("Seleccione alumno: ");
                        for (int i =0; i<alumnos.size(); i++){
                            System.out.println((i+1)+". "+alumnos.get(i).getNombre());
                        }
                        int indiceAlumno = teclado.nextInt()-1;

                        universidad.getGrupos().get(indiceGrupo).agregarAlumno(alumnos.get(indiceAlumno));
                        System.out.println("Alumno agregado al grupo");
                    }break;

                    case 6:{
                        if (alumnos.isEmpty()){
                            System.out.println("No hay alumnos");
                            break;
                        }

                        if (materias.isEmpty()){
                            System.out.println("No hay materias");
                            break;
                        }

                        System.out.println("Seleccione alumno: ");
                        for (int i =0; i<alumnos.size(); i++){
                            System.out.println((i+1)+". "+alumnos.get(i).getNombre());
                        }
                        int indiceAlumno = teclado.nextInt()-1;

                        System.out.println("Selecione materia: ");
                        for (int i = 0; i<materias.size(); i++){
                            System.out.println((i+1)+". "+materias.get(i).getNombreMateria());
                        }
                        int indiceMateria = teclado.nextInt()-1;

                        alumnos.get(indiceAlumno).agegarMateria(materias.get(indiceMateria));
                        System.out.println("Materia asignada");

                    }break;

                    case 7: {

                        System.out.println("Alumnos por grupo");
                        universidad.mostrarAlumnosPorGrupo();

                    }
                    break;

                    case 8: {

                        System.out.println("Profesor con mas materias");
                        Profesor profesor = universidad.profesorConMasMaterias();
                        if (profesor != null) {
                            profesor.mostrarProfesor();
                        }

                    }
                    break;

                    case 9: {

                        System.out.println("Grupo con mas alumnos");
                        Grupo grupo = universidad.grupoConMasAlumnos();
                        if (grupo != null) {
                            System.out.println(grupo.getGrado() + " " + grupo.getSeccion());
                            System.out.println("Cantidad de alumnos: " + grupo.getAlumnos().size());
                        }

                    }
                    break;

                    case 10: {

                        System.out.println("Mostrar universidad");
                        universidad.mostrarUniversidad();

                    }
                    break;

                    case 11: {

                        System.out.println("Hasta pronto...");

                    }
                    break;

                    default: {
                        System.out.println("Opcion invalida");
                    }

                }
            } catch (Exception e) {
                System.out.println("Error, intenta de nuevo");
                teclado.nextLine();
            }
        } while (opcion != 11);
    }
}