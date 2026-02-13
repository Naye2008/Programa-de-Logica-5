package org.generation;

/*
Crear un programa en Java que realice lo siguiente:

Crear un diccionario Español-Inglés, que contenga al menos 20 palabras (con traducción).
Utilizar un objeto HashMap para almacenar los pares de palabras.
Escoger al azar 5 palabras en español del mini diccionario.
Pedir al usuario que teclee la traducción al inglés de cada una de las palabras y comprobará si son correctas.
Al final debe mostrar por consola cuántas respuestas correctas e incorrectas tiene el usuario.

Al final de tu práctica, tienes que subir el ejercicio a tu repositorio de GitHub.

Colócalo en un repositorio llamado logica-programacion-5.
 */


import java.util.*;

public class Problema {
    public static void main(String[] args){
        // se crea un objeto HashMap
        HashMap<String, String> diccionario = new HashMap<String, String>();
        diccionario.put("Gato", "Cat");
        diccionario.put("Perro", "Dog");
        diccionario.put("Cerdo", "Pig");
        diccionario.put("Pollo", "Chicken");
        diccionario.put("Oveja", "Sheep");
        diccionario.put("Poni", "Pony");
        diccionario.put("Toro", "Bull");
        diccionario.put("Ganso", "Goose");
        diccionario.put("Caballo", "Horse");
        diccionario.put("Vaca", "Cow");
        diccionario.put("Tigre", "Tiger");
        diccionario.put("Jaguar", "Jaguar");
        diccionario.put("Panda", "Panda Bear");
        diccionario.put("Delfín", "Dolphin");
        diccionario.put("Tortuga", "Turtle");
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;
        Object[] espa = diccionario.keySet().toArray();
        List<String> palabras = new ArrayList<>();
        List<String> respuestasUsuario = new ArrayList<>();
        List<Boolean> resultados = new ArrayList<>();

        for(int i = 0; i < 5; i++){

            String palabraAleatoria = (String) espa[random.nextInt(espa.length)];
            System.out.print("Traduce la palabra " + palabraAleatoria + " al inglés: ");
            String respuesta = sc.nextLine();

            String traduccionCorrecta = diccionario.get(palabraAleatoria);
            boolean esCorrecta = respuesta.equalsIgnoreCase(traduccionCorrecta);
            if(esCorrecta){
                correctas++;
            } else {
                incorrectas++;
            }
            palabras.add(palabraAleatoria);
            respuestasUsuario.add(respuesta);
            resultados.add(esCorrecta);
        }

        // RESULTADOS FINALES
        System.out.println("------------ Resultados ----------");
        System.out.println("Aciertos: " + correctas);
        System.out.println("Errores: " + incorrectas);

        System.out.println("----------- Soluciones ------------ ");

        for(int i = 0; i < palabras.size(); i++){

            if(!resultados.get(i)){  // Solo si fue incorrecta

                System.out.println("Palabra: " + palabras.get(i));
                System.out.println("Tu respuesta: " + respuestasUsuario.get(i));
                System.out.println("Respuesta correcta: " + diccionario.get(palabras.get(i)));
                System.out.println("--------------------------------");
            }
        }





    }


}
