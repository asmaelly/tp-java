import java.util.Scanner; 

public class Fact { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("n = "); 
        int n = sc.nextInt(); 
        long fact = 1L; 
        
        // Calcul de la factorielle avec une boucle for
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        
        System.out.println("n! = " + fact); 
        sc.close(); 
    } 
}