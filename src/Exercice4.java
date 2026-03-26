import java.util.Scanner;

public class Exercice4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez N : ");
        int N = scanner.nextInt();
        
        int somme = 0;
        int i = 1;
        
        while (i <= N) {
            somme += i;
            i++;
        }
        
        System.out.println("La somme des " + N + " premiers entiers est : " + somme);
        
        scanner.close();
    }
}