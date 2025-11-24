package m05_Structures;

import java.util.HashMap;

public class hasmapsexercises {
    public
    static void main() {

        // ENUNCIADOS NIVEL MEDIO (HASHMAP, SIN BUCLES)
// ===============================

// 1) Crea un HashMap<String, Integer> llamado "edades" que guarde la edad de
//    tres personas (por ejemplo "Ana" -> 20, "Luis" -> 25, "Marta" -> 30).
//    Muestra por pantalla la edad de "Luis" y el número total de personas
//    almacenadas usando size().

        HashMap<String, Integer> edades = new HashMap<>();

        edades.put("Ana", 30);
        edades.put("luis", 25);
        edades.put("marta", 26);
        edades.put("eduardo", 33);

        System.out.println(edades.get("luis") + " años ");
        System.out.println(edades.size());


// 2) Crea un HashMap<String, String> llamado "telefonos" que guarde el número
//    de teléfono de tres contactos. Muestra el teléfono de uno de ellos,
//    luego actualiza el teléfono de ese contacto usando put y muestra el
//    valor anterior y el nuevo.

        HashMap<String, String> telefonos = new HashMap<>();

        telefonos.put("ana", "634744029");
        telefonos.put("juan", "310506304");
        telefonos.put("pedro", "255012600");

        System.out.println(telefonos.get("juan"));


// 3) Crea un HashMap<String, Double> llamado "precios" con el precio de
//    tres productos. Calcula el precio total de la compra sumando los
//    tres valores usando get y muéstralo por pantalla.

        HashMap<String, Double> Precios = new HashMap<>();

        Precios.put("patatas", 9.5);
        Precios.put("manzana", 8.5);
        Precios.put("fresas", 5.0);


// 4) Crea un HashMap<Integer, String> llamado "salas" que asocie el número
//    de una sala con su nombre (por ejemplo 1 -> "Reuniones", 2 -> "Conferencias").
//    Elimina una de las salas usando remove y muestra el HashMap resultante
//    junto con el valor devuelto por remove (la sala eliminada).

// 5) Crea un HashMap<String, Boolean> llamado "asistencia" donde la clave
//    sea el nombre de un alumno y el valor indique si ha asistido (true/false).
//    Comprueba si un alumno concreto está en el mapa usando containsKey y
//    muestra un mensaje indicando si hay registro de su asistencia.

// 6) Crea un HashMap<String, String> llamado "usuarioRol" que asocie nombres
//    de usuario con su rol ("USER", "ADMIN", etc.). Comprueba usando
//    containsValue si existe algún usuario con el rol "ADMIN" y muestra
//    un mensaje diferente según el resultado.

// 7) Crea un HashMap<String, String> llamado "traducciones" que contenga
//    algunas palabras en inglés como clave y su traducción al español como valor.
//    Pide la traducción de una palabra concreta usando get y, si no existe
//    (get devuelve null), muestra un mensaje indicando que no se encontró.

// 8) Crea un HashMap<String, Integer> llamado "inventario" que relacione
//    el nombre de un producto con la cantidad en stock. Aumenta en 10 unidades
//    el stock de uno de los productos usando get y put, y muestra el nuevo stock.

// 9) Crea un HashMap<Integer, Double> llamado "notasExamen" que asocie el
//    número de un examen (1, 2, 3) con su nota. Calcula la nota media de los
//    tres exámenes como double y muéstrala por pantalla.

// 10) Crea un HashMap<String, String> llamado "login" donde la clave sea el
//     nombre de usuario y el valor la contraseña. Declara dos variables
//     String "usuarioIntroducido" y "passwordIntroducida" y comprueba si
//     el inicio de sesión es correcto: el usuario debe existir en el mapa
//     y la contraseña debe coincidir con la almacenada. Muestra si el login
//     es correcto o incorrecto.
    }
}
