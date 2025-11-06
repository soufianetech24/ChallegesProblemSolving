import java.util.Scanner;

public class FacturationElectrique {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========== FACTURATION ÉLECTRIQUE ==========\n");
        System.out.print("Entrez le nombre d'unités consommées (kWh) : ");
        double consommation = scanner.nextDouble();

        // Vérifier que la consommation est positive
        if (consommation < 0) {
            System.out.println("Erreur : La consommation doit être positive.");
            scanner.close();
            return;
        }

        // Calculer le montant selon les tranches
        double montantAvantTaxe = calculerMontant(consommation);

        // Calculer la taxe (10%)
        double taxe = montantAvantTaxe * 0.10;

        // Calculer le montant total
        double montantTotal = montantAvantTaxe + taxe;

        // Afficher le détail de la facture
        afficherFacture(consommation, montantAvantTaxe, taxe, montantTotal);

        scanner.close();
    }

    // Méthode pour calculer le montant selon les tranches
    public static double calculerMontant(double consommation) {
        double montant = 0;

        if (consommation <= 100) {
            // Les 100 premières unités : 0,8 MAD
            montant = consommation * 0.8;
        } else if (consommation <= 300) {
            // Les 100 premières à 0,8 MAD + les suivantes à 1,2 MAD
            montant = (100 * 0.8) + ((consommation - 100) * 1.2);
        } else {
            // Les 100 premières à 0,8 MAD + les 200 suivantes à 1,2 MAD + le reste à 1,5 MAD
            montant = (100 * 0.8) + (200 * 1.2) + ((consommation - 300) * 1.5);
        }

        return montant;
    }

    // Méthode pour afficher le détail de la facture
    public static void afficherFacture(double consommation, double montantAvantTaxe,
                                       double taxe, double montantTotal) {
        System.out.println("\n========== DÉTAIL DE LA FACTURE ==========");
        System.out.println("Consommation : " + consommation + " kWh");
        System.out.println("Facture avant taxe : " + montantAvantTaxe + " MAD");
        System.out.println("Taxe (10%) : " + taxe + " MAD");
        System.out.println("=====================================");
        System.out.println("Facture totale : " + montantTotal + " MAD");
        System.out.println("=====================================");
    }
}
