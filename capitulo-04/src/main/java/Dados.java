import java.util.Random;

public class Dados {
    static void main() {
        String nombre = "Ana";
        System.out.println(nombre.toUpperCase());
        Random dado = new Random();
        int tiro = dado.nextInt(6) + 1;
        System.out.println("Salió: " + tiro);
    }
}
