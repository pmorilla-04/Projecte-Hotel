/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectehotel;

/**
 *
 * @author Usuari
 */
public class Servei {
    //Atributs
    private int idServei;
    private String descripcio;
    private double preu;
    private int numHabitacio;
    private String nifClient;
    
    //Metodes Constructor
    public Servei(){
    }
    
    public Servei(int idServei, String descripcio, double preu, int numHabitacio, String nifClient) {
        this.idServei = idServei;
        this.descripcio = descripcio;
        this.preu = preu;
        this.numHabitacio = numHabitacio;
        this.nifClient = nifClient;
    }
    
    //Metodes accessors

    public int getIdServei() {
        return idServei;
    }

    public void setIdServei(int idServei) {
        this.idServei = idServei;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public double getPreu() {
        return preu;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    public int getNumHabitacio() {
        return numHabitacio;
    }

    public void setNumHabitacio(int numHabitacio) {
        this.numHabitacio = numHabitacio;
    }

    public String getNifClient() {
        return nifClient;
    }

    public void setNifClient(String nifClient) {
        this.nifClient = nifClient;
    }
    
    //Metodes propis

    // SERVEIS PREDEFINITS
    public static double serveiBugaderia() {
        return 15.0;  // preu bugaderia
    }

    public static double serveiEsmorzar() {
        return 8.0; //preu esmorzar
    }

    public static double serveiDinar() {
        return 12.0; //preu dinar
    }

    public static double serveiSopar() {
        return 10.0; //preu sopar
    }
    
      
    @Override
    public String toString() {
        return "Servei{" + "idServei=" + idServei + ", descripcio=" + descripcio + ", preu=" + preu + ", numHabitacio=" + numHabitacio + ", nifClient=" + nifClient + '}';
    }
    
    
}
