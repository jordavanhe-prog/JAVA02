package J_D;
// Creación de la clase padre abstracta (Encapsulada, con validación centralizada y método abstracto), 
// que obligan a las clases hijas a mostrar su información de forma ordenada sin repetir el código.
// Método abstracto, declara una clase padre sin cuerpo ni código interno.
public abstract class EntidadBase {

//                 Creación de una variable numerica compartida por toda la clase que actua 
//                 como memoria central, llevando la cuenta de los registros.
    private static int contadorIds = 0;

    private int id;
    private String codigo;

// Constructor para nuevos registros 
    public EntidadBase(String codigo){

//      Incrementa y asigna 1, 2, 3...
        this.id = ++contadorIds; 
        setCodigo(codigo);
    }


// Método para sincronizar el contador al leer los datos existendes del JSON
    public static void actualizarContador(int ultimoIdRegistrado){
        if (ultimoIdRegistrado > contadorIds){
            contadorIds = ultimoIdRegistrado;
        }
    }

    public int getId(){
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo(){
        return codigo;
    }

    public void setCodigo(String codigo){

//                             -elimina los espacios en blanco al inicio o final del texto.
//                                        -esta vacío? devuelve true si la logintus es 0 y 
//                                         false si tiene al menos una letra.    
            if(codigo == null || codigo.trim().isEmpty()){

//          lanzar nuevo Excepción de arguemnto ilegal
//          detiene la ejecuión de un método y lanza un error controlado, e informa
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo;
    }

public abstract String obtenerResumen();

}