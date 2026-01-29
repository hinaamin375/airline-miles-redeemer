
public class Destination {
private String destination_name;
private int Ticketmiles;
private int offSeasonMiles;
private int upgradingMiles;
private int start_month;
private int end_month;

Destination(String name,int mile,int offMiles,int uM,int SM,int EM){
    this.destination_name=name;
    this.Ticketmiles=mile;
    this.offSeasonMiles=offMiles;
    this.upgradingMiles=uM;
    this.start_month=SM;
    this.end_month=EM;
    
}
Destination(){
    
}

    /**
     * @return the destination_name
     */
    public String getDestination_name() {
        return destination_name;
    }

    /**
     * @param destination_name the destination_name to set
     */
    public void setDestination_name(String destination_name) {
        this.destination_name = destination_name;
    }

    /**
     * @return the Ticketmiles
     */
    public int getTicketmiles() {
        return Ticketmiles;
    }

    /**
     * @param Ticketmiles the Ticketmiles to set
     */
    public void setTicketmiles(int Ticketmiles) {
        this.Ticketmiles = Ticketmiles;
    }

    /**
     * @return the offSeasonMiles
     */
    public int getOffSeasonMiles() {
        return offSeasonMiles;
    }

    /**
     * @param offSeasonMiles the offSeasonMiles to set
     */
    public void setOffSeasonMiles(int offSeasonMiles) {
        this.offSeasonMiles = offSeasonMiles;
    }

    /**
     * @return the upgradingMiles
     */
    public int getUpgradingMiles() {
        return upgradingMiles;
    }

    /**
     * @param upgradingMiles the upgradingMiles to set
     */
    public void setUpgradingMiles(int upgradingMiles) {
        this.upgradingMiles = upgradingMiles;
    }

    /**
     * @return the start_month
     */
    public int getStart_month() {
        return start_month;
    }

    /**
     * @param start_month the start_month to set
     */
    public void setStart_month(int start_month) {
        this.start_month = start_month;
    }

    /**
     * @return the end_month
     */
    public int getEnd_month() {
        return end_month;
    }

    /**
     * @param end_month the end_month to set
     */
    public void setEnd_month(int end_month) {
        this.end_month = end_month;
    }
    
}
