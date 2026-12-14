package J_D;
public class Asignatura extends EntidadBase {
    private String nivel;
    private String credito;
    private double hora_totale;
    private String tipo_asignatura;
    private String area_formacion;

    public Asignatura(String codigo, String nivel, String credito, double hora_totale, String tipo_asignatura, String area_formacion) {
        super(codigo);
        this.nivel = nivel;
        this.credito = credito;
        this.hora_totale = hora_totale;
        this.tipo_asignatura = tipo_asignatura;
        this.area_formacion = area_formacion;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getCredito() {
        return credito;
    }

    public void setCredito(String credito) {
        this.credito = credito;
    }

    public double getHora_totale() {
        return hora_totale;
    }

    public void setHora_totale(double hora_totale) {
        this.hora_totale = hora_totale;
    }

    public String getTipo_asignatura() {
        return tipo_asignatura;
    }

    public void setTipo_asignatura(String tipo_asignatura) {
        this.tipo_asignatura = tipo_asignatura;
    }

    public String getArea_formacion() {
        return area_formacion;
    }

    public void setArea_formacion(String area_formacion) {
        this.area_formacion = area_formacion;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Código: " + getCodigo() + " | Nivel: " + nivel + " | Horas: " + hora_totale;
    }
}
