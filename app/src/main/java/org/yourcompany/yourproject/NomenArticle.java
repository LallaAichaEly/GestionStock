package org.yourcompany.yourproject;

public class NomenArticle implements InterfaceNomenArticle   {
    int idNomAr;
     double Quantite;
    int idArticle;

    public NomenArticle(int idNomAr,  double Quantite, int idArticle) {
        this.idNomAr = idNomAr;
        this.Quantite = Quantite;
        this.idArticle = idArticle;
    }
    public void SetidNomAr(int idNomAr){
    this.idNomAr = idNomAr; 
     
     }
    public int GetidNomAr(){
        return idNomAr; 
    }
    public void SetQuantite(double Quantite){
        this.Quantite = Quantite; 
    }   
    public double GetQuantite(){
        return Quantite; 
    }   
    public void SetidArticle(int idArticle){
        this.idArticle = idArticle; 
    }
    public int GetidArticle(){
        return idArticle; 
    }

    public String GetNomenArticle() {
        return "ID NomenArticle:"  + idNomAr + "Quantite :" + Quantite + "ID Article:" + idArticle;
    }
    @Override
public void SetNomenArticle(int idNomAr, double Quantite, int idArticle) {
    this.idNomAr = idNomAr;
    this.Quantite = Quantite;
    this.idArticle = idArticle;
}
}

