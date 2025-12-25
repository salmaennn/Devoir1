package ex4;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class GestionEtudiants {
    // Classe interne Etudiant (compatible avec ex2.Etudiant)
    public static class Etudiant {
        private int id;
        private String nom;
        private int age;
        private String niveau;
        
        public Etudiant(int id, String nom, int age, String niveau) {
            this.id = id;
            this.nom = nom;
            this.age = age;
            this.niveau = niveau;
        }
        
        public int getId() { return id; }
        public String getNom() { return nom; }
        public int getAge() { return age; }
        public String getNiveau() { return niveau; }
        
        @Override
        public String toString() {
            return String.format("%-4d | %-20s | %-3d | %-10s", id, nom, age, niveau);
        }
        
        public String toCSV() {
            return id + ",\"" + nom + "\"," + age + "," + niveau;
        }
        
        public String toJSON() {
            return String.format(
                "  {\"id\": %d, \"nom\": \"%s\", \"age\": %d, \"niveau\": \"%s\"}",
                id, nom, age, niveau
            );
        }
    }
    
    private List<Etudiant> etudiants = new ArrayList<>();
    private final String DOSSIER_DATA = "data";
    private final String FICHIER_TXT = DOSSIER_DATA + "/etudiants.txt";
    private final String FICHIER_CSV = DOSSIER_DATA + "/etudiants.csv";
    private final String FICHIER_JSON = DOSSIER_DATA + "/etudiants.json";
    private final Scanner scanner = new Scanner(System.in);
    
    public GestionEtudiants() {
        initialiserDossierData();
        chargerDonnees();
    }
    
    private void initialiserDossierData() {
        File dossier = new File(DOSSIER_DATA);
        if (!dossier.exists()) {
            if (dossier.mkdirs()) {
                System.out.println("✓ Dossier 'data' créé avec succès.");
            }
        }
    }
    
    private void chargerDonnees() {
        try {
            Path chemin = Paths.get(FICHIER_TXT);
            if (Files.exists(chemin)) {
                List<String> lignes = Files.readAllLines(chemin);
                System.out.println("\n" + "=".repeat(60));
                System.out.println("CHARGEMENT DES DONNÉES DEPUIS LE FICHIER");
                System.out.println("=".repeat(60));
                
                for (String ligne : lignes) {
                    if (!ligne.trim().isEmpty()) {
                        String[] parties = ligne.split(";");
                        if (parties.length == 4) {
                            try {
                                int id = Integer.parseInt(parties[0].trim());
                                String nom = parties[1].trim();
                                int age = Integer.parseInt(parties[2].trim());
                                String niveau = parties[3].trim();
                                
                                etudiants.add(new Etudiant(id, nom, age, niveau));
                                System.out.println("✓ Chargé: " + nom);
                            } catch (NumberFormatException e) {
                                System.out.println("✗ Ligne ignorée (format incorrect): " + ligne);
                            }
                        }
                    }
                }
                System.out.println("✓ " + etudiants.size() + " étudiants chargés avec succès.");
            } else {
                System.out.println("\n⚠ Fichier '" + FICHIER_TXT + "' non trouvé.");
                System.out.println("Création de données d'exemple...");
                creerDonneesExemple();
                sauvegarderTXT();
            }
        } catch (IOException e) {
            System.out.println("✗ Erreur lors du chargement: " + e.getMessage());
            creerDonneesExemple();
        }
    }
    
    private void creerDonneesExemple() {
        etudiants.clear();
        etudiants.addAll(Arrays.asList(
            new Etudiant(1, "Alice Martin", 19, "L2"),
            new Etudiant(2, "Bob Dubois", 22, "L3"),
            new Etudiant(3, "Clara Bernard", 21, "L1"),
            new Etudiant(4, "David Leroy", 25, "Master"),
            new Etudiant(5, "Emma Petit", 18, "L2"),
            new Etudiant(6, "Frank Moreau", 23, "L3"),
            new Etudiant(7, "Sophie Roux", 20, "L1"),
            new Etudiant(8, "Thomas Blanc", 24, "Master")
        ));
        System.out.println("✓ " + etudiants.size() + " étudiants d'exemple créés.");
    }
    
    private void afficherMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("GESTION DES ÉTUDIANTS - MENU PRINCIPAL");
        System.out.println("=".repeat(60));
        System.out.println("1. Afficher tous les étudiants");
        System.out.println("2. Filtrer les étudiants (âge > 20)");
        System.out.println("3. Trier les étudiants par nom");
        System.out.println("4. Ajouter un nouvel étudiant");
        System.out.println("5. Rechercher un étudiant par nom");
        System.out.println("6. Sauvegarder dans etudiants.txt");
        System.out.println("7. Exporter en CSV");
        System.out.println("8. Exporter en JSON");
        System.out.println("9. Statistiques");
        System.out.println("0. Quitter");
        System.out.println("=".repeat(60));
        System.out.print("Votre choix : ");
    }
    
    public void demarrer() {
        boolean continuer = true;
        
        while (continuer) {
            afficherMenu();
            
            try {
                int choix = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choix) {
                    case 1 -> afficherTous();
                    case 2 -> filtrerAgeSup20();
                    case 3 -> trierParNom();
                    case 4 -> ajouterEtudiant();
                    case 5 -> rechercherParNom();
                    case 6 -> sauvegarderTXT();
                    case 7 -> exporterCSV();
                    case 8 -> exporterJSON();
                    case 9 -> afficherStatistiques();
                    case 0 -> {
                        continuer = false;
                        System.out.println("\nMerci d'avoir utilisé le programme. Au revoir !");
                    }
                    default -> System.out.println("\n✗ Choix invalide ! Veuillez choisir entre 0 et 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\n✗ Veuillez entrer un nombre valide !");
            }
        }
        scanner.close();
    }
    
    private void afficherTous() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("LISTE COMPLÈTE DES ÉTUDIANTS (" + etudiants.size() + " étudiants)");
        System.out.println("=".repeat(70));
        System.out.printf("%-4s | %-20s | %-3s | %-10s\n", "ID", "Nom", "Âge", "Niveau");
        System.out.println("-".repeat(70));
        
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant enregistré.");
        } else {
            etudiants.forEach(System.out::println);
        }
    }
    
    private void filtrerAgeSup20() {
        List<Etudiant> filtres = etudiants.stream()
            .filter(e -> e.getAge() > 20)
            .collect(Collectors.toList());
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ÉTUDIANTS DE PLUS DE 20 ANS (" + filtres.size() + " étudiants)");
        System.out.println("=".repeat(70));
        System.out.printf("%-4s | %-20s | %-3s | %-10s\n", "ID", "Nom", "Âge", "Niveau");
        System.out.println("-".repeat(70));
        
        if (filtres.isEmpty()) {
            System.out.println("Aucun étudiant de plus de 20 ans.");
        } else {
            filtres.forEach(System.out::println);
        }
    }
    
    private void trierParNom() {
        List<Etudiant> tries = etudiants.stream()
            .sorted(Comparator.comparing(Etudiant::getNom))
            .collect(Collectors.toList());
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ÉTUDIANTS TRIÉS PAR NOM (" + tries.size() + " étudiants)");
        System.out.println("=".repeat(70));
        System.out.printf("%-4s | %-20s | %-3s | %-10s\n", "ID", "Nom", "Âge", "Niveau");
        System.out.println("-".repeat(70));
        
        tries.forEach(System.out::println);
    }
    
    private void ajouterEtudiant() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("AJOUT D'UN NOUVEL ÉTUDIANT");
        System.out.println("=".repeat(50));
        
        try {
            System.out.print("Nom complet : ");
            String nom = scanner.nextLine().trim();
            
            if (nom.isEmpty()) {
                System.out.println("✗ Le nom ne peut pas être vide !");
                return;
            }
            
            System.out.print("Âge : ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            
            if (age < 16 || age > 50) {
                System.out.println("✗ L'âge doit être compris entre 16 et 50 ans !");
                return;
            }
            
            System.out.print("Niveau (L1, L2, L3, Master, Doctorat) : ");
            String niveau = scanner.nextLine().trim().toUpperCase();
            
            String[] niveauxValides = {"L1", "L2", "L3", "MASTER", "DOCTORAT"};
            if (!Arrays.asList(niveauxValides).contains(niveau.toUpperCase())) {
                System.out.println("⚠ Niveau non reconnu. Utilisation de 'L1' par défaut.");
                niveau = "L1";
            }
            
            int nouvelId = etudiants.stream()
                .mapToInt(Etudiant::getId)
                .max()
                .orElse(0) + 1;
            
            Etudiant nouvelEtudiant = new Etudiant(nouvelId, nom, age, niveau);
            etudiants.add(nouvelEtudiant);
            
            System.out.println("\n✓ Étudiant ajouté avec succès !");
            System.out.println("→ " + nouvelEtudiant);
            
            // Sauvegarde automatique
            sauvegarderTXT();
            
        } catch (NumberFormatException e) {
            System.out.println("✗ Âge invalide ! Veuillez entrer un nombre.");
        }
    }
    
    private void rechercherParNom() {
        System.out.print("\nEntrez le nom (ou partie du nom) à rechercher : ");
        String recherche = scanner.nextLine().trim().toLowerCase();
        
        List<Etudiant> resultats = etudiants.stream()
            .filter(e -> e.getNom().toLowerCase().contains(recherche))
            .collect(Collectors.toList());
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("RÉSULTATS DE LA RECHERCHE POUR \"" + recherche + "\"");
        System.out.println("=".repeat(70));
        
        if (resultats.isEmpty()) {
            System.out.println("Aucun étudiant trouvé.");
        } else {
            System.out.printf("%-4s | %-20s | %-3s | %-10s\n", "ID", "Nom", "Âge", "Niveau");
            System.out.println("-".repeat(70));
            resultats.forEach(System.out::println);
            System.out.println("→ " + resultats.size() + " étudiant(s) trouvé(s).");
        }
    }
    
    private void sauvegarderTXT() {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FICHIER_TXT))) {
            for (Etudiant etudiant : etudiants) {
                writer.write(etudiant.getId() + ";" + etudiant.getNom() + ";" + 
                           etudiant.getAge() + ";" + etudiant.getNiveau());
                writer.newLine();
            }
            System.out.println("\n✓ Données sauvegardées dans '" + FICHIER_TXT + "'");
            System.out.println("→ " + etudiants.size() + " étudiants enregistrés.");
        } catch (IOException e) {
            System.out.println("\n✗ Erreur lors de la sauvegarde: " + e.getMessage());
        }
    }
    
    private void exporterCSV() {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FICHIER_CSV))) {
            writer.write("ID,Nom,Age,Niveau");
            writer.newLine();
            
            for (Etudiant etudiant : etudiants) {
                writer.write(etudiant.toCSV());
                writer.newLine();
            }
            
            System.out.println("\n✓ Export CSV réussi : '" + FICHIER_CSV + "'");
            System.out.println("→ " + etudiants.size() + " étudiants exportés.");
        } catch (IOException e) {
            System.out.println("\n✗ Erreur lors de l'export CSV: " + e.getMessage());
        }
    }
    
    private void exporterJSON() {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FICHIER_JSON))) {
            writer.write("{");
            writer.newLine();
            writer.write("  \"export_date\": \"" + 
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\",");
            writer.newLine();
            writer.write("  \"nombre_etudiants\": " + etudiants.size() + ",");
            writer.newLine();
            writer.write("  \"etudiants\": [");
            writer.newLine();
            
            for (int i = 0; i < etudiants.size(); i++) {
                writer.write(etudiants.get(i).toJSON());
                if (i < etudiants.size() - 1) {
                    writer.write(",");
                }
                writer.newLine();
            }
            
            writer.write("  ]");
            writer.newLine();
            writer.write("}");
            
            System.out.println("\n✓ Export JSON réussi : '" + FICHIER_JSON + "'");
        } catch (IOException e) {
            System.out.println("\n✗ Erreur lors de l'export JSON: " + e.getMessage());
        }
    }
    
    private void afficherStatistiques() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("STATISTIQUES");
        System.out.println("=".repeat(50));
        
        if (etudiants.isEmpty()) {
            System.out.println("Aucune donnée disponible.");
            return;
        }
        
        // Statistiques avec Streams
        double ageMoyen = etudiants.stream()
            .mapToInt(Etudiant::getAge)
            .average()
            .orElse(0);
        
        int ageMin = etudiants.stream()
            .mapToInt(Etudiant::getAge)
            .min()
            .orElse(0);
        
        int ageMax = etudiants.stream()
            .mapToInt(Etudiant::getAge)
            .max()
            .orElse(0);
        
        // Distribution par niveau
        Map<String, Long> parNiveau = etudiants.stream()
            .collect(Collectors.groupingBy(Etudiant::getNiveau, Collectors.counting()));
        
        System.out.println("Nombre total d'étudiants : " + etudiants.size());
        System.out.printf("Âge moyen : %.1f ans\n", ageMoyen);
        System.out.println("Âge minimum : " + ageMin + " ans");
        System.out.println("Âge maximum : " + ageMax + " ans");
        
        System.out.println("\nDistribution par niveau :");
        parNiveau.forEach((niveau, count) -> 
            System.out.printf("  %-10s : %2d étudiant(s)\n", niveau, count));
    }
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("APPLICATION DE GESTION DES ÉTUDIANTS");
        System.out.println("Utilisation des Streams, Collections et Fichiers");
        System.out.println("=".repeat(60));
        
        GestionEtudiants gestion = new GestionEtudiants();
        gestion.demarrer();
    }
}1