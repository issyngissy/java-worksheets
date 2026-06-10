public class Cargo {
    private String trackingNumber;
    private String destinationCity;
    
    public Cargo(String trackingNumber,String destinationCity) {
        this.trackingNumber = trackingNumber;
        this.destinationCity = destinationCity;
    }

    public Cargo(){
        trackingNumber = "none";
        destinationCity = "none";
    }

    public Cargo(Cargo other){
        this.trackingNumber = other.trackingNumber; 
    }

    public String getTrackingNumber(){
        return trackingNumber;
    }



}
