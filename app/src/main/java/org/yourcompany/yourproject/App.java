package org.yourcompany.yourproject;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArticleDAO articleDAO = new ArticleDAO();
        Scanner scanner = new Scanner(System.in);
        int choix = 0;
        
        while (choix != 6) {
            System.out.println("\n=== GESTION DE STOCK ===");
            System.out.println("1. Ajouter un article");
            System.out.println("2. Afficher tous les articles");
            System.out.println("6. Quitter");
            System.out.print("Votre choix : ");
            
            choix = scanner.nextInt();
            
            try {
                if (choix == 1) {
                    scanner.nextLine();
                    System.out.print("Description : ");
                    String desc = scanner.nextLine();
                    System.out.print("Quantité : ");
                    int qte = scanner.nextInt();
                    System.out.print("Prix : ");
                    float prix = scanner.nextFloat();
                    
                    Article article = new Article(0, desc, qte, prix);
                    articleDAO.ajouterArticle(article);
                    System.out.println("✅ Article ajouté !");
                }
                else if (choix == 2) {
                    for (Article art : articleDAO.getTousLesArticles()) {
                        System.out.println(art.GetArticleDetails());
                    }
                }
            } catch (Exception e) {
                System.out.println("❌ Erreur : " + e.getMessage());
            }
        }
        scanner.close();
    }
}