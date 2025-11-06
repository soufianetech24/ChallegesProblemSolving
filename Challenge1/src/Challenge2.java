import java.util.Scanner;


public class Challenge2 {
    public static void main(String[] args) {

 // Création du scanner pour lire l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);

        // Demande du nombre
        System.out.print("Entrez un nombre : ");
         int nombre = scanner.nextInt();

        // Compte à rebours avec une boucle for
        for (int i = nombre; i >= 0; i--) {
            System.out.print(i + " ");
        }

        // Fermeture du scanner
        scanner.close();

    }
}

