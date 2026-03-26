import java.util.Scanner;

public class Exercice12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        
        int nombreVoyelles = 0;
        chaine = chaine.toLowerCase();
        
        for (int i = 0; i < chaine.length(); i++) {
            char c = chaine.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
                nombreVoyelles++;
            }
        }
        
        System.out.println("Nombre de voyelles : " + nombreVoyelles);
        
        scanner.close();
    }
}