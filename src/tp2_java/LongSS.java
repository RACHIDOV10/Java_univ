package tp2_java;

import java.util.Scanner;
public class LongSS {
	
	public static int Longest(int[] t) {
		
        int n = t.length;
        if (n == 0) return 0;

        int[] dp = new int[n];
        
        int max = 1;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (t[j] < t[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);

        System.out.print("Saisir la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        System.out.println("Saisir les " + n + " éléments : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int res = Longest(t);
        System.out.println("La longueur de la 4plus longue sous-suite croissante : " + res);

        sc.close();
    }
}