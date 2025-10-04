package tp2_java;

import java.util.Scanner;

public class Permutation {

    public static boolean isCircularPermutation(int[] arr) {
        int n = arr.length;
        int index1 = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                index1 = i;
                break;
            }
        }
        if (index1 == -1) return false; 

        for (int i = 0; i < n; i++) {
            int expected = (i + 1) % n;
            if (expected == 0) expected = n;
            int current = arr[(index1 + i) % n];
            if (current != expected) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Taille du tableau : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Saisir les éléments :");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        if (isCircularPermutation(arr))
            System.out.println("Le tableau est une permutation circulaire valide.");
        else
            System.out.println("Le tableau n'est pas une permutation circulaire.");

        sc.close();
    }
}
