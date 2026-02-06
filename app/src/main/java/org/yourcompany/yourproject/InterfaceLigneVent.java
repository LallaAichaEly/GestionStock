package org.yourcompany.yourproject;

public interface InterfaceLigneVent {
    String GetLigneVent();
    void SetLigneVent(int idLigneVent, int idVente, int idArticle, double Quantite, float PrixUnitaire, float prixTotal );


    void setPrixTotal(float prixTotal);
    float getPrixTotal();

    void SetidLigneVent(int idLigneVent);   
    int GetidLigneVent();

    void SetidVente(int idVente);
    int GetidVente();

    void SetidArticle(int idArticle);
    int GetidArticle();

    void SetQuantite(double Quantite);
    double GetQuantite();

    void SetPrixUnitaire(float PrixUnitaire);
    float GetPrixUnitaire();

 
}

