import java.util.Scanner;

public class Exercice1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez un entier : ");
        int nombre = scanner.nextInt();
        
        if (nombre > 0) {
            System.out.println("Positif");
        } else if (nombre < 0) {
            System.out.println("Négatif");
        } else {
            System.out.println("Nul");
        }
        
        scanner.close();
    }
}
