package J_D;
import java.util.ArrayList;
import java.util.List;

public class SistemaInstituto {

    // Crea una lista dinámica vacía para almacenar múltiples objetos de tipo Carrera en orden
    // aumenta cada vez que se agrega un registro
    // Array: estructura de datos que funciona como una caja dividida en compartimentos numerados, 
    // para guardar varios valores del mismo tipo, bajo un solo nombre de variable.
    private List<Carrera> Carreras = new ArrayList<>();
    private List<Asignatura> Asignaturas = new ArrayList<>();
    private List<Estudiante> Estudiantes = new ArrayList<>();
    private List<Matricula> Matriculas = new ArrayList<>();
    private List<Docente> Docentes = new ArrayList<>();
    private List<Aula> Aulas = new ArrayList<>();
    private List<Horario> Horarios = new ArrayList<>();
    private List<Calificacion> Calificaciones = new ArrayList<>();
    private List<Asistencia> Asistencias = new ArrayList<>();
    private List<PeriodoAcademico> PeriodosAcademicos = new ArrayList<>();

    // Declaración de los getters de las listas de todas las entidades en el orden deseado
     public List<Carrera> getCarreras() { return Carreras; }
    public List<Asignatura> getAsignaturas() { return Asignaturas; }
    public List<Estudiante> getEstudiantes() { return Estudiantes; }
    public List<Matricula> getMatriculas() { return Matriculas; }
    public List<Docente> getDocentes() { return Docentes; }
    public List<Aula> getAulas() { return Aulas; }
    public List<Horario> getHorarios() { return Horarios; }
    public List<Calificacion> getCalificaciones() { return Calificaciones; }
    public List<Asistencia> getAsistencias() { return Asistencias; }
    public List<PeriodoAcademico> getPeriodosAcademicos() { return PeriodosAcademicos; }
}
