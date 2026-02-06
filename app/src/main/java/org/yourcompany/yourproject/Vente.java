package org.yourcompany.yourproject;

import java.util.Date;

public class Vente implements InterfaceVente {
    int idVente;
    int idEmp;
    int idClient;
    Date datevente;
     
    float prixTotale;

    public Vente(int idVente, int idEmp, int idClient, Date datevente, float prixTotale) {
        this.idVente = idVente;
        this.idEmp = idEmp;
        this.idClient = idClient;
        this.datevente = datevente;
        this.prixTotale = prixTotale;
    }
    public void SetidVente(int idVente){
        this.idVente = idVente;
    }
    public int GetidVente(){
        return idVente;
    }   
    public void SetidEmp(int idEmp){
        this.idEmp = idEmp;
    }   
    public int GetidEmp(){
        return idEmp;
    }   
    public void SetidClient(int idClient){
        this.idClient = idClient;
    }
    public int GetidClient(){
        return idClient;
    }
    public void Setdatevente(Date datevente){
        this.datevente = datevente;
    }
    public Date Getdatevente(){
        return datevente;
    }
   
    public void SetprixTotale(float prixTotale){
        this.prixTotale = prixTotale;
    }
    public float GetprixTotale(){
        return prixTotale;
    }

    public String GetVenteDetails() {
        return "ID Vente:" + idVente + "ID Employe:" + idEmp + "ID Client:" + idClient + "Date Vente :" + datevente + "Prix Totale:" + prixTotale;
    }
    @Override
    public void SetVenteDetails(int idVente, int idEmp, int idClient, Date datevente, float prixTotale) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SetVenteDetails'");
    }
      

}
