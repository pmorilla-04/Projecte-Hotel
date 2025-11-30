/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectehotel;
import java.util.ArrayList;
/**
 *
 * @author Usuari
 */
public class Client {
    //Atributs
    private String nifClient;
    private String nom;
    private ArrayList<Estada> estades = new ArrayList<>();
    private double importTotal = 0;

     
    //metodes constructor
    public Client (){
    }
    public Client(String nifClient, String nom) {
        this.nifClient = nifClient;
        this.nom = nom;
    }
    
    //metodes accesor

    public String getNifClient() {
        return nifClient;
    }

    public void setNifClient(String nifClient) {
        this.nifClient = nifClient;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    
    //Estades
    public void afegirEstada (Estada e) {
        estades.add(e);
    }
    
   // Retorna l'estada activa (la última que no està tancada) o null si no en té
 public Estada getEstadaActual() {
    for (int i = estades.size() - 1; i >= 0; i--) {
        Estada e = estades.get(i);
        if (!e.estaTancada()) return e;
    }
    return null;
}

    public ArrayList<Estada> getEstades() {
        return estades;
    }
    
 //METODES IMPORT
public void afegirImport(double preu){
    importTotal += preu;
}

public double getImportTotal() {
    return importTotal;
}
  


    
    //Metodes propis

    @Override
    public String toString() {
        return "Client{" + "nifClient=" + nifClient + ", nom=" + nom + '}';
    }

  
    
    
}
