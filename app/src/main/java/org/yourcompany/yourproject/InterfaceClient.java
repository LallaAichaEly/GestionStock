package org.yourcompany.yourproject;

public interface InterfaceClient {
     String GetClient();
    void SetClient( int idClient, String Nom, String Prenom, String Email);

    void SetidClient(int idClient);
    int getidClient();
     
    void SetNom(String Nom);
        String GetNom();

        void SetPrenom(String Prenom);
        String  GetPrenom();

        void SetEmail(String Email);
        String GetEmail();

          


}
