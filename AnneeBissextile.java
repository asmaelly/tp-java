import java.util.Scanner;

public class AnneeBissextile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Année = ");
        int annee = sc.nextInt();
        
        boolean bissextile = false;
        
        if (annee % 4 == 0) {
            if (annee % 100 == 0) {
                if (annee % 400 == 0) {
                    bissextile = true;
                }
            } else {
                bissextile = true;
            }
        }
        
        if (bissextile) {
            System.out.println(annee + " est une année bissextile");
        } else {
            System.out.println(annee + " n'est pas une année bissextile");
        }
        sc.close();
    }
}