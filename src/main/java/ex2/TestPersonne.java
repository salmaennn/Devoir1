package ex2;

import java.util.Scanner;

public class TestPersonne {
    public static void main(String[] args) {
        // Création du tableau de 5 étudiants
        Etudiant[] etudiants = {
            new Etudiant(1, "Alice Martin", 20, "L2"),
            new Etudiant(2, "Bob Dubois", 22, "L3"),
            new Etudiant(3, "Clara Bernard", 19, "L1"),
            new Etudiant(4, "David Leroy", 23, "Master"),
            new Etudiant(5, "Emma Petit", 21, "L2")
        };
        
        // Affichage de la liste
        System.out.println("=".repeat(50));
        System.out.println("LISTE DES ÉTUDIANTS");
        System.out.println("=".repeat(50));
        for (int i = 0; i < etudiants.length; i++) {
            System.out.println((i + 1) + ". " + etudiants[i]);
        }
        
        // Étudiant le plus âgé
        Etudiant plusAge = etudiants[0];
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getAge() > plusAge.getAge()) {
                plusAge = etudiant;
            }
        }
        System.out.println("\n" + "=".repeat(50));
        System.out.println("ÉTUDIANT LE PLUS ÂGÉ");
        System.out.println("=".repeat(50));
        System.out.println(plusAge);
        
        // Recherche par nom
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RECHERCHE D'ÉTUDIANT PAR NOM");
        System.out.println("=".repeat(50));
        System.out.print("Entrez un nom à rechercher : ");
        String nomRecherche = scanner.nextLine();
        
        boolean trouve = false;
        System.out.println("\nRésultats de la recherche pour \"" + nomRecherche + "\" :");
        for (Etudiant etudiant : etudiants) {
            if (etudiant.getNom().equalsIgnoreCase(nomRecherche)) {
                System.out.println("✓ " + etudiant);
                trouve = true;
            }
        }
        
        if (!trouve) {
            System.out.println("✗ Aucun étudiant trouvé avec ce nom.");
        }
        
        scanner.close();
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PROGRAMME TERMINÉ");
        System.out.println("=".repeat(50));
    }
}