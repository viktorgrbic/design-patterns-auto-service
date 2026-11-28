
package Colleaque;

import AbstractProductB.BrokerBazePodataka;
import Client.Kontroler;
import Mediator.Mediator;

 public class ZapamtiDomenskiObjekat extends Colleague { 
      
    public ZapamtiDomenskiObjekat(BrokerBazePodataka bbp1,Kontroler kon1,Mediator med1){bbp=bbp1;kon=kon1;med=med1;}
    
    public boolean zapamtiDomenskiObjekat(){
    med.makeConnection();
    boolean signal = med.insertRecord();
    if (signal==true) 
        { med.uspesnaDBOperacija("Sistem je zapamtio nalog za servis."); // Promenljivo!!!
        }
        else
        { med.neuspesnaDBOperacija("Sistem ne može da zapamti nalog za servis."); // Promenljivo!!!
        }
    med.closeConnection();
    return signal;   
}
    
}
