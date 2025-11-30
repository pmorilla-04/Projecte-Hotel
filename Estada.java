/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectehotel;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;
/**
 *
 * @author Usuari
 */
public class Estada {
     public static Scanner sc = new Scanner(System.in);

    static LocalDateTime atStartOfDay() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
     // Atributs
    private String nifClient;
    private int numHabitacio;
    private LocalDateTime dataHoraEntrada = null;
    private LocalDateTime dataHoraSortida = null;
    private double importActualGastat;
    private double facturaFinal;
    private boolean pagat;
    private ArrayList<Servei> serveis = new ArrayList<>();
    private Habitacio habitacio;  // habitació assignada a aquesta estada

    // Constructors
    public Estada() {}

    public Estada(String nifClient, Habitacio habitacio, LocalDateTime entrada) {
        this.nifClient = nifClient;
        this.habitacio = habitacio;
        this.numHabitacio = habitacio.getNumHabitacio();
        this.dataHoraEntrada = entrada;
        this.importActualGastat = 0.0;
        this.facturaFinal = 0.0;
        this.pagat = false;
    }

    // Getters i setters
    public String getNifClient() { 
        return nifClient; 
    }
    public void setNifClient(String nifClient) { 
        this.nifClient = nifClient;
    }

    public int getNumHabitacio() { 
        return numHabitacio; 
    }
    public void setNumHabitacio(int numHabitacio) {
        this.numHabitacio = numHabitacio; 
    }

    public LocalDateTime getDataHoraEntrada() {
        return dataHoraEntrada; 
    }
    public void setDataHoraEntrada(LocalDateTime dataHoraEntrada) { 
        this.dataHoraEntrada = dataHoraEntrada; 
    }

    public LocalDateTime getDataHoraSortida() { 
        return dataHoraSortida; 
    }
    public void setDataHoraSortida(LocalDateTime dataHoraSortida) {
        this.dataHoraSortida = dataHoraSortida; 
    }

    public double getImportActualGastat() { 
        return importActualGastat;
    }
    public void setImportActualGastat(double importActualGastat) {
        this.importActualGastat = importActualGastat;
    }

    public double getFacturaFinal() { 
        return facturaFinal;
    }
    public void setFacturaFinal(double facturaFinal) {
        this.facturaFinal = facturaFinal;
    }

    public boolean isPagat() { 
        return pagat;
    }
    public void setPagat(boolean pagat) {
        this.pagat = pagat; 
    }

    public ArrayList<Servei> getServeis() { 
        return serveis; 
    }

    public Habitacio getHabitacio() { 
        return habitacio; 
    }
    public void setHabitacio(Habitacio habitacio) { 
        this.habitacio = habitacio;
    }

    // Afegir un servei a l'estada
    public void afegirServei(Servei s) {
        serveis.add(s);
        importActualGastat += s.getPreu();
    }

  public double checkout() {

    // 1. Registrar data sortida manual
    Scanner sc = new Scanner(System.in);
    System.out.print("Introdueix data de sortida (AAAA-MM-DD): ");
    String data = sc.nextLine();
    this.dataHoraSortida = LocalDate.parse(data).atStartOfDay();

    // 2. Calcular nits d'estada
    long nits = ChronoUnit.DAYS.between(dataHoraEntrada.toLocalDate(), dataHoraSortida.toLocalDate());
    if (nits <= 0) nits = 1; // mínim 1 nit

    // 3. Calcular import de l’habitació
    double importHabitacio = nits * habitacio.getPreuNit();

    // 4. Sumar serveis consumits
    double importServeis = serveis.stream()
            .mapToDouble(Servei::getPreu)
            .sum();

    this.importActualGastat = importHabitacio + importServeis;

    // 5. Aplicar IVA 16%
    double iva = importActualGastat * 0.16;
    this.facturaFinal= importActualGastat + iva;

    // 6. Alliberar habitació
    habitacio.alliberar();

    // 7. Marcar com pagat
    this.pagat = true;

    return facturaFinal;
}


    //Esta l'estada tancada
    public boolean estaTancada() {
        return dataHoraSortida != null;
    }

  //Metodes propis

@Override
public String toString() {
    return "Estada{" +
            "nif='" + nifClient + '\'' +
            ", habitacio=" + numHabitacio +
            ", entrada=" + dataHoraEntrada +
            ", sortida=" + dataHoraSortida +
            ", serveis=" + serveis.size() +
            ", import=" + facturaFinal +
            '}';
}
}


 


