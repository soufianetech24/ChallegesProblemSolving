
import java.util.Scanner;
public class Challenge1 {
    public static void main(String[] args) {
        // Créer un objet Scanner pour lire l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);

        // Demander le nom
        System.out.print("Entrez votre nom : ");

        // Lire le nom entré
        String nom = scanner.nextLine();

        // Afficher le message de bienvenue
        System.out.println("Bonjour, " + nom + " !");

        // Fermer le scanner
        scanner.close();
        }
   }