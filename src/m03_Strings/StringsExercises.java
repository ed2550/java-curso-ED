package m03_Strings;

public class StringsExercises {
    static void main() {
        // 1. Concatena dos cadenas de texto.
        String name = "eduardo";
        String name2 = "Eduardo";

        System.out.println(name.equals(name2));
        System.out.println(name.equalsIgnoreCase(name2));

        // 2. Muestra la longitud de una cadena de texto.

        System.out.println(name.length());

        // 3. Muestra el primer y último carácter de un string.

        System.out.println(name.charAt(0));
        System.out.println(name.charAt(6));

        // 4. Convierte a mayúsculas y minúsculas un string.

        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        // 5. Comprueba si una cadena de texto contiene una palabra concreta.

        String runing = "me gusta Correr ";
        System.out.println(runing.contains("correr"));
        System.out.println(runing.toLowerCase().contains("correr"));

        // 6. Formatea un string con un entero.


        //    7. Elimina los espacios en blanco al principio y final de un string.

        String runin = "me gusta correr";
        System.out.println(runin.trim());
        System.out.println(runin.replace("", ""));


        // 8. Sustituye todos los espacios en blanco de un string por un guión (-).

        runin = "me gusta correr";
        System.out.println(runin.trim());
        System.out.println(runin.replace(" ", ""));

        // 9. Comprueba si dos strings son iguales.

        // 10. Comprueba si dos strings tienen la misma longitud.


        // 11. A partir de un string que contiene un número de teléfono con espacios (por ejemplo "123 456 789"), crea otro string sin ningún espacio.

        // 12. Dado un string que contiene una ruta de archivo con barras ("C:/Users/Alumno/Documento.txt"), obtén únicamente el nombre del archivo.
        // Pista: lastIndexOf("/")

        // 13. Toma dos strings y crea un tercero que los una con una coma en medio.

        // 14. A partir de un string "Hola Mundo", obtén el substring "Mundo".

        // 15. Comprueba si un string termina en “.jpg” (sin usar condicionales, solo devuelve true/false).
        // Pista: endsWith().

        // 16. Reemplaza todas las vocales de un string por la letra "x" usando únicamente replace().

        // 17. Dado un string que contiene varias palabras separadas por espacios, obtén solo la primera palabra.
        // Pista: indexOf(" ")

        // 18. Dado un email (ej: "persona@correo.com"), obtén el nombre de usuario (todo antes de la @).

        // 19. Toma un string cualquiera y conviértelo en la misma cadena pero con el primer carácter en mayúscula y el resto en minúscula (sin if).

        // 20. Comprueba si un string contiene otra palabra ignorando mayúsculas/minúsculas.
    }
}
