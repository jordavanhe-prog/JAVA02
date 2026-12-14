package J_D;
public class Docente extends EntidadBase {

    private String cedula;
    private String nombre;
    private String correo;
    private String tituloProfesional;
    private String especialidad;
    private String tipoContrato;
    private String facultad;

    public Docente(String codigo, String cedula, String nombre, String correo, String tituloProfesional, String especialidad, String tipoContrato, String facultad) {
        super(codigo);
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.tituloProfesional = tituloProfesional;
        this.especialidad = especialidad;
        this.tipoContrato = tipoContrato;
        this.facultad = facultad;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTituloProfesional() {
        return tituloProfesional;
    }

    public void setTituloProfesional(String tituloProfesional) {
        this.tituloProfesional = tituloProfesional;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getFacultad() {
        return facultad;
    }

    public void setFacultad(String facultad) {
        this.facultad = facultad;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Código: " + getCodigo() + " | Docente: " + nombre + " | Título: " + tituloProfesional + " | Contrato: " + tipoContrato;
    }
}
