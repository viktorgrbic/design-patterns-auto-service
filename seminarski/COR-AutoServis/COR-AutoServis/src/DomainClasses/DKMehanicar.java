/* DKMehanicar.java
 * @autor  prof. dr Sinisa Vlajic,
 * Univerzitet u Beogradu
 * Fakultet organizacionih nauka 
 * Katedra za softversko inzenjerstvo
 * Laboratorija za softversko inzenjerstvo
 * 06.11.2017
 */

package DomainClasses;


import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;


// Promenljivo!!!
public class DKMehanicar implements Serializable, GeneralDObject {
  
    private int SifraMehanicara;
    private String ImePrezime;
   
    
    public DKMehanicar() 
    {   SifraMehanicara=0;			   
        ImePrezime="";			   
        
    }

    public DKMehanicar(int SifraMehanicara, String ImePrezime)  	
    {  
        this.SifraMehanicara = SifraMehanicara;
        this.ImePrezime = ImePrezime;
       
    }   
    
    // Primarni kljuc		
    public DKMehanicar(int SifraMehanicara)  	
    {   this.SifraMehanicara = SifraMehanicara;
    }

    
    public int getSifraMehanicara(){ return SifraMehanicara;} 
    public String getImePrezime(){ return ImePrezime;} 
    
    public void setSifraMehanicara(int SifraMehanicara){this.SifraMehanicara = SifraMehanicara;}
    public void setImePrezime(String ImePrezime){this.ImePrezime = ImePrezime;}
    @Override
    public String getNameByColumn(int column)
        { String names[] = {"SifraMehanicara","ImePrezime"}; 
          return names[column];
        }		
 
    @Override
    public GeneralDObject getNewRecord(ResultSet rs)  throws SQLException
    {return new DKMehanicar(rs.getInt("SifraMehanicara"),rs.getString("ImePrezime"));} 
    @Override
    public String getAtrValue() {return SifraMehanicara + ", " + (ImePrezime == null ? null : "'" + ImePrezime + "'");}
    @Override
    public String setAtrValue(){return "SifraMehanicara=" + SifraMehanicara + ", " + "ImePrezime=" + (ImePrezime == null ? null : "'" + ImePrezime + "'");}
    @Override
    public String getClassName(){return "DKMehanicar";}
    @Override
    public String getWhereCondition(){return "SifraMehanicara = " + SifraMehanicara;}
}



    
    
    
