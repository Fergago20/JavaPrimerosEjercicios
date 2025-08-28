import model.Estudiante;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Universidad Americana");
        int edad;
        edad = 19;
        System.out.println("Mi edad es" + edad);

        float promedio = 75.2f;
        System.out.printf("Tu promedio es de %f", promedio);
        String nombre;
        System.out.println("\nIngrese su nombre: ");
        nombre = input.nextLine();
        System.out.printf("Tu nombre es %s \n", nombre);

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(nombre);
        estudiante.setNota(promedio);
        estudiante.setApellido("Gomez");
        estudiante.setCarrera("Ingenieria en Sistemas");
        System.out.println(estudiante.toString());
    }
}