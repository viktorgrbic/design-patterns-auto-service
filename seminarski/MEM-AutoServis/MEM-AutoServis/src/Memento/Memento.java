/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Memento;

import DomainClasses.DKNalogZaServis;

/**
 *
 * @author prof.dr Sinisa Vlajic
 */
public class Memento {
    DKNalogZaServis dkip;
    
    public Memento(DKNalogZaServis dkip){this.dkip = dkip;}
    
    public DKNalogZaServis getState() {return dkip;}
    public void setState(DKNalogZaServis dkip) {this.dkip = dkip;}
}
