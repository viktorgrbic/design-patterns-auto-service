
package Colleaque;

import AbstractProductB.BrokerBazePodataka;
import Client.Kontroler;
import DomainClasses.GeneralDObject;
import Mediator.Mediator;

 public class NadjiDomenskiObjekat extends Colleague { 
    
     public NadjiDomenskiObjekat(BrokerBazePodataka bbp1,Kontroler kon1,Mediator med1){bbp=bbp1;kon=kon1;med=med1;}
    
    public boolean nadjiDomenskiObjekat(){
    med.makeConnection();
    boolean signal;
    GeneralDObject ip = med.findRecord(); 
    if (ip != null) 
        { med.uspesnaDBOperacija3("Sistem je našao nalog za servis.",ip); // Promenljivo!!!
          signal = true;
        }
        else
        { med.neuspesnaDBOperacija2("Sistem ne može da nađe nalog za servis."); // Promenljivo!!!
          signal = false;
        }
    med.closeConnection();
    return signal;  
}
    
}
