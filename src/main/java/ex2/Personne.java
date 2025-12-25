package ex2;

public class Personne {
    private int id;
    private String nom;
    private int age;
    
    public Personne(int id, String nom, int age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }
    
    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getAge() { return age; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setAge(int age) { this.age = age; }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Nom: " + nom + " | Âge: " + age;
    }
}