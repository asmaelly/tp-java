import java.util.Scanner;

public class Somme {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("a = ");
        int a = sc.nextInt();
        
        System.out.print("b = ");
        int b = sc.nextInt();
        
        int somme = a + b;
        System.out.println(a + " + " + b + " = " + somme);
        
        sc.close();
    }
}