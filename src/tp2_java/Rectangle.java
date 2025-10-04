package tp2_java;

import java.util.Scanner;
import java.util.Stack;

public class Rectangle {

    public static int[] largestRectangleInHistogram(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int left=-1, right=-1, height=-1;

        for (int i=0; i<=heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int top = stack.pop();
                int w = stack.isEmpty() ? i : i - stack.peek() -1;
                if (heights[top]*w > maxArea) {
                    maxArea = heights[top]*w;
                    height = heights[top];
                    left = stack.isEmpty() ? 0 : stack.peek()+1;
                    right = i-1;
                }
            }
            stack.push(i);
        }
        return new int[]{maxArea, left, right, height};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre de lignes : ");
        int rows = sc.nextInt();
        
        System.out.print("Nombre de colonnes : ");
        int cols = sc.nextInt();

        int[][] mat = new int[rows][cols];
        System.out.println("Saisir la matrice binaire :");
        for (int i=0;i<rows;i++)
            for (int j=0;j<cols;j++)
                mat[i][j] = sc.nextInt();

        int[] heights = new int[cols];
        int maxArea = 0;
        int topRow=-1, leftCol=-1, bottomRow=-1, rightCol=-1;

        for (int i=0;i<rows;i++) {
            for (int j=0;j<cols;j++)
                heights[j] = (mat[i][j]==0) ? 0 : heights[j]+1;

            int[] res = largestRectangleInHistogram(heights);
            int area = res[0], l=res[1], r=res[2], h=res[3];
            if(area>maxArea){
                maxArea = area;
                topRow = i - h +1;
                bottomRow = i;
                leftCol = l;
                rightCol = r;
            }
        }

        System.out.println("Plus grand rectangle de 1 :");
        System.out.println("Top-left : ("+topRow+","+leftCol+")");
        System.out.println("Bottom-right : ("+bottomRow+","+rightCol+")");
        System.out.println("Aire : "+maxArea);

        sc.close();
    }
}
