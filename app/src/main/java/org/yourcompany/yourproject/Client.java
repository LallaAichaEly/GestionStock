package org.yourcompany.yourproject;
public class Client implements InterfaceClient {
  int idClient;  
  String Nom;
  String Prenom;
  String Email;

  public Client(int idClient  ,String Nom, String Prenom, String Email){
    this.Nom =Nom;
    this.Prenom =Prenom;
    this.Email =Email;


}
public void SetidClient(int idClient){
    this.idClient = idClient;
}
public int getidClient(){
    return idClient;
}
public void SetNom(String Nom){
  this.Nom = Nom;
}
public String GetNom(){
  return Nom;

}
public void SetPrenom(String Prenom){
  this.Prenom = Prenom;
} 
public String  GetPrenom(){
return Prenom;
}
public void SetEmail(String Email){
  this.Email = Email;
}
public String GetEmail(){
  return Email;
}
public String GetClient(){
    return "ID Client: "+ idClient + "Nom:" + Nom + "Prenom :" + Prenom + "Email :" + Email;
 }
@Override
public void SetClient(int idClient, String Nom, String Prenom, String Email) {
  // TODO Auto-generated method stub
  throw new UnsupportedOperationException("Unimplemented method 'SetClient'");
}

 


}
