public class Variables {
    static void main() {
        String nombre = "Ana";
        int edad = 30;
        boolean aprendiendo = true;
        System.out.println(nombre);
        System.out.println("Hola, " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("¿Aprendiendo? " + aprendiendo);
        nombre = "Luis";
        System.out.println("Hola, " + nombre);
        saludar("Ana");
        saludar("Luis");
    }

    static void saludar(String nombre) {
        System.out.println("Bienvenido, " + nombre);
    }
}
