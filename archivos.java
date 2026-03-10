import java.io.*;
import java.util.*;

public class archivos {

    public static void mostrarArchivo(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String archivoOriginal = "inventario.txt";
        String archivoActualizado = "inventario_actualizado.txt";

        System.out.println("Contenido original del archivo:");
        mostrarArchivo(archivoOriginal);

        System.out.print("Ingrese el nombre del producto a eliminar: ");
        String productoEliminar = sc.nextLine();

        List<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivoOriginal))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.toLowerCase().startsWith(productoEliminar.toLowerCase() + ",")) {
                    linea = "#" + linea;
                }
                lineas.add(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(archivoOriginal))) {
            for (String l : lineas) {
                pw.println(l);
            }
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo.");
        }

        System.out.println("\nArchivo con marcado de eliminación:");
        mostrarArchivo(archivoOriginal);

        try (
            BufferedReader br = new BufferedReader(new FileReader(archivoOriginal));
            PrintWriter pw = new PrintWriter(new FileWriter(archivoActualizado))
        ) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (!linea.startsWith("#")) {
                    pw.println(linea);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al crear el archivo actualizado.");
        }

        System.out.println("\nArchivo actualizado sin eliminados:");
        mostrarArchivo(archivoActualizado);

        sc.close();
    }
}
