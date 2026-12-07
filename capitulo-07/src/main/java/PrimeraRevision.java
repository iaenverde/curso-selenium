import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrimeraRevision {
    static void main() {
        WebDriver navegador = new ChromeDriver();
        navegador.get("https://practica.iaenverde.com/formulario");
        String titulo = navegador.getTitle();
        System.out.println(titulo);
        if (titulo.equals("Formulario de práctica | Práctica IA en Verde")) {
            System.out.println("Pasó");
        } else {
            System.out.println("Falló");
        }
        navegador.quit();
    }
}
