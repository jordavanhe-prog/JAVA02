package J_D;
public class Asistencia extends EntidadBase {

    private String fecha;
    private String hora_registro;
    private String codigo_estudiante;
    private String codigo_asignatura;
    private String codigo_docente;
    private String estado;
    private String observacion;

    public Asistencia(String codigo, String fecha, String hora_registro, String codigo_estudiante, String codigo_asignatura, String codigo_docente, String estado, String observacion) {
        super(codigo);
        this.fecha = fecha;
        this.hora_registro = hora_registro;
        this.codigo_estudiante = codigo_estudiante;
        this.codigo_asignatura = codigo_asignatura;
        this.codigo_docente = codigo_docente;
        this.estado = estado;
        this.observacion = observacion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora_registro() {
        return hora_registro;
    }

    public void setHora_registro(String hora_registro) {
        this.hora_registro = hora_registro;
    }

    public String getCodigo_estudiante() {
        return codigo_estudiante;
    }

    public void setCodigo_estudiante(String codigo_estudiante) {
        this.codigo_estudiante = codigo_estudiante;
    }

    public String getCodigo_asignatura() {
        return codigo_asignatura;
    }

    public void setCodigo_asignatura(String codigo_asignatura) {
        this.codigo_asignatura = codigo_asignatura;
    }

    public String getCodigo_docente() {
        return codigo_docente;
    }

    public void setCodigo_docente(String codigo_docente) {
        this.codigo_docente = codigo_docente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Asistencia: " + getCodigo() + " | Estudiante: " + codigo_estudiante + " | Fecha: " + fecha + " | Estado: " + estado;
    }
}
