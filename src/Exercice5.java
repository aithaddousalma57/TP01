import java.util.Scanner;

public class Exercice5 {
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
        
        System.out.println("Contenu du tableau :");
        for (int i = 0; i < N; i++) {
            System.out.print(tableau[i] + " ");
        }
        System.out.println();
        
        scanner.close();
    }
}