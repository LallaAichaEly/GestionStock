package org.yourcompany.yourproject;
public class Entrepot implements InterfaceEntrepot {
    int idEnt;
    int idEmp;
    int idArticle;
   double Quantite;

    public Entrepot(int idEnt,int idEmp, int idArticle,double Quantite) {
        this.idEnt = idEnt;
        this.idEmp = idEmp;
        this.idArticle = idArticle;
        this.Quantite = Quantite;
    }
    public void SetidEnt(int idEnt){
   this.idEnt = idEnt;  
    }
    public int GetidEnt(){
        return idEnt;
    }
    public void SetidEmp(int idEmp){
        this.idEmp = idEmp;
    }
    public int GetidEmp(){
        return idEmp;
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

    public String GetEntrepotDetails() {
        return "ID Entrepot:" + idEnt + "ID Employe:" + idEmp + "ID Article:" + idArticle + "Quantite :" + Quantite;
    }
    @Override
    public void SetEntrepotDetails(int idEnt, int idEmp, int idArticle, double Quantite) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SetEntrepotDetails'");
    }
    


}
