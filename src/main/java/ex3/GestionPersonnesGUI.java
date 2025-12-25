package ex3;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GestionPersonnesGUI extends JFrame {
    private JTextField nomField, ageField;
    private JTable table;
    private DefaultTableModel tableModel;
    private int idCounter = 1;
    
    public GestionPersonnesGUI() {
        // Configuration de la fenêtre
        setTitle("Gestion des Personnes - Application Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        
        // Panel principal avec BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // ========== PANEL DE SAISIE (NORD) ==========
        JPanel saisiePanel = new JPanel(new GridLayout(3, 2, 10, 10));
        saisiePanel.setBorder(BorderFactory.createTitledBorder("Saisie des informations"));
        
        saisiePanel.add(new JLabel("Nom complet :"));
        nomField = new JTextField(20);
        saisiePanel.add(nomField);
        
        saisiePanel.add(new JLabel("Âge :"));
        ageField = new JTextField(5);
        saisiePanel.add(ageField);
        
        // Boutons de saisie
        JPanel boutonsSaisiePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        JButton ajouterBtn = new JButton("Ajouter");
        ajouterBtn.setBackground(new Color(76, 175, 80));
        ajouterBtn.setForeground(Color.WHITE);
        
        JButton viderBtn = new JButton("Vider les champs");
        viderBtn.setBackground(new Color(33, 150, 243));
        viderBtn.setForeground(Color.WHITE);
        
        boutonsSaisiePanel.add(ajouterBtn);
        boutonsSaisiePanel.add(viderBtn);
        saisiePanel.add(new JLabel()); // Cellule vide
        saisiePanel.add(boutonsSaisiePanel);
        
        // ========== PANEL DE LA TABLE (CENTRE) ==========
        String[] colonnes = {"ID", "Nom", "Âge", "Date d'ajout"};
        tableModel = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setSelectionBackground(new Color(220, 240, 255));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Liste des personnes (" + tableModel.getRowCount() + " personnes)"));
        
        // ========== PANEL DES BOUTONS D'ACTION (SUD) ==========
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        actionPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        
        JButton supprimerBtn = new JButton("Supprimer la sélection");
        supprimerBtn.setBackground(new Color(244, 67, 54));
        supprimerBtn.setForeground(Color.WHITE);
        
        JButton rafraichirBtn = new JButton("Rafraîchir");
        rafraichirBtn.setBackground(new Color(255, 152, 0));
        rafraichirBtn.setForeground(Color.WHITE);
        
        JButton quitterBtn = new JButton("Quitter");
        quitterBtn.setBackground(new Color(96, 125, 139));
        quitterBtn.setForeground(Color.WHITE);
        
        actionPanel.add(supprimerBtn);
        actionPanel.add(rafraichirBtn);
        actionPanel.add(quitterBtn);
        
        // ========== ASSEMBLAGE DES COMPOSANTS ==========
        mainPanel.add(saisiePanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(actionPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // ========== GESTION DES ÉVÉNEMENTS ==========
        // Bouton Ajouter
        ajouterBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterPersonne();
            }
        });
        
        // Bouton Vider
        viderBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nomField.setText("");
                ageField.setText("");
                nomField.requestFocus();
            }
        });
        
        // Bouton Supprimer
        supprimerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supprimerPersonne();
            }
        });
        
        // Bouton Rafraîchir
        rafraichirBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                scrollPane.setBorder(BorderFactory.createTitledBorder(
                    "Liste des personnes (" + tableModel.getRowCount() + " personnes)"));
                table.repaint();
            }
        });
        
        // Bouton Quitter
        quitterBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int confirmation = JOptionPane.showConfirmDialog(
                    GestionPersonnesGUI.this,
                    "Voulez-vous vraiment quitter l'application ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION
                );
                
                if (confirmation == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        
        // Ajout de données d'exemple
        ajouterExemples();
    }
    
    private void ajouterPersonne() {
        String nom = nomField.getText().trim();
        String ageText = ageField.getText().trim();
        
        // Validation
        if (nom.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Le champ 'Nom' est obligatoire !",
                "Erreur de saisie",
                JOptionPane.ERROR_MESSAGE);
            nomField.requestFocus();
            return;
        }
        
        if (ageText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Le champ 'Âge' est obligatoire !",
                "Erreur de saisie",
                JOptionPane.ERROR_MESSAGE);
            ageField.requestFocus();
            return;
        }
        
        try {
            int age = Integer.parseInt(ageText);
            
            if (age <= 0 || age > 120) {
                JOptionPane.showMessageDialog(this,
                    "L'âge doit être compris entre 1 et 120 ans !",
                    "Âge invalide",
                    JOptionPane.WARNING_MESSAGE);
                ageField.selectAll();
                ageField.requestFocus();
                return;
            }
            
            // Ajout à la table
            String dateAjout = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());
            Object[] ligne = {idCounter++, nom, age, dateAjout};
            tableModel.addRow(ligne);
            
            // Réinitialisation et feedback
            nomField.setText("");
            ageField.setText("");
            nomField.requestFocus();
            
            JOptionPane.showMessageDialog(this,
                "Personne ajoutée avec succès !",
                "Succès",
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "L'âge doit être un nombre valide !",
                "Erreur de format",
                JOptionPane.ERROR_MESSAGE);
            ageField.selectAll();
            ageField.requestFocus();
        }
    }
    
    private void supprimerPersonne() {
        int ligneSelectionnee = table.getSelectedRow();
        
        if (ligneSelectionnee == -1) {
            JOptionPane.showMessageDialog(this,
                "Veuillez sélectionner une personne à supprimer !",
                "Aucune sélection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String nom = (String) tableModel.getValueAt(ligneSelectionnee, 1);
        int confirmation = JOptionPane.showConfirmDialog(this,
            "Voulez-vous vraiment supprimer '" + nom + "' ?",
            "Confirmation de suppression",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            tableModel.removeRow(ligneSelectionnee);
            JOptionPane.showMessageDialog(this,
                "Personne supprimée avec succès !",
                "Suppression réussie",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void ajouterExemples() {
        String[][] exemples = {
            {"Jean Dupont", "25"},
            {"Marie Curie", "30"},
            {"Pierre Martin", "22"}
        };
        
        for (String[] exemple : exemples) {
            String dateAjout = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());
            tableModel.addRow(new Object[]{idCounter++, exemple[0], Integer.parseInt(exemple[1]), dateAjout});
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                GestionPersonnesGUI frame = new GestionPersonnesGUI();
                frame.setVisible(true);
            }
        });
    }
}