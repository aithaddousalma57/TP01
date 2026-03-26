import java.util.Scanner;

public class Exercice7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez la taille N du tableau : ");
        int N = scanner.nextInt();
        
        int[] tableau = new int[N];
        
        System.out.println("Entrez " + N + " entiers :");
        for (int i = 0; i < N; i++) {
            System.out.print("Élément " + (i+1) + " : ");
            tableau[i] = scanner.nextInt();
        }
        
        int max = tableau[0];
        for (int i = 1; i < N; i++) {
            if (tableau[i] > max) {
                max = tableau[i];
            }
        }
        
        System.out.println("Le plus grand élément est : " + max);
        
        scanner.close();
    }
}