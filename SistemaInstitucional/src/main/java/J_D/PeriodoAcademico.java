package J_D;
public class PeriodoAcademico extends EntidadBase {

    private String nombre;
    private String fechaInicio;
    private String fechaFin;
    private int duracion_semanas;
    private String modalidad;
    private String estado;
    private String anio_lectivo;

    public PeriodoAcademico(String codigo, String nombre, String fechaInicio, String fechaFin, int duracion_semanas, String modalidad, String estado, String anio_lectivo) {
        super(codigo);
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.duracion_semanas = duracion_semanas;
        this.modalidad = modalidad;
        this.estado = estado;
        this.anio_lectivo = anio_lectivo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public int getDuracion_semanas() {
        return duracion_semanas;
    }

    public void setDuracion_semanas(int duracion_semanas) {
        this.duracion_semanas = duracion_semanas;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAnio_lectivo() {
        return anio_lectivo;
    }

    public void setAnio_lectivo(String anio_lectivo) {
        this.anio_lectivo = anio_lectivo;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Periodo: " + getCodigo() + " (" + nombre + ") | Del " + fechaInicio + " al " + fechaFin + " | Estado: " + estado;
    }
}
