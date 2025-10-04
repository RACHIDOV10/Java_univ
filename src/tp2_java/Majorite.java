package tp2_java;

import java.util.Scanner;

public class Majorite {
    public static int majorite(int[] arr) {
        int count = 0, candidate = -1;
        for (int x : arr) {
            if (count == 0) candidate = x;
            count += (x == candidate) ? 1 : -1;
        }
        count = 0;
        for (int x : arr) if (x == candidate) count++;
        return (count > arr.length / 2) ? candidate : -1;
    }

    public static void main(String[] args) {
    	
    	
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println(majorite(arr));
        sc.close();
    }
}
