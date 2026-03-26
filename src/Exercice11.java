import java.util.Scanner;

public class Exercice11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        
        System.out.println("Longueur de la chaîne : " + chaine.length());
        
        scanner.close();
    }
}