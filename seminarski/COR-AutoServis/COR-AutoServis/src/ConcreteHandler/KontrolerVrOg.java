/* ProxyKontroler.java
 * @autor  prof. dr Sinisa Vlajic,
 * Univerzitet u Beogradu
 * Fakultet organizacionih nauka 
 * Katedra za softversko inzenjerstvo
 * Laboratorija za softversko inzenjerstvo
 * 06.11.2017
 */

package ConcreteHandler;



import Handler.Kontroler;


public class KontrolerVrOg extends Kontroler{ // Proxy
       
    public KontrolerVrOg(Kontroler kon1,Kontroler konOsnovni) {super(kon1,konOsnovni);konOsnovni.Povezi(this);}
          
       
    @Override
    public boolean promeniDomenskiObjekat()
    
    {    String SifraMehanicara = konOsnovni.getEkranskaForma().getPanel().getSifraMehanicara();
         if  (Broj.daLiJeBroj(SifraMehanicara))   
               return kon.promeniDomenskiObjekat();
         konOsnovni.prikaziPoruku("Format polja Sifra mehanicara nije dobar!!!");
         konOsnovni.getEkranskaForma().getPanel().setSifraMehanicara("1");
         return false;
    } 
    
    
    } 


class Broj  
{ static boolean daLiJeBroj(String broj)
   { try  { int c = Integer.parseInt(broj);
          }  catch(NumberFormatException nfe)  { return false; }
     return true;
   }
}