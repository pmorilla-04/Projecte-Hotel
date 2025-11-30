/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projectehotel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Usuari
 */
public class ProjecteHotel {

    /**
     * @param args the command line arguments
     */
    
   // LLISTES GLOBALS
    public static ArrayList<Client> clients = new ArrayList<>();
    public static ArrayList<Habitacio> habitacions = new ArrayList<>();
    public static ArrayList<Servei>serveis = new ArrayList<>();
    public static ArrayList<Estada> estades = new ArrayList<>();
    public static Scanner sc = new Scanner(System.in);

    // -------------------------------
    //  MENU PRINCIPAL
    // -------------------------------
    public static int menu() {
        System.out.println("\n---- MENÚ PRINCIPAL ----");
        System.out.println("1. Alta nou client");
        System.out.println("2. Llistar clients");
        System.out.println("3. Modificar dades client");
        System.out.println("4. Opcions CLIENT");
        System.out.println("5. Alta habitacions");
        System.out.println("6. Llistar habitacions");
        System.out.println("7. Modificar habitacio");
        System.out.println("8. Sortir del sistema");
        System.out.print("Introdueix una opció: ");
        
        // Llegim l'opció de l'usuari
        int opcio = sc.nextInt();
        sc.nextLine(); 
        return opcio;
    }

    // -------------------------------
    // SUBMENÚ CLIENT
    // -------------------------------
   
    
    public static void subMenuClient(Client cli) {
        int opSub = 0;
        
         // Bucle del submenú fins que l'usuari decideixi sortir
        do {
            System.out.println("\n---- SUBMENÚ CLIENT ----");
            System.out.println("1. Check-in");
            System.out.println("2. Servei Bugaderia");
            System.out.println("3. Servei Esmorzar");
            System.out.println("4. Servei Dinar");
            System.out.println("5. Servei Sopar");
            System.out.println("6. Consultar import actual");
            System.out.println("7. Check-out");
            System.out.println("8. Tornar al menú principal");
            System.out.print("Escull una opció: ");

            opSub = sc.nextInt();
            sc.nextLine();
            
            switch (opSub) {
                //CHECKIN
                case 1: {
                     System.out.println("\"--- CHECK-IN ---\"");
                     
                     //Llegir nif
                    System.out.println("Introdueix nif");
                    String nifClient = sc.nextLine();
                     
                    //Llegir nom
                    System.out.println("Introdueix nom");
                    String nom = sc.nextLine();
                     
                    // Llegir data d'entrada del client
                    System.out.print("Introdueix data d'entrada (AAAA-MM-DD): ");
                    String dataN = sc.next();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate parsedDate = LocalDate.parse(dataN, formatter);
                    
                     // BUSCAR HABITACIÓ LLIURE
                    Habitacio habLliure = null;
                    for (Habitacio h : habitacions) {
                        if (h.isDisponible()) {
                            habLliure = h;
                            break;
                        }
                    }

                    // Si no n'hi ha, crear-ne una nova
                    if (habLliure == null) {
                        System.out.println("No hi ha habitacions disponibles. Creant una nova...");

                        int nouNum = habitacions.size() + 1;  // número de l'habitació nova
                        double  preuNit = 60; // preu per nit per defecte



                    habLliure = new Habitacio(
                            null,
                            nouNum,
                            preuNit,
                            true
                    );
                        habitacions.add(habLliure);
                        System.out.println("Habitació creada: " + nouNum);
                    }


                    // Crear estada
                    Estada nova = new Estada(cli.getNifClient(), habLliure, parsedDate.atStartOfDay());
                    habLliure.ocupar();       // ocupem habitació
                    cli.afegirEstada(nova);   //  afegim estada al client


                    // Ocupem habitació
                    habLliure.ocupar();

                    // Afegim estada al client
                    cli.afegirEstada(nova);

                    System.out.println("Check-in complet! Habitació assignada: " + habLliure.getNumHabitacio());
                    break;                  
                } 
                
                //SERVEI BUGADERIA
                case 2: {
                    cli.afegirImport(Servei.serveiBugaderia());
                    System.out.println("Bugaderia afegida!");
                    break;
                 }
                //SERVEI ESMORZAR
                case 3:{
                     cli.afegirImport(Servei.serveiEsmorzar());
                    System.out.println("Esmorzar afegit.");
                    break;
                }
                //SERVEI DINAR
                case 4:{
                    cli.afegirImport(Servei.serveiDinar());
                    System.out.println("Dinar afegit.");
                    break;
                }
                //SERVEI SOPAR
                case 5:{
                    cli.afegirImport(Servei.serveiSopar());
                    System.out.println("Sopar afegit.");
                    break;
                }
                //IMPORT ACTUAL
                case 6: {
                    System.out.println("Import actual: " + cli.getImportTotal() + " €");
                     break;

                }
                //CHECKOUT
                case 7:{
                    
                     // Busquem l'estada activa
                     Estada estada = cli.getEstadaActual();

                    if (estada == null) {
                        System.out.println("Aquest client no té cap estada activa.");
                        break;
                    }

                    double total = estada.checkout();
                    System.out.println("Check-out realitzat correctament.");
                    System.out.println("TOTAL FINAL: " + total + " €");
                    break;
                }
                //TORNAR AL MENU PRINCIPAL
                case 8: {
                    System.out.println("Tornant al menú principal...");
                    break;
                }
                default: {
                    System.out.println("Opció incorrecta");
                    break;
                }
            }

        } while (opSub != 8);
    }

    // -------------------------------
    // 🔴 MAIN
    // -------------------------------
    
    public static void main(String[] args) {

        int opcio;

        do {
            opcio = menu();

            switch (opcio) {

                // ALTA CLIENT
                case 1: {
                    System.out.print("Introdueix NIF: ");
                    String nif = sc.nextLine();

                    System.out.print("Introdueix nom: ");
                    String nom = sc.nextLine();

                    clients.add(new Client(nif, nom));
                }

                // LLISTAR CLIENTS
                case 2:  {
                    if (clients.isEmpty()) {
                        System.out.println("No hi ha clients registrats.");
                    } else {
                        clients.forEach(System.out::println);
                    }
                    break;
                }

                // MODIFICAR CLIENT
                case 3: {
                    System.out.print("Introdueix el NIF del client a modificar: ");
                    String nif = sc.nextLine();

                    int pos = -1;

                    for (int i = 0; i < clients.size(); i++) {
                        if (clients.get(i).getNifClient().equals(nif)) {
                            pos = i;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("Client no trobat.");
                        break;
                    }

                    System.out.print("Nou NIF: ");
                    String nouNif = sc.nextLine();

                    System.out.print("Nou nom: ");
                    String nouNom = sc.nextLine();

                    clients.get(pos).setNifClient(nouNif);
                    clients.get(pos).setNom(nouNom);

                    System.out.println("Client modificat.");
                    break;
                }

                // OPCIONS CLIENT → SUBMENÚ
                case 4:  {
                    System.out.print("Introdueix el NIF del client: ");
                    String nif = sc.nextLine();

                    Client cli = null;

                    for (Client c : clients) {
                        if (c.getNifClient().equals(nif)) {
                            cli = c;
                            break;
                        }
                    }

                    if (cli == null) {
                        System.out.println("Client no trobat.");
                        break;
                    }

                    subMenuClient(cli);
                    break;
                }

                // ALTA HABITACIÓ
                case 5: {
                    System.out.print("Introdueix NIF del client: ");
                    String nif = sc.nextLine();

                    System.out.print("Número d'habitació: ");
                    int num = sc.nextInt();
                    sc.nextLine();

                    int preuNit = 60;

                    habitacions.add(new Habitacio(nif, num, preuNit, true));
                    System.out.println("Habitació afegida: " + habitacions.getLast());
                    break;
                }
                
                // LLISTAR HABITACIONS
                case 6: {
                    if (habitacions.isEmpty()) {
                        System.out.println("No hi ha habitacions.");
                    } else {
                        habitacions.forEach(System.out::println);
                    }
                    break;
                }

                // MODIFICAR HABITACIÓ
                case 7: {
                    System.out.print("NIF del client: ");
                    String nif = sc.nextLine();

                    int pos = -1;

                    for (int i = 0; i < habitacions.size(); i++) {
                        if (habitacions.get(i).getNifClient().equals(nif)) {
                            pos = i;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("No s'ha trobat cap habitació assignada a aquest NIF.");
                        break;
                    }

                    System.out.print("Nou preu/nit: ");
                    int preu = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nou número d'habitació: ");
                    int num = sc.nextInt();

                    habitacions.get(pos).setPreuNit(preu);
                    habitacions.get(pos).setNumHabitacio(num);

                    System.out.println("Habitació modificada.");
                    break;
                }

                case 8:{
                    System.out.println("Sortint del sistema...");
                    break;
                }
                default:{
                    System.out.println("Opció no vàlida.");
                    break;
                }
            }

        } while (opcio != 8);
    }
}