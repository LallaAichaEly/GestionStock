package org.yourcompany.yourproject;

import java.util.Date;

public interface InterfaceVente {
   String GetVenteDetails() ;
   void SetVenteDetails(int idVente, int idEmp, int idClient, Date datevente, float prixTotale);  

   void SetidVente(int idVente);
   int GetidVente();

   void SetidEmp(int idEmp);
   int GetidEmp();

   void SetidClient(int idClient);
   int GetidClient();
    
   void Setdatevente(Date datevente);
   Date Getdatevente();

   void SetprixTotale(float prixTotale);
   float GetprixTotale();




}
