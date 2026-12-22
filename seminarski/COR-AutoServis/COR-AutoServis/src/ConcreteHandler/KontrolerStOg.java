/* ProxyKontroler.java
 * @autor  prof. dr Sinisa Vlajic,
 * Univerzitet u Beogradu
 * Fakultet organizacionih nauka 
 * Katedra za softversko inzenjerstvo
 * Laboratorija za softversko inzenjerstvo
 * 06.11.2017
 */

package ConcreteHandler;



import DomainClasses.DKMehanicar;
import Handler.Kontroler;


public class KontrolerStOg extends Kontroler{ // Proxy
       
    
    
    public KontrolerStOg(Kontroler kon1,Kontroler konOsnovni) {super(kon1,konOsnovni);}
          
    @Override
    public boolean promeniDomenskiObjekat()
    
      {
         if (nadjiMehanicara()) 
             return kon.promeniDomenskiObjekat();
         else
             return false;
      } 
    
    public boolean nadjiMehanicara(){
    boolean signal;
    konOsnovni.getBrokerBazePodataka().makeConnection();
    DKMehanicar meh = new DKMehanicar();
    int SifraMehanicara = Integer.parseInt(konOsnovni.getEkranskaForma().getPanel().getSifraMehanicara());
    meh.setSifraMehanicara(SifraMehanicara);
    
    meh = (DKMehanicar)konOsnovni.getBrokerBazePodataka().findRecord(meh); // Promenljivo!!!
    if (meh != null) 
        { poruka = "Sistem je našao mehaničara.";  // Promenljivo!!!
          signal = true;
        }
        else
        { poruka ="Sistem nije našao mehaničara!!!"; // Promenljivo!!!
          signal = false;
        }
    konOsnovni.prikaziPoruku(poruka);
    konOsnovni.getBrokerBazePodataka().closeConnection();
    return signal;   
   
    }
}