import java.util.Scanner;

public class Exercice2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez le premier nombre : ");
        int n1 = scanner.nextInt();
        
        System.out.print("Entrez le deuxième nombre : ");
        int n2 = scanner.nextInt();
        
        System.out.print("Entrez le troisième nombre : ");
        int n3 = scanner.nextInt();
        
        int max = n1;
        if (n2 > max) {
            max = n2;
        }
        if (n3 > max) {
            max = n3;
        }
        
        System.out.println("Le plus grand nombre est : " + max);
        
        scanner.close();
    }
}