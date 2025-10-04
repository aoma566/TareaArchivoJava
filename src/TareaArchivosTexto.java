import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class TareaArchivosTexto {

    public static void main(String[] args) {
        String nombreArchivo = "mis_notas.txt";

        
        escribirNotas(nombreArchivo);

        
        leerNotas(nombreArchivo);
    }

    
    private static void escribirNotas(String archivo) {
        
        try (FileWriter fw = new FileWriter(archivo, false);  
             PrintWriter pw = new PrintWriter(fw)) {

            
            pw.println("el amor de Dios es perfecto, siempre camiando con el.");
            pw.println("me gusta aprender cosas nuevas, y mas con esta era tecnologica.");
            pw.println("estoy aprendiendo  hacer trading, aunque ya se.");

            System.out.println(">> Escritura en archivo completada.");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }

    
    private static void leerNotas(String archivo) {
        try (FileReader fr = new FileReader(archivo);
             BufferedReader br = new BufferedReader(fr)) {

            System.out.println("\n=== Leyendo el archivo " + archivo + " ===");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
