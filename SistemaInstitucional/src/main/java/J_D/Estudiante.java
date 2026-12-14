package J_D;
public class Estudiante extends EntidadBase {

    private String cedula;
    private String nombre;
    private String correo;
    private String telefono;
    private String nivel;
    private String jornada;
    private String codigo_carrera;

    public Estudiante(String codigo, String cedula, String nombre, String correo, String telefono, String nivel, String jornada, String codigo_carrera) {
        super(codigo);
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.nivel = nivel;
        this.jornada = jornada;
        this.codigo_carrera = codigo_carrera;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public String getCodigo_carrera() {
        return codigo_carrera;
    }

    public void setCodigo_carrera(String codigo_carrera) {
        this.codigo_carrera = codigo_carrera;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Código: " + getCodigo() + " | Estudiante: " + nombre + " (" + cedula + ") | Nivel: " + nivel;
    }
}
