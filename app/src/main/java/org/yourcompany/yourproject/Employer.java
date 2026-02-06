package org.yourcompany.yourproject;
public class Employer  implements InterfaceEmployer{
    int idEmp;
    String Nom;
    String Prenom;
    String Email;

    public Employer(int idEmp, String Nom, String Prenom, String Email) {
        this.idEmp = idEmp;
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.Email = Email;

    }
     
    public void SetidEmp (int idEmp){
        this.idEmp = idEmp;
    } 
    public int getidEmp(){
        return idEmp;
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

    public String GetEmployer(){
        return "ID Employe:" + idEmp + "Nom:" + Nom + "Prenom :" + Prenom + "Email :" + Email;
     }

    public void SetEmployer(int idEmp, String Nom, String Prenom, String Email) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

     

}
