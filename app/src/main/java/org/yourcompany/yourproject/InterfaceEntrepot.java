package org.yourcompany.yourproject;

public interface InterfaceEntrepot {
    String GetEntrepotDetails();    
     void SetEntrepotDetails(int idEnt, int idEmp, int idArticle, double Quantite);

      void SetidEnt(int idEnt);
      int GetidEnt();

      void SetidEmp(int idEmp);
      int GetidEmp();

      void SetidArticle(int idArticle);
        int GetidArticle();

        void SetQuantite(double Quantite);
        double GetQuantite();

     

}
