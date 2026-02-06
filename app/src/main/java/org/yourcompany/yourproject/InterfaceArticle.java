package org.yourcompany.yourproject;

public interface InterfaceArticle {
 String GetArticleDetails();
void SetArticleDetails(int idArticle, String description, double Quantite, float prixUnitaire);

 void setidArticle(int idArticle);
 int getidArticle();
 void setdescription(String description);
    String getdescription();

    void setQuantite(double Quantite);
    double getQuantite();   

    void setprixUnitaire(float prixUnitaire);
    float getprixUnitaire();

  

}
