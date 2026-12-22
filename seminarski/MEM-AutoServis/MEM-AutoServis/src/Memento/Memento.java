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
    DKNalogZaServis dkns;
    
    public Memento(DKNalogZaServis dkns){this.dkns = dkns;}
    
    public DKNalogZaServis getState() {return dkns;}
    public void setState(DKNalogZaServis dkns) {this.dkns = dkns;}
}
