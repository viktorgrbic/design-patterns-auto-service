
package Originator;

import DomainClasses.DKNalogZaServis;
import Memento.Memento;


public class Originator {
    DKNalogZaServis ip;
    
    public Originator(DKNalogZaServis ip) {this.ip = ip;}
    
    public DKNalogZaServis setMemento(Memento mem)
    { 
      this.ip = mem.getState();
      return this.ip;
    }
    
    public Memento createMemento()
    { return new Memento(this.ip);}
    
    
}
