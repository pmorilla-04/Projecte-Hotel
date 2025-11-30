/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectehotel;

/**
 *
 * @author Usuari
 */
public class Habitacio {
    //Atributs
    private String nifClient;
    private int numHabitacio;
    private int preuNit;
    private boolean disponible;
    
    
    //metodes constructor
    
    public Habitacio(String nifClient, int numHabitacio, double preuNit, boolean disponible){
    this.nifClient = nifClient;
    this.numHabitacio = numHabitacio;
    this.preuNit = (int) preuNit;
    this.disponible = disponible;
}

    
    public Habitacio(int numHabitacio, int preuNit, String nifClient) {
        this.numHabitacio = numHabitacio;
        this.preuNit = preuNit;
        this.nifClient = nifClient;
    }
    
     //metodes accesor

    public int getNumHabitacio() {
        return numHabitacio;
    }

    public void setNumHabitacio(int numHabitacio) {
        this.numHabitacio = numHabitacio;
    }

    public int getPreuNit() {
        return preuNit;
    }

    public void setPreuNit(int preuNit) {
        this.preuNit = preuNit;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNifClient() {
        return nifClient;
    }

    public void setNifClient(String nifClient) {
        this.nifClient = nifClient;
    }
    
    //Metodes ocupacio
    public void ocupar() { 
        disponible = false; 
    }
    public void alliberar() {
        disponible = true;
    }
    //Metodes propis
    @Override
    public String toString() {
        return "Habitacio{" + "numHabitacio=" + numHabitacio + ", preuNit=" + preuNit + ", disponible=" + disponible + ", nifClient=" + nifClient + '}';
    }
    
}
