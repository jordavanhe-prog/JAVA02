package J_D;
public class Horario extends EntidadBase {

    private String dia;
    private String franjaHoraria;
    private String jornada;
    private String codigo_aula;
    private String codigo_asignatura;
    private String codigo_docente;
    private String periodoAcademico;

    public Horario(String codigo, String dia, String franjaHoraria, String jornada, String codigo_aula, String codigo_asignatura, String codigo_docente, String periodoAcademico) {
        super(codigo);
        this.dia = dia;
        this.franjaHoraria = franjaHoraria;
        this.jornada = jornada;
        this.codigo_aula = codigo_aula;
        this.codigo_asignatura = codigo_asignatura;
        this.codigo_docente = codigo_docente;
        this.periodoAcademico = periodoAcademico;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getFranjaHoraria() {
        return franjaHoraria;
    }

    public void setFranjaHoraria(String franjaHoraria) {
        this.franjaHoraria = franjaHoraria;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public String getCodigo_aula() {
        return codigo_aula;
    }

    public void setCodigo_aula(String codigo_aula) {
        this.codigo_aula = codigo_aula;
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

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Horario: " + getCodigo() + " | Días: " + dia + " (" + franjaHoraria + ") | Aula: " + codigo_aula;
    }
}
