package org.yourcompany.yourproject;

import java.sql.*;
import java.util.ArrayList;

public class ArticleDAO {
    
    public void ajouterArticle(Article article) throws SQLException {
        String sql = "INSERT INTO Article (description, Quantite, prixUnitaire) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, article.getdescription());
            stmt.setDouble(2, article.getQuantite());
            stmt.setFloat(3, article.getprixUnitaire());
            stmt.executeUpdate();
        }
    }
    
    public ArrayList<Article> getTousLesArticles() throws SQLException {
        ArrayList<Article> articles = new ArrayList<>();
        String sql = "SELECT * FROM Article";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Article article = new Article(
                    rs.getInt("idArticle"),
                    rs.getString("description"),
                    rs.getInt("Quantite"),
                    rs.getFloat("prixUnitaire")
                );
                articles.add(article);
            }
        }
        return articles;
    }
}