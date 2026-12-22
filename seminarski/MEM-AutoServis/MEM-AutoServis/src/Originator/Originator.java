
package Originator;

import DomainClasses.DKNalogZaServis;
import Memento.Memento;


public class Originator {
    DKNalogZaServis ns;
    
    public Originator(DKNalogZaServis ns) {this.ns = ns;}
    
    public DKNalogZaServis setMemento(Memento mem)
    { 
      this.ns = mem.getState();
      return this.ns;
    }
    
    public Memento createMemento()
    { return new Memento(this.ns);}
    
    
}
