# Curso de Selenium con Java desde cero

Código del curso del canal [IA en Verde](https://www.youtube.com/@IAenVerde). Cada capítulo tiene su carpeta y es un proyecto de Maven completo.

| Capítulo | Tema | Video | Código |
|---|---|---|---|
| 1 | Instalar Java, Maven e IntelliJ, y tu primera prueba | [Ver](https://www.youtube.com/@IAenVerde) | [capitulo-01](capitulo-01) |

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
