import java.util.Scanner;

public class Archivo {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nIngresa el primer número: ");
        int numero1 = scanner.nextInt();

        System.out.print("\nIngresa el segundo número: ");
        int numero2 = scanner.nextInt();

        int suma = numero1 + numero2;

        System.out.print("\nLa suma es: " + suma);

        scanner.close();    
    }

}
