package tp2_java;

import java.util.Scanner;

public class som_diago {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Taille de la matrice : ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        
        System.out.println("Saisir les éléments :");
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                mat[i][j] = sc.nextInt();

        int diagPrinc = 0, diagSec = 0;
        for(int i=0;i<n;i++){
            diagPrinc += mat[i][i];
            diagSec += mat[i][n-1-i];
        }

        System.out.println("Valeur absolue de la différence : " + Math.abs(diagPrinc - diagSec));
        sc.close();
    }
}
