package J_D;
public class Calificacion extends EntidadBase {

    private String estudiante;
    private String codigo_asignatura;
    private double nota_parcial1;
    private double nota_parcial2;
    private double nota_examen;
    private double notaFinal;
    private String estado;

    public Calificacion(String codigo, String estudiante, String codigo_asignatura, double nota_parcial1, double nota_parcial2, double nota_examen, double notaFinal, String estado) {
        super(codigo);
        this.estudiante = estudiante;
        this.codigo_asignatura = codigo_asignatura;
        this.nota_parcial1 = nota_parcial1;
        this.nota_parcial2 = nota_parcial2;
        this.nota_examen = nota_examen;
        this.notaFinal = notaFinal;
        this.estado = estado;
    }

    public String getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }

    public String getCodigo_asignatura() {
        return codigo_asignatura;
    }

    public void setCodigo_asignatura(String codigo_asignatura) {
        this.codigo_asignatura = codigo_asignatura;
    }

    public double getNota_parcial1() {
        return nota_parcial1;
    }

    public void setNota_parcial1(double nota_parcial1) {
        this.nota_parcial1 = nota_parcial1;
    }

    public double getNota_parcial2() {
        return nota_parcial2;
    }

    public void setNota_parcial2(double nota_parcial2) {
        this.nota_parcial2 = nota_parcial2;
    }

    public double getNota_examen() {
        return nota_examen;
    }

    public void setNota_examen(double nota_examen) {
        this.nota_examen = nota_examen;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Registro: " + getCodigo() + " | Estudiante: " + estudiante + " | Nota Final: " + notaFinal + " (" + estado + ")";
    }
}
