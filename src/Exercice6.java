import java.util.Scanner;

public class Exercice6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[] tableau = new int[10];
        
        System.out.println("Entrez 10 entiers :");
        for (int i = 0; i < 10; i++) {
            System.out.print("Élément " + (i+1) + " : ");
            tableau[i] = scanner.nextInt();
        }
        
        System.out.print("Entrez un nombre à rechercher : ");
        int nombreRecherche = scanner.nextInt();
        
        int position = -1;
        for (int i = 0; i < 10; i++) {
            if (tableau[i] == nombreRecherche) {
                position = i;
                break;
            }
        }
        
        if (position != -1) {
            System.out.println("Le nombre " + nombreRecherche + " est à la position " + position);
        } else {
            System.out.println("Le nombre " + nombreRecherche + " n'est pas dans le tableau");
        }
        
        scanner.close();
    }
}