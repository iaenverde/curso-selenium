# Curso de Selenium con Java desde cero

Código del curso del canal [IA en Verde](https://www.youtube.com/@IAenVerde). Cada capítulo tiene su carpeta y es un proyecto de Maven completo.

| Capítulo | Tema | Video | Código |
|---|---|---|---|
| 1 | Instalar Java, Maven e IntelliJ, y tu primera prueba | [Ver](https://youtu.be/GwJfm3-6l7o) | [capitulo-01](capitulo-01) |
| 2 | Tu primer programa en Java | [Ver](https://youtu.be/w2fFuQtpXco) | [capitulo-02](capitulo-02) |
| 3 | Variables y métodos | [Ver](https://youtu.be/E6z5z__CELw) | [capitulo-03](capitulo-03) |
| 4 | Objetos e imports | [Ver](https://youtu.be/8IKJwgYCks0) | [capitulo-04](capitulo-04) |
| 5 | Cómo está hecha una página (HTML) | [Ver](https://youtu.be/K1ZFF9fnGdA) | Sin código: [página de práctica](https://practica.iaenverde.com/formulario) |
| 6 | Selenium abre Chrome solo | [Ver](https://youtu.be/mQii6V8xusI) | [capitulo-06](capitulo-06) |
| 7 | Tu primera prueba automática: getTitle y if/else | [Ver](https://youtu.be/Jh2rSqwAEQ4) | [capitulo-07](capitulo-07) |
| 8 | Encontrar elementos: id, name, xpath y css | [Ver](https://youtu.be/Vhk40iEsdRc) | [capitulo-08](capitulo-08) |
| 9 | IA en Verde Locator: localizadores en un clic | [Ver](https://youtu.be/P1KMnFTZbTY) | [capitulo-09](capitulo-09) |
| 10 | Llenar un formulario: sendKeys, click y getText | [Ver](https://youtu.be/ALO7lC8ZEnc) | [capitulo-10](capitulo-10) |
| 11 | Esperas: implícita, explícita y prueba de login | [Ver](https://youtu.be/pF4g-P5-Lq4) | [capitulo-11](capitulo-11) |
| 12 | Errores: NoSuchElement, Timeout, ClickIntercepted y try/catch/finally | [Ver](https://youtu.be/ivk6vZsNwC0) | [capitulo-12](capitulo-12) |
| 13 | TestNG: pruebas en verde o rojo con @Test y Assert | [Ver](https://youtu.be/O6nSpWom2VQ) | [capitulo-13](capitulo-13) |

## Qué necesitas

- Windows 11 (el video lo muestra ahí)
- Google Chrome
- Java 25 (Eclipse Temurin)
- Maven 3.10.2
- IntelliJ IDEA

## Cómo correr el capítulo 1

1. Descarga el proyecto: botón **Code** y luego **Download ZIP**. Descomprímelo.
2. Abre la terminal dentro de la carpeta `capitulo-01`.
3. Escribe:

   ```
   mvn test
   ```

Se abre Chrome, llena el formulario de práctica de Selenium y se cierra. Al final debe decir **BUILD SUCCESS**.

También puedes abrir la carpeta `capitulo-01` en IntelliJ y darle al triángulo verde junto a la prueba.

## Cómo correr los capítulos 2, 3, 4, 6, 7 y 8

Abre la carpeta del capítulo en IntelliJ, entra al archivo de `src/main/java` y dale al triángulo verde junto a `main`.

## Cómo correr el capítulo 13

Abre la carpeta `capitulo-13` en IntelliJ, entra a `src/test/java/PruebasLogin.java` y dale al triángulo verde junto a la clase.

## Archivos importantes

- [`pom.xml`](capitulo-01/pom.xml): las líneas de Selenium y TestNG, listas para copiar.
- [`PrimeraPruebaTest.java`](capitulo-01/src/test/java/PrimeraPruebaTest.java): la prueba del video.

## Páginas oficiales

- [Eclipse Temurin (Java)](https://adoptium.net)
- [Maven](https://maven.apache.org/download.cgi)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/download)
- [Guía de Selenium](https://www.selenium.dev/documentation/webdriver/getting_started/)
- [selenium-java en Maven Central](https://central.sonatype.com/artifact/org.seleniumhq.selenium/selenium-java)
- [TestNG en Maven Central](https://central.sonatype.com/artifact/org.testng/testng)
