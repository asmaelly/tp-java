import java.util.Scanner;

public class main {  // Si le fichier s'appelle main.java
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez votre nom : ");
        String nom = sc.nextLine();

        System.out.println("Bonjour " + nom + "!");
        sc.close();  // ← Important de fermer le Scanner
    }
}