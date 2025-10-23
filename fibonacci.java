import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nombre de termes k = ");
        int k = sc.nextInt();
        
        if (k <= 0) {
            System.out.println("k doit être positif");
        } else if (k == 1) {
            System.out.println("0");
        } else if (k == 2) {
            System.out.println("0, 1");
        } else {
            long a = 0, b = 1;
            System.out.print("0, 1");
            
            for (int i = 3; i <= k; i++) {
                long c = a + b;
                System.out.print(", " + c);
                a = b;
                b = c;
            }
            System.out.println();
        }
        
        sc.close();
    }
}