import java.util.Scanner;

public class Archivo {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("*** Bienvenido al programa que suma dos números ***");
        System.out.println("\nA continuación, se te pedirán dos números: ");

        System.out.print("\nIngresa el primer número: ");
        int numero1 = scanner.nextInt();

        System.out.print("\nIngresa el segundo número: ");
        int numero2 = scanner.nextInt();

        int suma = numero1 + numero2;

        System.out.println("\nLa suma es: " + suma);

        System.out.println("\nGracias por utilizar este programa");

        scanner.close();    
    }

}
