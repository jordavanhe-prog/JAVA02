import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class Main{

   public static void main(String[] args){

      try{

         String nombreArchivo = "datos.txt";
         List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));

         for (String linea : lineas){
             if (linea.trim().isEmpty()){
                 continue;
             }

             String[] partes = linea.split(";");

              String codigo = partes[0];
              String nombre = partes[1];
              String laboratorio = partes[2];
              String cantidad = partes[3];
              String precio = partes[4];

              Medicina medicina = new Medicina(codigo, nombre, laboratorio, cantidad, precio);
   
              System.out.printf("Código: %-6s | Nombre: %-14s | Laboratorio: %-8s | Cantidad: %-4s | Precio: %-6s%n",
                  medicina.getCodigo(),
                  medicina.getNombre(),
                  medicina.getLaboratorio(),
                  medicina.getCantidad(),
                  medicina.getPrecio());

        }

   } catch (Exception e) {
       System.out.println("Error al leer los datos del archivo");
      }
   }
}

               

