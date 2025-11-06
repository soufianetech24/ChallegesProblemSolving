import java.util.Scanner;

public class Challenge4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double solde = 5000.0;
        int choix;

        while (true) {
            System.out.println("\n========== DISTRIBUTEUR AUTOMATIQUE ==========");
            System.out.println("1. Consulter le solde");
            System.out.println("2. Dépôt");
            System.out.println("3. Retrait");
            System.out.println("4. Quitter");
            System.out.print("Entrez votre choix : ");

            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("\nVotre solde actuel : " + solde + "DH");
                    break;
                case 2:
                    System.out.print("Entrez le montant à déposer : ");
                    double depot = scanner.nextDouble();
                    if (depot > 0) {
                        solde += depot;
                        System.out.println("Dépôt effectué avec succès.");
                        System.out.println("Nouveau solde : " + solde + "€");
                    } else {
                        System.out.println("Erreur : Le montant doit être positif.");
                    }
                    break;
                case 3:
                    System.out.print("Entrez le montant à retirer : ");
                    double retrait = scanner.nextDouble();
                    if (retrait > 0 && retrait <= solde) {
                        solde -= retrait;
                        System.out.println("Retrait effectué avec succès.");
                        System.out.println("Nouveau solde : " + solde + "€");
                    } else if (retrait > solde) {
                        System.out.println("Erreur : Solde insuffisant.");
                    } else {
                        System.out.println("Erreur : Le montant doit être positif.");
                    }
                    break;
                case 4:
                    System.out.println("Merci d'avoir utilisé notre distributeur. Au revoir !");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Choix invalide. Veuillez entrer un numéro entre 1 et 4.");
            }
        }
    }
}