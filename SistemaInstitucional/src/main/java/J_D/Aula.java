package J_D;
public class Aula extends EntidadBase {

    private String nombre;
    private String bloque;
    private int piso;
    private int capacidad;
    private String tipo;
    private String equipamiento;
    private String estado;

    public Aula(String codigo, String nombre, String bloque, int piso, int capacidad, String tipo, String equipamiento, String estado) {
        super(codigo);
        this.nombre = nombre;
        this.bloque = bloque;
        this.piso = piso;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.equipamiento = equipamiento;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getBloque() {
        return bloque;
    }

    public void setBloque(String bloque) {
        this.bloque = bloque;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso = piso;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEquipamiento() {
        return equipamiento;
    }

    public void setEquipamiento(String equipamiento) {
        this.equipamiento = equipamiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String obtenerResumen() {
        return "ID: " + getId() + " | Aula: " + getCodigo() + " (" + nombre + ") | Tipo: " + tipo + " | Capacidad: " + capacidad;
    }
}
