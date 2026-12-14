package J_D;
public class Matricula extends EntidadBase {

    private String periodoAcademico;
    private String estudiante;
    private String codigo_carrera;
    private String nivel;
    private String fecha_matricula;
    private String tipo_matricula;
    private String estado;

    public Matricula(String codigo, String periodoAcademico, String estudiante, String codigo_carrera, String nivel, String fecha_matricula, String tipo_matricula, String estado) {
        super(codigo);
        this.periodoAcademico = periodoAcademico;
        this.estudiante = estudiante;
        this.codigo_carrera = codigo_carrera;
        this.nivel = nivel;
        this.fecha_matricula = fecha_matricula;
        this.tipo_matricula = tipo_matricula;
        this.estado = estado;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }

    public String getCodigo_carrera() {
        return codigo_carrera;
    }

    public void setCodigo_carrera(String codigo_carrera) {
        this.codigo_carrera = codigo_carrera;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getFecha_matricula() {
        return fecha_matricula;
    }

    public void setFecha_matricula(String fecha_matricula) {
        this.fecha_matricula = fecha_matricula;
    }

    public String getTipo_matricula() {
        return tipo_matricula;
    }

    public void setTipo_matricula(String tipo_matricula) {
        this.tipo_matricula = tipo_matricula;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Matrícula: " + getCodigo() + " | Estudiante: " + estudiante + " | Periodo: " + periodoAcademico + " | Estado: " + estado;
    }
}
