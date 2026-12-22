
package Receiver;


import Client.Kontroler;
import DomainClasses.DKNalogZaServis;
import java.util.concurrent.atomic.AtomicInteger;

 public class KreirajDomenskiObjekat { // Receiver
    
   Kontroler kon;
     
    public KreirajDomenskiObjekat(Kontroler kon1){kon=kon1;} 
     
    public boolean kreirajDomenskiObjekat(){
    boolean signal;
    DKNalogZaServis ns= new DKNalogZaServis(); // Promenljivo!!!
    AtomicInteger counter = new AtomicInteger(0);
    
    kon.getBrokerBazePodataka().makeConnection();
    if (!kon.getBrokerBazePodataka().getCounter(ns,counter)) return false;
    if (!kon.getBrokerBazePodataka().increaseCounter(ns,counter)) return false;
          
    ns.setSifraNaloga(counter.get()); // Promenljivo!!!
    signal = kon.getBrokerBazePodataka().insertRecord(ns);
    if (signal==true) 
        { kon.getBrokerBazePodataka().commitTransation();
          kon.napuniGrafickiObjekatIzDomenskogObjekta(ns);
          kon.setPoruka("Sistem je kreirao novi nalog za servis."); // Promenljivo!!!
        }
        else
        { kon.getBrokerBazePodataka().rollbackTransation();
         kon.isprazniGrafickiObjekat();
         kon.setPoruka("Sistem ne može da kreira novi nalog za servis."); // Promenljivo!!!
        }
    kon.prikaziPoruku();
    kon.getBrokerBazePodataka().closeConnection();
    return signal;
}
    
}
