

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class MileRedeemer {
    private int RemainingMiles;
    Destination[] destinationArray;
    
    public void readDestination(Scanner FileScanner) throws FileNotFoundException{
        
         ArrayList<Destination> b=new ArrayList<Destination>();
         File f;
         do{
             System.out.print("Please Enter the name of the file: ");
             String file= FileScanner.next();
             f=new File(file);
         
         }while(!f.exists());

         Scanner s=new Scanner(f);
         

         String[] data=new String[5];
         String[] last =new String[2];

         while(s.hasNextLine()){
            String d= s.nextLine();

            data=d.split(";");

            b.add(new Destination());    
            b.get(b.size()-1).setDestination_name(data[0]);
         
            b.get(b.size()-1).setTicketmiles(Integer.parseInt(data[1]));
            b.get(b.size()-1).setOffSeasonMiles(Integer.parseInt(data[2]));
            b.get(b.size()-1).setUpgradingMiles(Integer.parseInt(data[3]));
            last=data[4].split("-");
            b.get(b.size()-1).setStart_month(Integer.parseInt(last[0]));
            b.get(b.size()-1).setEnd_month(Integer.parseInt(last[1]));
             
         }

        b.sort(Comparator.comparing(Destination::getTicketmiles).reversed());

        this.destinationArray=(Destination[]) b.toArray(new Destination[b.size()]);
    }
    public String[] getCityNames(){
       
        String[] CityNames=new String[destinationArray.length];
        
        for(int i=0;i<destinationArray.length;i++){
           CityNames[i]= destinationArray[i].getDestination_name();
        }
        Arrays.sort(CityNames);
        return CityNames;
        
    }
    public String[] redeemMiles(int miles,int month){
        ArrayList<String> d= new ArrayList<String>();
        ArrayList<Destination> finalA= new ArrayList<Destination>();
        Destination[] destinationArra=new Destination[destinationArray.length];
        
        for(int i=0;i<destinationArray.length;i++){
            destinationArra[i]=this.destinationArray[i];
        }
            
        System.out.println("here");
        int total=0;
        
        for (int i=0;i<destinationArra.length;i++){ 
            
            if(month >=destinationArra[i].getStart_month() & month<=destinationArra[i].getEnd_month()&miles>=(total+destinationArra[i].getOffSeasonMiles()) ){
                d.add("A Trip to "+ destinationArra[i].getDestination_name()+ " in Economy Class");
                finalA.add(destinationArra[i]);
                total=total+destinationArra[i].getOffSeasonMiles();
                destinationArra[i]=null;  
        }
        }
         System.out.println("here");
        
           for (int i=0;i<destinationArra.length;i++){ 
               if(destinationArra[i]!=null){
                   if((total+destinationArra[i].getTicketmiles())<=miles){
                      d.add("A Trip to "+ destinationArra[i].getDestination_name()+ " in Economy Class");
                       finalA.add(destinationArra[i]);
                       total=total+destinationArra[i].getTicketmiles();
                         
        }
               }
        }
            for (int i=0;i<finalA.size();i++){ 

               if((total+finalA.get(i).getUpgradingMiles())<=miles){
                   for (int j=0;j<d.size();j++){
                       if(d.get(j).contains(finalA.get(i).getDestination_name())){
                           d.remove(j);
                       }
                   }
                   d.add("A Trip to "+ finalA.get(i).getDestination_name()+ " in First Class");
                   total=total+finalA.get(i).getUpgradingMiles();
                   }}
                  
    
           
           this.RemainingMiles=miles-total;
           if(total==0){
               return null;
           }
       String[] ret=(String[]) d.toArray(new String[d.size()]);   
        return ret;
        
    }

    /**
     * @return the RemainingMiles
     */
    public int getRemainingMiles() {
        return RemainingMiles;
    }

 
}
