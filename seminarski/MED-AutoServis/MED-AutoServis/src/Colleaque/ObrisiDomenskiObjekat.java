
package Colleaque;

import AbstractProductB.BrokerBazePodataka;
import Client.Kontroler;
import Mediator.Mediator;


public class ObrisiDomenskiObjekat extends Colleague {
  
    public ObrisiDomenskiObjekat(BrokerBazePodataka bbp1,Kontroler kon1,Mediator med1){bbp=bbp1;kon=kon1;med=med1;}

    public boolean obrisiDomenskiObjekat(){
     med.makeConnection();
     boolean signal = med.deleteRecord();
     if (signal==true) 
        { med.uspesnaDBOperacija2("Sistem je obrisao nalog za servis."); // Promenljivo!!!
        }
     else
        { med.neuspesnaDBOperacija1("Sistem ne može da obriše nalog za servis."); // Promenljivo!!!
        }
     med.closeConnection();
     return signal;   
  }   
}
