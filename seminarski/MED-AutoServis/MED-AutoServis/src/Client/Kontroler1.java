/* Kontroler1.java
 * @autor  prof. dr Sinisa Vlajic,
 * Univerzitet u Beogradu
 * Fakultet organizacionih nauka 
 * Katedra za softversko inzenjerstvo
 * Laboratorija za softversko inzenjerstvo
 * 06.11.2017
 */

package Client;


import AbstractProductA.*;
import AbstractProductB.*;
import Colleaque.CloseConnection;
import Colleaque.DBOperation;
import java.text.SimpleDateFormat;
import java.util.Timer;
import java.util.TimerTask;
import DomainClasses.DKNalogZaServis;  // Promenljivo
import DomainClasses.GeneralDObject;
import ConcreteCommand.SOKreiraj;
import ConcreteCommand.SONadji;
import ConcreteCommand.SOObrisi;
import ConcreteCommand.SOPromeni;
import Invoker.Dugme;
import Invoker.TekstPolje;

import Colleaque.KreirajDomenskiObjekat;
import Colleaque.MakeConnection;
import Colleaque.NadjiDomenskiObjekat;
import Colleaque.ObrisiDomenskiObjekat;
import Colleaque.PromeniDomenskiObjekat;
import Colleaque.UspesnostDBOperacije;
import Mediator.ConcreteMediator;
import Mediator.Mediator;


public final class Kontroler1 extends Kontroler{ // Client
   
    
   
    
    public Kontroler1(EkranskaForma ef1,BrokerBazePodataka bbp1){ef=ef1;bbp=bbp1; Povezi();}
    
    void Povezi()
    {
      MakeConnection mk = new MakeConnection(bbp,this); 
      UspesnostDBOperacije udbo = new UspesnostDBOperacije(bbp,this);
      CloseConnection cc = new CloseConnection(bbp,this);
      DBOperation dbo = new DBOperation(bbp,this);  
        
      Mediator med = new ConcreteMediator(mk,udbo,cc,dbo);
      
      KreirajDomenskiObjekat kdo = new KreirajDomenskiObjekat(bbp,this,med);
      SOKreiraj sok = new SOKreiraj(kdo); // povezivanje ConcreteCommand i Receiver
      Dugme dk1 = new Dugme(sok,ef.getPanel().getKreiraj()); // povezivanje Client i ConcreteCommand 
      
      PromeniDomenskiObjekat pdo = new PromeniDomenskiObjekat(bbp,this,med);
      SOPromeni sop = new SOPromeni(pdo); 
      Dugme dk2 = new Dugme(sop,ef.getPanel().getPromeni());
      
      ObrisiDomenskiObjekat odo = new ObrisiDomenskiObjekat(bbp,this,med);
      SOObrisi soo = new SOObrisi(odo); 
      Dugme dk3 = new Dugme(soo,ef.getPanel().getObrisi());
      
      
      NadjiDomenskiObjekat ndo = new NadjiDomenskiObjekat(bbp,this,med);
      SONadji son = new SONadji(ndo); 
      Dugme dk4 = new Dugme(son,ef.getPanel().getNadji());
      
      
      TekstPolje tp = new TekstPolje(son,ef.getPanel().getSifraNaloga1());
         
     
    }
    
// Promenljivo!!!  
    @Override
    public void napuniDomenskiObjekatIzGrafickogObjekta()   {
       ns= new DKNalogZaServis();
       ns.setSifraNaloga(getInteger(ef.getPanel().getSifraNaloga()));
       ns.setRegistarskiBroj(ef.getPanel().getRegistarskiBroj());
       ns.setSifraMehanicara(getInteger(ef.getPanel().getSifraMehanicara()));
       ns.setProcenjenoTrajanje(getInteger(ef.getPanel().getProcenjenoTrajanje()));
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
       java.util.Date Datum = java.sql.Date.valueOf(sdf.format(ef.getPanel().getDatumPrijema())); 
       ns.setDatumPrijema(Datum); 
    
    }

// Promenljivo!!!
    @Override
    public void napuniGrafickiObjekatIzDomenskogObjekta(GeneralDObject gdo){
       DKNalogZaServis ns = (DKNalogZaServis)gdo;
       ef.getPanel().setSifraNaloga(Integer.toString(ns.getSifraNaloga()));
       ef.getPanel().setRegistarskiBroj(ns.getRegistarskiBroj());
       ef.getPanel().setSifraMehanicara(Integer.toString(ns.getSifraMehanicara()));
       ef.getPanel().setProcenjenoTrajanje(Integer.toString(ns.getProcenjenoTrajanje()));
       ef.getPanel().setDatumPrijema(ns.getDatumPrijema());
      
    }

   
// Promenljivo!!!
    @Override
    public void isprazniGrafickiObjekat(){

 ef.getPanel().setSifraNaloga("");
 ef.getPanel().setRegistarskiBroj("");
 ef.getPanel().setSifraMehanicara("0");
 ef.getPanel().setProcenjenoTrajanje("1");
 ef.getPanel().setDatumPrijema(new java.util.Date());
}

    @Override 
    public void prikaziPoruku(){ 
  ef.getPanel().setPoruka(poruka);
      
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


}    







