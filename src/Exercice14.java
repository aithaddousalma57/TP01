import java.util.Scanner;

public class Exercice14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        
        String chaineNettoye = chaine.replaceAll("\\s+", "").toLowerCase();
        
        String inverse = "";
        for (int i = chaineNettoye.length() - 1; i >= 0; i--) {
            inverse += chaineNettoye.charAt(i);
        }
        
        if (chaineNettoye.equals(inverse)) {
            System.out.println("La chaîne est un palindrome");
        } else {
            System.out.println("La chaîne n'est pas un palindrome");
        }
        
        scanner.close();
    }
}