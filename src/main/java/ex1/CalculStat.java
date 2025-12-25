package ex1;

import java.util.Arrays;
import java.util.Scanner;

public class CalculStat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAMME DE CALCUL STATISTIQUE ===");
        System.out.print("Combien de nombres voulez-vous saisir ? ");
        int N = scanner.nextInt();
        
        if (N <= 0) {
            System.out.println("Erreur : le nombre doit être positif !");
            scanner.close();
            return;
        }
        
        double[] nombres = new double[N];
        
        System.out.println("\nVeuillez saisir " + N + " nombres :");
        for (int i = 0; i < N; i++) {
            System.out.print("Nombre " + (i + 1) + " : ");
            nombres[i] = scanner.nextDouble();
        }
        
        double minimum = nombres[0];
        double maximum = nombres[0];
        double somme = 0;
        
        for (double nombre : nombres) {
            if (nombre < minimum) minimum = nombre;
            if (nombre > maximum) maximum = nombre;
            somme += nombre;
        }
        
        double moyenne = somme / N;
        Arrays.sort(nombres);
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("RÉSULTATS STATISTIQUES");
        System.out.println("=".repeat(40));
        System.out.printf("Nombres saisis (triés) : %s\n", Arrays.toString(nombres));
        System.out.printf("Minimum  : %.2f\n", minimum);
        System.out.printf("Maximum  : %.2f\n", maximum);
        System.out.printf("Somme    : %.2f\n", somme);
        System.out.printf("Moyenne  : %.2f\n", moyenne);
        System.out.println("=".repeat(40));
        
        scanner.close();
    }
}