
import java.io.FileNotFoundException;
import java.util.Scanner;


public class MileRedemptionApp {
      /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
       int miles,month;
       String[] RM;
       String check;
        
        Scanner read=new Scanner(System.in);
        MileRedeemer MR=new MileRedeemer();
        MR.readDestination(read);
        String[] cities=  MR.getCityNames();
        
        System.out.println("---------------------------------------------------------------");
       System.out.println("Welcome to the Java Airlines Frequent Fyler Miles redemption App");
       System.out.println("----------------------------------------------------------------");
       System.out.println("List of destination cities your client can travel to \n");
       for(int i=0;i<cities.length;i++){
           System.out.println(cities[i]);
       }
       System.out.println("\n----------------------------------------------------------------");
      
       while(true){
       System.out.print("Enter Your client's accumulated frequent Flyer Miles: ");
       miles=read.nextInt();
        System.out.print("Enter Your client's month of departure(1-12): ");
        month=read.nextInt();
        RM=MR.redeemMiles(miles, month);
      
     System.out.println("\nYour client's Frequent Flyer Miles can be used to redeem the following tickets:\n");
     if(RM==null){
       System.out.println("***Your client's have not accumulated enough Frequent Flyer Miles***\n");   
     }else{
      for(int i=0;i<RM.length;i++){
           System.out.println(RM[i]);
       }}
      System.out.println("\nYour client's remaining Frequent Flyer tickets:"+MR.getRemainingMiles());
      System.out.println("---------------------------------------------------------------");
       System.out.print("Do you want to continue(y/n)?");
       check=read.next();
       System.out.println("----------------------------------------------------------------");
       if(check.equalsIgnoreCase("y")){
           
       }else if(check.equalsIgnoreCase("n")){
           break;
       }
       }
     
    }  
}
