package application;

//Calcula la edad de las personas en la lista segun su año de nacimiento

import java.util.ArrayList;
import java.util.List;

public class Main {

    static final int CURRENT_YEAR = 2026;
    public static void main(String[] args) {

        //Definicion de constantes para saludo
        final String GREETING_MESSAGE = "Bienvenido a un programa.";


        // Creacion de un arreglo que almace los nombres de 5 estudiantes

        String[] studentsName = {"Ana", "luis", "Maria", "Sofia", "Carlos"};

        // Crear un arreglo que almacene los años de nacimiento de 5 estúdiantes.

        int[] birthYear = {2000, 1989, 1995, 2010, 2001};

        // Lista de edades  como lista no como arreglos

        List<Integer> agesList = new ArrayList<>();

        // Mostrar los nombres de los estudiantes junto con sus edades
        for (int i = 0; i < studentsName.length; i++) {
            showMessage(studentsName[i] + "tiene " + agesList.get(i) + "años");
        }

        // Saludar y dar bienvenida

        showMessage(GREETING_MESSAGE);
        showMessage("_______________________");


    }

        // Crear un metodo que muestre el mensaje por fuera del main
    public static void showMessage(String message) {
        System.out.println(message);
    }
        // Crear un metodo para calcular la edad

    public static int calcularAge (int birthYear) {
        return CURRENT_YEAR - birthYear;
    }
    // Crear metodo para mostrar la lista de eedades a partir del año de nacimiento

    public static List<Integer> fillAgeList (int[] birthYear) {
        List<Integer> ages = new ArrayList<>();
        for (int birthYears : birthYear) {
            ages.add(calcularAge(birthYears));
        }
        return ages;
    }



}



