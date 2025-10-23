import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("n = ");
        int n = sc.nextInt();
        
        int etapes = 0;
        int courant = n;
        
        System.out.print("Suite : " + courant);
        
        while (courant != 1) {
            if (courant % 2 == 0) {
                courant = courant / 2;  // Pair
            } else {
                courant = 3 * courant + 1;  // Impair
            }
            etapes++;
            System.out.print(" → " + courant);
        }
        
        System.out.println("\nNombre d'étapes : " + etapes);
        
        sc.close();
    }
}