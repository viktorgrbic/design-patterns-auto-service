/* Slovo.java
 * Napravljeno po uzoru na Cifra.java (prof. dr Sinisa Vlajic, FON, SILAB)
 * Domen: Auto servis - terminalni izraz za slovo registarskog broja
 */
package TerminalExpression;

public class Slovo extends TerminalIzraz // TerminalExpression
{ @Override
  public boolean Interpretiraj(String slovo)
   { if (slovo.length() != 1) return false;
     char c = slovo.charAt(0);
     return (c >= 'A') && (c <= 'Z');
   }
}
