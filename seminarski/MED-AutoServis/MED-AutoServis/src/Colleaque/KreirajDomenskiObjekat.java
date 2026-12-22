
package Colleaque;

import AbstractProductB.BrokerBazePodataka;
import Client.Kontroler;
import Mediator.Mediator;


 public class KreirajDomenskiObjekat extends Colleague{ 
    
    public KreirajDomenskiObjekat(BrokerBazePodataka bbp1,Kontroler kon1,Mediator med1){bbp=bbp1;kon=kon1;med=med1;} 
     
    public boolean kreirajDomenskiObjekat(){
    boolean signal;
    med.makeConnection();
    signal = med.insertRecord();
    if (signal==true) 
        { med.uspesnaDBOperacija1("Sistem je kreirao novi nalog za servis.",kon.getDomenskiObjekat()); // Promenljivo!!!
        }
        else
        { med.neuspesnaDBOperacija("Sistem ne može da kreira novi nalog za servis."); // Promenljivo!!!
        }
    med.closeConnection();
    return signal;
}
    
}
