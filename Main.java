import java.util.Scanner;

public class Main {

    public static String invertirCadena(String texto) {
        if (texto.length() <= 1) {
            return texto;
        }
        return invertirCadena(texto.substring(1)) + texto.charAt(0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String texto = sc.nextLine();
            System.out.println(invertirCadena(texto));
        }

        sc.close();
    }
}
