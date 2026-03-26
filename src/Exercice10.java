import java.util.Scanner;

public class Exercice10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez le nombre de lignes : ");
        int lignes = scanner.nextInt();
        
        System.out.print("Entrez le nombre de colonnes : ");
        int colonnes = scanner.nextInt();
        
        int[][] matrice = new int[lignes][colonnes];
        
        System.out.println("Entrez les éléments de la matrice :");
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                System.out.print("Élément [" + i + "][" + j + "] : ");
                matrice[i][j] = scanner.nextInt();
            }
        }
        
        int[][] transposee = new int[colonnes][lignes];
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                transposee[j][i] = matrice[i][j];
            }
        }
        
        System.out.println("Matrice transposée :");
        for (int i = 0; i < colonnes; i++) {
            for (int j = 0; j < lignes; j++) {
                System.out.print(transposee[i][j] + "\t");
            }
            System.out.println();
        }
        
        scanner.close();
    }
}