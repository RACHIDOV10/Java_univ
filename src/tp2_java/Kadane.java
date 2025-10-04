package tp2_java;

import java.util.Scanner;

public class Kadane {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Taille du tableau :");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Saisir les éléments :");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int maxSoFar = arr[0], maxEndingHere = arr[0];
        for (int i = 1; i < n; i++) {
            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        System.out.println("Somme maximale : " + maxSoFar);
        sc.close();
    }
}
