 
 package org.yourcompany.yourproject;
public class LigneVent implements InterfaceLigneVent {
    int idLigneVent;
    int idVente;
    int idArticle;
    double Quantite;
    float PrixUnitaire;
   float prixTotal;
    public LigneVent(int idLigneVent, int idVente, int idArticle, double Quantite, float PrixUnitaire,float prixTotal) {
        this.idLigneVent = idLigneVent;
        this.idArticle = idArticle;
        this.Quantite = Quantite;
        this.PrixUnitaire = PrixUnitaire;
        this.idVente = idVente;
        this.prixTotal=prixTotal;
    }
    public float getPrixTotal() {
        return prixTotal;
    }
    public void setPrixTotal(float prixTotal) {
        this.prixTotal = prixTotal;
    }   
    public void SetidLigneVent(int idLigneVent){
        this.idLigneVent = idLigneVent;
    }
    public int GetidLigneVent(){
        return idLigneVent;
    }   
    public void SetidVente(int idVente){
        this.idVente = idVente;
    }   
    public int GetidVente(){
        return idVente;
    }   
    public void SetidArticle(int idArticle){
        this.idArticle = idArticle;
    }

    public int GetidArticle(){
        return idArticle;
    }   
    public void SetQuantite(double Quantite){
        this.Quantite = Quantite;
    }   
    public double GetQuantite(){
        return Quantite;
    }   
    public void SetPrixUnitaire(float PrixUnitaire){
        this.PrixUnitaire = PrixUnitaire;
    }   
    public float GetPrixUnitaire(){
        return PrixUnitaire;
    }   


    public String GetLigneVent() {
        return "ID Ligne Vente:" + idLigneVent + "ID Vente :" + idVente + "ID Article:" + idArticle + "Quantite :"
                + Quantite + "Prix Unitaire:" + PrixUnitaire + "Prix Total:" + prixTotal;
    }
    @Override
    public void SetLigneVent(int idLigneVent, int idVente, int idArticle, double Quantite, float PrixUnitaire,
            float prixTotal) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SetLigneVent'");
    }
    

}
