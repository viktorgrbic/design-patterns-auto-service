
package Colleaque;

import AbstractProductB.BrokerBazePodataka;
import Client.Kontroler;
import DomainClasses.DKNalogZaServis;
import DomainClasses.GeneralDObject;
import java.util.concurrent.atomic.AtomicInteger;

public class DBOperation extends Colleague{
   public DBOperation(BrokerBazePodataka bbp1,Kontroler kon1){bbp=bbp1;kon=kon1;}
      
       
    public boolean insertRecord()
    {
      GeneralDObject ns = kon.getDomenskiObjekat();
      AtomicInteger counter = new AtomicInteger(0);
    
      if (!bbp.getCounter(ns,counter)) return false;
      if (!bbp.increaseCounter(ns,counter)) return false;
          
      ((DKNalogZaServis)ns).setSifraNaloga(counter.get()); // Promenljivo!!!
      
      return bbp.insertRecord(ns);
    }
    
    public GeneralDObject findRecord()
    { return bbp.findRecord(kon.getDomenskiObjekat()); }
 
     public boolean deleteRecord()
      { return bbp.deleteRecord(kon.getDomenskiObjekat());}
     
     public boolean updateRecord()
      { return bbp.updateRecord(kon.getDomenskiObjekat());}
     
    
}
