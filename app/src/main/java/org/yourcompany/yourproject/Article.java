  package org.yourcompany.yourproject;

  public class Article implements InterfaceArticle{
    int idArticle;
    String description;
    double Quantite;
    float prixUnitaire;

    public Article(int idArticle, String description, int Quantite, float prixUnitaire) {
        this.idArticle = idArticle;
        this.description = description;
        this.Quantite = Quantite;
        this.prixUnitaire = prixUnitaire;
    }
    public void setidArticle(int idArticle){
        this.idArticle = idArticle;
    }
    public int getidArticle(){
        return idArticle;
    }
    public void setdescription(String description){
        this.description = description;
    }
    public String getdescription(){
        return description;
    }   
    public void setQuantite(double Quantite){
        this.Quantite = Quantite;
    }   
    public double getQuantite(){
        return Quantite;
    }   
    public void setprixUnitaire(float prixUnitaire){
        this.prixUnitaire = prixUnitaire;
    }
    public float getprixUnitaire(){
        return prixUnitaire;
    }   
    public String GetArticleDetails() {
        return "ID Article:" + idArticle + "Description:" + description + "Quantite :" + Quantite + "Prix Unitaire:"
                + prixUnitaire;
    }
     
    public void SetArticleDetails(int idArticle, String description, double Quantite, float prixUnitaire) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SetArticleDetails'");
    }

    

}
