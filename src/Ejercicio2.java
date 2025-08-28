import model.Coche;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Coche coche = new Coche();
        System.out.println("Digite su marca: ");
        String marca = input.nextLine();
        coche.setMarca(marca);
        System.out.println("Digite su modelo: ");
        String modelo = input.nextLine();
        coche.setModelo(modelo);
        System.out.println("Digite su año de compra");
        int ano = input.nextInt();
        coche.setAnno(ano);
        System.out.println(coche.toString());
    }
}
