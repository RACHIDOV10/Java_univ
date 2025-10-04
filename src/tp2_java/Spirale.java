package tp2_java;

import java.util.Scanner;

public class Spirale {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Saisir n : ");
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        int val = 1, top = 0, bottom = n - 1, left = 0, right = n - 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) m[top][i] = val++;
            top++;
            for (int i = top; i <= bottom; i++) m[i][right] = val++;
            right--;
            for (int i = right; i >= left; i--) m[bottom][i] = val++;
            bottom--;
            for (int i = bottom; i >= top; i--) m[i][left] = val++;
            left++;
        }

        for (int[] row : m) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }

        sc.close();
    }
}
