/* Kontroler1.java
 * @autor  prof. dr Sinisa Vlajic,
 * Univerzitet u Beogradu
 * Fakultet organizacionih nauka 
 * Katedra za softversko inzenjerstvo
 * Laboratorija za softversko inzenjerstvo
 * 06.11.2017
 */

package AbstractProductC;


import ConcreteState.Obradjen;
import ConcreteState.Storniran;
import ConcreteState.Neobradjen;
import ConcreteState.NullStanje;
import AbstractProductA.*;
import AbstractProductB.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Timer;
import java.util.TimerTask;
import DomainClasses.DKNalogZaServis;  // Promenljivo
import State.*;



public final class Kontroler1 extends Kontroler{
   
    
   
    
    public Kontroler1(EkranskaForma ef1,BrokerBazePodataka bbp1){ef=ef1;bbp=bbp1; Povezi();}
    
    void Povezi()
    {javax.swing.JButton Kreiraj = ef.getPanel().getKreiraj();
     javax.swing.JButton Promeni = ef.getPanel().getPromeni();
     javax.swing.JButton Obradi = ef.getPanel().getObradi();
     javax.swing.JButton Storniraj = ef.getPanel().getStorniraj();
     javax.swing.JButton Nadji = ef.getPanel().getNadji();
     Kreiraj.addActionListener( new OsluskivacKreiraj(this));
     Promeni.addActionListener( new OsluskivacPromeni(this));
     Obradi.addActionListener( new OsluskivacObradi(this));
     Storniraj.addActionListener( new OsluskivacStorniraj(this));
     Nadji.addActionListener( new OsluskivacNadji(this));
     
     javax.swing.JTextField SifraNaloga = ef.getPanel().getSifraNaloga1(); // Promenljivo!!!
     SifraNaloga.addFocusListener( new OsluskivacNadji1(this));
    }
    
// Promenljivo!!!  
void napuniDomenskiObjekatIzGrafickogObjekta()   {
       ip= new DKNalogZaServis();
       ip.setSifraNaloga(getInteger(ef.getPanel().getSifraNaloga()));
       ip.setRegistarskiBroj(ef.getPanel().getRegistarskiBroj());
       ip.setSifraMehanicara(getInteger(ef.getPanel().getSifraMehanicara()));
       ip.setProcenjenoTrajanje(getInteger(ef.getPanel().getProcenjenoTrajanje()));
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
       java.util.Date Datum = java.sql.Date.valueOf(sdf.format(ef.getPanel().getDatumPrijema())); 
       ip.setDatumPrijema(Datum); 
       ip.setStanje(ef.getPanel().getStanje()); 
    
    }

// Promenljivo!!!
public void napuniGrafickiObjekatIzDomenskogObjekta(DKNalogZaServis ip){
       ef.getPanel().setSifraNaloga(Integer.toString(ip.getSifraNaloga()));
       ef.getPanel().setRegistarskiBroj(ip.getRegistarskiBroj());
       ef.getPanel().setSifraMehanicara(Integer.toString(ip.getSifraMehanicara()));
       ef.getPanel().setProcenjenoTrajanje(Integer.toString(ip.getProcenjenoTrajanje()));
       ef.getPanel().setDatumPrijema(ip.getDatumPrijema());
       ef.getPanel().setStanje(ip.getStanje());
      
    }

// Promenljivo!!!
void isprazniGrafickiObjekat(){

 ef.getPanel().setSifraNaloga("");
 ef.getPanel().setRegistarskiBroj("");
 ef.getPanel().setSifraMehanicara("0");
 ef.getPanel().setProcenjenoTrajanje("1");
 ef.getPanel().setDatumPrijema(new java.util.Date());
 ef.getPanel().setStanje("neobradjen");
}

public void prikaziPoruku() 
{ ef.getPanel().setPoruka(poruka);
      
  Timer timer = new Timer();
  
  timer.schedule(new TimerTask() {
  @Override
  public void run() {
    ef.getPanel().setPoruka(""); 
  }
}, 3000);
  
}

 public int getInteger(String s) {
    int broj = 0;
    try
        {
            if(s != null)
                broj = Integer.parseInt(s);
        }
            catch (NumberFormatException e)
            { broj = 0;}
   
    return broj;
}


 
boolean zapamtiDomenskiObjekat(){ 
    
    bbp.makeConnection();
    boolean signal = bbp.insertRecord(ip);
    if (signal==true) 
        { bbp.commitTransation();
          poruka ="Sistem je zapamtio novi nalog za servis."; // Promenljivo!!!
        }
        else
        { bbp.rollbackTransation();
          poruka ="Sistem ne može da zapamti novi nalog za servis."; // Promenljivo!!!  
        }
    prikaziPoruku();
    bbp.closeConnection();
    return signal; 
       
    }
    
boolean kreirajDomenskiObjekat(){
    boolean signal;
    ip= new DKNalogZaServis(); // Promenljivo!!!
    AtomicInteger counter = new AtomicInteger(0);
    
    bbp.makeConnection();
    if (!bbp.getCounter(ip,counter)) return false;
    if (!bbp.increaseCounter(ip,counter)) return false;
          
    ip.setSifraNaloga(counter.get()); // Promenljivo!!!
    signal = bbp.insertRecord(ip);
    if (signal==true) 
        { bbp.commitTransation();
          napuniGrafickiObjekatIzDomenskogObjekta(ip);
          poruka = "Sistem je kreirao novi nalog za servis."; // Promenljivo!!!
        }
        else
        { bbp.rollbackTransation();
        isprazniGrafickiObjekat();
        poruka ="Sistem ne može da kreira novi nalog za servis."; // Promenljivo!!!
        }
    prikaziPoruku();
    bbp.closeConnection();
    return signal;
}


Stanje odrediStanjeIspitnePrijave()
{
    bbp.makeConnection();
    Stanje st = null;
    DKNalogZaServis ip1 = (DKNalogZaServis)bbp.findRecord(ip);
    bbp.closeConnection();
    if (ip1 != null) 
        { if (ip1.getStanje().equals("obradjen")) {st = new Obradjen(this);} 
          if (ip1.getStanje().equals("neobradjen")) {st = new Neobradjen(this);}
          if (ip1.getStanje().equals("storniran")) {st = new Storniran(this);} 
        }
        else
        {  st = new NullStanje(this);
        }
    return st;
}

void obradiDomenskiObjekat(){
    Stanje st = odrediStanjeIspitnePrijave();
    st.obradiDomenskiObjekat();
}

void stornirajDomenskiObjekat(){
    Stanje st = odrediStanjeIspitnePrijave();
    st.stornirajDomenskiObjekat();
}


void promeniDomenskiObjekat1(){
   Stanje st = odrediStanjeIspitnePrijave();
   st.promeniDomenskiObjekat();
}


 @Override
 public boolean promeniDomenskiObjekat(){
    bbp.makeConnection();
    boolean signal = bbp.updateRecord(ip);
    if (signal==true) 
        { bbp.commitTransation();
          poruka = "Sistem je promenio nalog za servis."; // Promenljivo!!!
        }
        else
        { bbp.rollbackTransation();
          isprazniGrafickiObjekat();
          poruka = "Sistem ne može da promeni nalog za servis."; // Promenljivo!!!
        }
    prikaziPoruku();
    bbp.closeConnection();
    return signal;   
}


public boolean nadjiDomenskiObjekat(){
    boolean signal;
    bbp.makeConnection();
    ip = (DKNalogZaServis)bbp.findRecord(ip); // Promenljivo!!!
    if (ip != null) 
        { napuniGrafickiObjekatIzDomenskogObjekta(ip);
          poruka = "Sistem je našao nalog za servis."; // Promenljivo!!!
          signal = true;
        }
        else
        { isprazniGrafickiObjekat();
          poruka ="Sistem ne može da nađe nalog za servis."; // Promenljivo!!!
          signal = false;
        }
    prikaziPoruku();
    bbp.closeConnection();
    return signal;   
}



 @Override
 public boolean nadjiDomenskiObjekat1(){
    boolean signal;
    bbp.makeConnection();
    ip = (DKNalogZaServis)bbp.findRecord(ip); 
    if (ip != null) 
        { napuniGrafickiObjekatIzDomenskogObjekta(ip);
          signal = true;
        }
        else
        { isprazniGrafickiObjekat();
          signal = false;
        }
    bbp.closeConnection();
    return signal;   
}

}



class OsluskivacZapamti implements ActionListener
{   Kontroler1 kon;
 
    OsluskivacZapamti(Kontroler1 kon1) {kon = kon1;}
    
@Override
    public void actionPerformed(ActionEvent e) {
         kon.napuniDomenskiObjekatIzGrafickogObjekta();
         kon.zapamtiDomenskiObjekat();
        
    }
}

class OsluskivacKreiraj implements ActionListener
{   Kontroler1 kon;
 
    OsluskivacKreiraj(Kontroler1 kon1) {kon = kon1;}
    
@Override
    public void actionPerformed(ActionEvent e) {
         kon.kreirajDomenskiObjekat();
         
        
    }
}

class OsluskivacObradi implements ActionListener
{   Kontroler1 kon;
 
    OsluskivacObradi(Kontroler1 kon1) {kon = kon1;}
    
@Override
    public void actionPerformed(ActionEvent e) {
         kon.napuniDomenskiObjekatIzGrafickogObjekta();
         kon.obradiDomenskiObjekat();
        
    }
}

class OsluskivacStorniraj implements ActionListener
{   Kontroler1 kon;
 
    OsluskivacStorniraj(Kontroler1 kon1) {kon = kon1;}
    
@Override
    public void actionPerformed(ActionEvent e) {
         kon.napuniDomenskiObjekatIzGrafickogObjekta();
         kon.stornirajDomenskiObjekat();
        
    }
}


class OsluskivacPromeni implements ActionListener
{   Kontroler1 kon;
 
    OsluskivacPromeni(Kontroler1 kon1) {kon = kon1;}
    
@Override
    public void actionPerformed(ActionEvent e) {
         kon.napuniDomenskiObjekatIzGrafickogObjekta();
         kon.promeniDomenskiObjekat1();
        
    }
}

class OsluskivacNadji implements ActionListener
{   Kontroler1 kon;
 
    OsluskivacNadji(Kontroler1 kon1) {kon = kon1;}
    
@Override
    public void actionPerformed(ActionEvent e) {
         kon.napuniDomenskiObjekatIzGrafickogObjekta();
         kon.nadjiDomenskiObjekat();
        
    }
}

class OsluskivacNadji1 implements FocusListener
{   Kontroler1 kon;
 
    OsluskivacNadji1(Kontroler1 kon1) {kon = kon1;}
    

    public void focusLost(java.awt.event.FocusEvent e) {
         kon.napuniDomenskiObjekatIzGrafickogObjekta();
         kon.nadjiDomenskiObjekat();
        
    }

    @Override
    public void focusGained(FocusEvent e) {
        
    }
}

