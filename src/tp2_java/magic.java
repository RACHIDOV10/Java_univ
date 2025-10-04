package tp2_java;


	import java.util.Scanner;

	public class magic {

	    public static boolean estMagique(int[][] mat) {
	        int somme = 0;
	        for(int j=0;j<3;j++) somme += mat[0][j]; // somme de la première ligne

	        for(int i=1;i<3;i++){
	            int s=0;
	            for(int j=0;j<3;j++) s += mat[i][j];
	            if(s != somme) return false;
	        }

	        for(int j=0;j<3;j++){
	            int s=0;
	            for(int i=0;i<3;i++) s += mat[i][j];
	            if(s != somme) return false;
	        }

	        int diag1 = mat[0][0] + mat[1][1] + mat[2][2];
	        int diag2 = mat[0][2] + mat[1][1] + mat[2][0];
	        if(diag1 != somme || diag2 != somme) return false;

	        return true;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[][] mat = new int[3][3];
	        System.out.println("Saisir la matrice 3x3 :");
	        for(int i=0;i<3;i++)
	            for(int j=0;j<3;j++)
	                mat[i][j] = sc.nextInt();

	        if(estMagique(mat))
	            System.out.println("La matrice est magique.");
	        else
	            System.out.println("La matrice n'est pas magique.");
	        
	        sc.close();
	    }
	}
