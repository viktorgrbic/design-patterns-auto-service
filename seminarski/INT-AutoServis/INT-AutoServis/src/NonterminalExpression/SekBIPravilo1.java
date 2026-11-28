
package NonterminalExpression;

import AbstractExpression.ApstraktniIzraz;

public class SekBIPravilo1 extends NeterminalIzraz 
{  
   
 public SekBIPravilo1(ApstraktniIzraz ai1) {ai = new ApstraktniIzraz[1]; ai[0] = ai1;}
   
   @Override
   public boolean Interpretiraj(String sek)
   { 
     if (!ai[0].Interpretiraj(sek)) return false;  
       
     // Promenljivo!!! pravilo za registarski broj: vazeca oznaka grada i broj vozila razlicit od 000
     String oznakaGrada = sek.substring(0,2);
     int brojVozila = Integer.parseInt(sek.substring(3,6));
     String oznake[] = {"BG","NS","NI","KG","SU","ZR","CA","KV","SA","PO","VA","LE","SM","UE","SO"};
     boolean vazecaOznaka = false;
     for (String o : oznake) if (o.equals(oznakaGrada)) vazecaOznaka = true;

     if (!vazecaOznaka) return false;
     if (brojVozila<1) return false;
     return true;
   }

}