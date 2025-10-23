import java.util.Scanner;

public class TableMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("n = ");
        int n = sc.nextInt();
        
        System.out.println("Table de multiplication de " + n + " :");
        
        for (int i = 1; i <= 10; i++) {
            int resultat = n * i;
            System.out.println(n + " × " + i + " = " + resultat);
        }
        
        sc.close();
    }
}